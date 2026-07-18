package com.example.starter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class HelloController {
    @Autowired
    private AppProperties appProperties;

    @GetMapping("/hello")
    public String hello() {
        log.trace("trace 级别 - 默认不显示");
        log.debug("debug 级别 - 调试使用");
        log.info("用户访问 hello,name={}",
        appProperties.getName());
        log.warn("warn 级别 - 警告");
        log.error("error 级别 - 错误");
        return "Hello, " + appProperties.getName() + "! Version: " + appProperties.getVersion();
    }
}