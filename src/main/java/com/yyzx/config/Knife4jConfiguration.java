package com.yyzx.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfiguration {
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("api接口文档")
                        .version("v1.0")
                        .description("项目接口文档"));
    }
    @Bean
    public GroupedOpenApi demoAPI() {
        return GroupedOpenApi.builder()
                .group("演示")
                .pathsToMatch("/demo/**")
                .build();
    }
    @Bean
    public GroupedOpenApi customerAPI() {
        return GroupedOpenApi.builder()
                .group("客户信息")
                .pathsToMatch("/customer/**")
                .build();
    }

    @Bean
    public GroupedOpenApi bedAPI() {
        return GroupedOpenApi.builder()
                .group("床位信息")
                .pathsToMatch("/bed/**")
                .build();
    }
    @Bean
    public GroupedOpenApi roomAPI() {
        return GroupedOpenApi.builder()
                .group("房间信息")
                .pathsToMatch("/room/**")
                .build();
    }
}