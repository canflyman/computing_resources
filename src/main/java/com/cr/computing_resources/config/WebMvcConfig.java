package com.cr.computing_resources.config;

import com.cr.computing_resources.interceptor.AuthInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    // 1. 注册你的拦截器
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new AuthInterceptor())
                .addPathPatterns("/**");
        // 注意：这里不需要 excludePathPatterns 了，因为你的 AuthInterceptor 里已经自己写了 isWhiteList 方法，这样写完全没问题。
    }

    // 2. 🌟 删除原来的 addCorsMappings，换成全局的 CorsFilter
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();

        // 允许携带 cookie/token
        config.setAllowCredentials(true);
        // 允许所有来源（Spring Boot 2.4+ 推荐用 allowedOriginPatterns 替代 allowedOrigins("*") 来配合 allowCredentials）
        config.addAllowedOriginPattern("*");
        // 允许所有请求头
        config.addAllowedHeader("*");
        // 允许所有请求方法 (GET, POST, OPTIONS 等)
        config.addAllowedMethod("*");
        // 缓存预检请求 1 小时
        config.setMaxAge(3600L);

        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}