package com.knowhub.common.result;

import com.baomidou.mybatisplus.core.metadata.IPage;

import java.util.List;
import java.util.function.Function;

public final class PageUtils {

    private PageUtils() {
    }

    public static <T, R> PageResult<R> convert(
            IPage<T> page,
            Function<T, R> converter
    ) {

        List<R> records = page.getRecords()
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
