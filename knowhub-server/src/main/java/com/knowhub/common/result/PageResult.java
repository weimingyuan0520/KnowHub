package com.knowhub.common.result;

import java.util.List;

/**
 * 通用分页响应
 */
public record PageResult<T>(

        long total,

        long pageNum,

        long pageSize,

        long pages,

        List<T> records

) {
}