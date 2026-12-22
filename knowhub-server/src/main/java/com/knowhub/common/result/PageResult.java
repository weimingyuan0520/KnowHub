package com.knowhub.common.result;

import com.baomidou.mybatisplus.core.metadata.IPage;

import java.util.List;
import java.util.function.Function;

/**
 * 通用分页响应对象
 *
 * @param <T> 分页记录的数据类型
 */
public record PageResult<T>(

        long total,

        long current,

        long size,

        long pages,

        List<T> records

) {

    /**
     * 将 MyBatis-Plus 分页对象转换为通用分页响应
     */
    public static <S, T> PageResult<T> from(
            IPage<S> page,
            Function<S, T> converter
    ) {

        List<T> records = page.getRecords()
                .stream()
                .map(converter)
                .toList();

        return new PageResult<>(
                page.getTotal(),
                page.getCurrent(),
                page.getSize(),
                page.getPages(),
                records
        );
    }
}