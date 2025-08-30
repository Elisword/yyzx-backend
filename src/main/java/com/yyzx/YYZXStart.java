package com.yyzx;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 颐养中心管理系统 - Spring Boot项目核心启动类
 * 
 * 功能说明：
 * 1. 启动Spring Boot应用
 * 2. 配置MyBatis Mapper扫描
 * 3. 配置全局跨域支持
 * 
 * 注解说明：
 * @SpringBootApplication - Spring Boot应用标识，包含@Configuration、@EnableAutoConfiguration、@ComponentScan
 * @MapperScan - 指定MyBatis Mapper接口的扫描包路径
 */
@SpringBootApplication
// 指定MyBatis Mapper接口的扫描包路径，自动注册Mapper Bean
@MapperScan("com.yyzx.mapper")
public class YYZXStart {
    
    /**
     * 应用程序入口方法
     * 启动Spring Boot应用，加载所有配置和Bean
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 启动Spring Boot应用，传入启动类和命令行参数
        SpringApplication.run(YYZXStart.class, args);
    }
    
    /**
     * 配置全局跨域过滤器
     * 解决前端Vue应用访问后端API时的跨域问题
     * 
     * @return CorsFilter 跨域过滤器Bean
     */
    @Bean
    public CorsFilter corsFilter(){
        // 创建跨域配置对象
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        
        // 允许所有域名访问（生产环境建议指定具体域名）
        corsConfiguration.addAllowedOrigin("*");
        
        // 允许所有HTTP请求方法（GET、POST、PUT、DELETE等）
        corsConfiguration.addAllowedMethod("*");
        
        // 允许所有请求头
        corsConfiguration.addAllowedHeader("*");
        
        // 创建基于URL的跨域配置源
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        
        // 注册跨域配置，应用到所有路径
        source.registerCorsConfiguration("/**", corsConfiguration);
        
        // 返回跨域过滤器
        return new CorsFilter(source);
    }
}
