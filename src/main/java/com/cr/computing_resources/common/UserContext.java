package com.cr.computing_resources.common;

public class UserContext {

    private static final ThreadLocal<LoginUser> THREAD_LOCAL = new ThreadLocal<>();

    public static void set(LoginUser loginUser) {
        THREAD_LOCAL.set(loginUser);
    }

    public static LoginUser get() {
        return THREAD_LOCAL.get();
    }

    public static Integer getUserId() {
        LoginUser user = get();
        return user == null ? null : user.getUserId();
    }

    public static String getRole() {
        LoginUser user = get();
        return user == null ? null : user.getRole();
    }

    public static void remove() {
        THREAD_LOCAL.remove();
    }
}
