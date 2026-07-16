package com.example.starter;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 配置类：绑定 application.yml 里的 hello.* 配置
 * 通过 @EnableConfigurationProperties 在 AutoConfiguration 里启用
 */
@ConfigurationProperties(prefix = "hello")
public class HelloProperties {

    /** 后缀，比如 "~" / "!" / "👋" */
    private String suffix = "!";

    /** 总开关：false 就不注入 HelloService */
    private boolean enabled = true;

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
