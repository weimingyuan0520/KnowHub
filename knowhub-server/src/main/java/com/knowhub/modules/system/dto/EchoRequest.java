package com.knowhub.modules.system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
//EchoRequest负责承载前端传递的数据
public record EchoRequest(

        //@NotBlank:字符串不能为 null，且去除空白后不能为空
        @NotBlank(message = "内容不能为空")
        //@Size:限制字符串长度
        @Size(max = 100, message = "内容不能超过100个字符")
        String content

) {
}
