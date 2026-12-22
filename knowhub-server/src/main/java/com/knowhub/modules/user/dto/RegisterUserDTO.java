package com.knowhub.modules.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * 用户注册请求对象
 */
public record RegisterUserDTO(

        @NotBlank(message = "用户名不能为空")
        @Pattern(
                regexp = "^[a-zA-Z0-9_]{4,20}$",
                message = "用户名必须为4-20位字母、数字或下划线"
        )
        String username,

        @NotBlank(message = "密码不能为空")
        @Size(
                min = 8,
                max = 64,
                message = "密码长度必须在8-64位之间"
        )
        String password,

        @Size(
                max = 30,
                message = "昵称不能超过30个字符"
        )
        String nickname

) {
}
