package com.yq.ms.config;


import com.yq.ms.entity.permission.User;

/**
 * 保存用户信息
 * 线程变量隔离，每个线程都会绑定一个ThreadLocal，这样就不会起冲突
 */
public class UserThreadLocal {

    private UserThreadLocal() {
    }

    private static final ThreadLocal<User> LOCAL = new ThreadLocal<>();

    public static void put(User user) {
        LOCAL.set(user);
    }

    public static User get() {
        return LOCAL.get();
    }

    public static void remove() {
        LOCAL.remove();
    }
}
