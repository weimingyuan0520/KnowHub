package com.knowhub.modules.user.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 用户分页查询参数
 */
@Data
public class UserQueryDTO {

    /**
     * 当前页码
     */
    @Min(value = 1, message = "页码不能小于1")
    private Long current = 1L;

    /**
     * 每页记录数
     */
    @Min(value = 1, message = "每页至少查询1条记录")
    @Max(value = 100, message = "每页最多查询100条记录")
    private Long size = 10L;

    /**
     * 搜索关键词
     */
    @Size(max = 30, message = "搜索关键词不能超过30个字符")
    private String keyword;
}
