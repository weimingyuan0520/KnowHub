package com.knowhub.modules.user.vo;

/**
 * 用户信息响应对象
 */
public record UserVO(

        Long id,

        String username,

        String nickname,

        String role,

        Integer status

) {
}
