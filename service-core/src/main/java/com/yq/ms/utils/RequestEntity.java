package com.yq.ms.utils;


public class RequestEntity {

    public static Long createUser = 0L;


    public static Long roleId = 0L;

    public static void setCreateUser(Long createUser) {
        RequestEntity.createUser = createUser;
    }

    public static Long getCreateUser() {
        return createUser;
    }

    public static Long getRoleId() {
        return roleId;
    }

    public static void setRoleId(Long roleId) {
        RequestEntity.roleId = roleId;
    }
}
