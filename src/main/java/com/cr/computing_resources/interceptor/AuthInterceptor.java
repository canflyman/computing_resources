package com.cr.computing_resources.interceptor;

import com.cr.computing_resources.common.LoginUser;
import com.cr.computing_resources.common.RequireRole;
import com.cr.computing_resources.common.Result;
import com.cr.computing_resources.common.UserContext;
import com.cr.computing_resources.util.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;

public class AuthInterceptor implements HandlerInterceptor {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 放行 CORS 预检请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String uri = request.getRequestURI();
        System.out.println("[AuthInterceptor] URI=" + uri + ", Method=" + request.getMethod());

        // 白名单直接放行
        if (isWhiteList(uri)) {
            System.out.println("[AuthInterceptor] Whitelist passed: " + uri);
            return true;
        }

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            writeError(response, 401, "未登录或Token格式错误");
            return false;
        }

        String token = authHeader.substring(7);
        LoginUser loginUser;
        try {
            loginUser = JwtUtil.parseToken(token);
            UserContext.set(loginUser);
        } catch (Exception e) {
            writeError(response, 401, "Token无效或已过期");
            return false;
        }

        // 角色权限校验
        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            RequireRole methodAnnotation = handlerMethod.getMethodAnnotation(RequireRole.class);
            RequireRole classAnnotation = handlerMethod.getBeanType().getAnnotation(RequireRole.class);

            String[] requiredRoles = null;
            if (methodAnnotation != null) {
                requiredRoles = methodAnnotation.value();
            } else if (classAnnotation != null) {
                requiredRoles = classAnnotation.value();
            }

            if (requiredRoles != null && requiredRoles.length > 0) {
                boolean hasRole = Arrays.asList(requiredRoles).contains(loginUser.getRole());
                if (!hasRole) {
                    System.out.println("[AuthInterceptor] 403 Forbidden. URI=" + uri + ", userRole=" + loginUser.getRole() + ", required=" + Arrays.toString(requiredRoles));
                    writeError(response, 403, "无权限访问该接口");
                    return false;
                }
            }
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        UserContext.remove();
    }

    private boolean isWhiteList(String uri) {
        return uri.equals("/api/admin/login")
                || uri.equals("/api/user/login")
                || uri.equals("/api/user/register")
                || uri.equals("/api/inspector/login")
                || uri.startsWith("/error");
    }

    private void writeError(HttpServletResponse response, int code, String msg) throws Exception {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(code);
        Result<Void> result = Result.error(code, msg);
        response.getWriter().write(objectMapper.writeValueAsString(result));
    }
}
