package com.example.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class StarterDemoApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(StarterDemoApplication.class, args);

        System.out.println("===== 容器里所有 hello 相关 Bean =====");
        String[] beans = ctx.getBeanDefinitionNames();
        Arrays.stream(beans)
                .filter(b -> b.toLowerCase().contains("hello"))
                .forEach(System.out::println);

        System.out.println("===== 调用 HelloService =====");
        HelloService hello = ctx.getBean(HelloService.class);
        System.out.println(hello.greet("Summer"));

    }
    // ⭐ 用户自定义的 Bean（启动时注册）
    @Bean
    public HelloService myHelloService() {
        return new HelloService(" [用户自定义]");
    }
}
