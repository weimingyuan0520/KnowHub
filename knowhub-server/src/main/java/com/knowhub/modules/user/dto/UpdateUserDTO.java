package com.knowhub.modules.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 修改用户基本资料
 */
public record UpdateUserDTO(

        @NotBlank(message = "昵称不能为空")
        @Size(max = 30, message = "昵称不能超过30个字符")
        String nickname

) {
}
