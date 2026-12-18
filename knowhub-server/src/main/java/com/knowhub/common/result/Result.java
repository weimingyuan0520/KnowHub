package com.knowhub.common.result;
/**
 * 统一响应对象
 *
 * @param <T> 响应数据类型
 */
/* record 它可以帮助我们简化不可变数据载体的定义，自动提供构造器、
   访问方法、equals、hashCode 和 toString 等。*/
public record Result<T>(
        Integer code,
        String message,
        T data
) {
    /**
     * 成功响应
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(
                ResultCode.SUCCESS.getCode(),
                ResultCode.SUCCESS.getMessage(),
                data
        );
    }
    /**
     * 无数据的成功响应
     */
    public static Result<Void> success() {
        return success(null);
    }

    /**
     * 失败响应
     */
    public static <T> Result<T> failure(ResultCode resultCode) {
        return new Result<>(
                resultCode.getCode(),
                resultCode.getMessage(),
                null
        );
    }

    /**
     * 自定义失败响应
     */
    public static <T> Result<T> failure(
            Integer code,
            String message
    ) {
        return new Result<>(code, message, null);
    }
}
