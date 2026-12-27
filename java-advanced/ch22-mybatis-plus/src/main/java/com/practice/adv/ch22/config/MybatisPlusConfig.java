package com.practice.adv.ch22.config;

import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MybatisPlusConfig {

    // TODO E22-3: 给方法加 @Bean，返回一个 MybatisPlusInterceptor，
    //   interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.H2));
    //   （使用 H2 数据库，方言用 DbType.H2；真实 MySQL 项目改为 DbType.MYSQL）
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        return new MybatisPlusInterceptor();
    }
}
