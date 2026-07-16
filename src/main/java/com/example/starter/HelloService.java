package com.example.starter;

/**
 * 业务服务：模拟公司要复用的"打招呼"能力
 * 这个类就是要被 Starter 自动注入到容器里的 Bean
 */
public class HelloService {

    private final String suffix;

    public HelloService(String suffix) {
        this.suffix = suffix;
    }

    public String greet(String name) {
        return "Hello, " + name + suffix;
    }
}
