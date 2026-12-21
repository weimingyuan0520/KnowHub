package com.knowhub.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.BlockAttackInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class MybatisPlusConfig {

    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {

        // 1. 创建 MyBatis-Plus 拦截器
        MybatisPlusInterceptor interceptor =
                new MybatisPlusInterceptor();

        // 2. 防止部分无条件全表更新和删除操作
        interceptor.addInnerInterceptor(
                new BlockAttackInnerInterceptor()
        );

        // 3. 创建 MySQL 分页插件
        PaginationInnerInterceptor paginationInterceptor =
                new PaginationInnerInterceptor(DbType.MYSQL);

        // 4. 限制单次最大分页数量
        paginationInterceptor.setMaxLimit(100L);

        // 5. 超出最大页码时不自动跳转到第一页
        paginationInterceptor.setOverflow(false);

        // 6. 分页插件放在最后
        interceptor.addInnerInterceptor(paginationInterceptor);

        return interceptor;
    }
}