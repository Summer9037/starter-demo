package com.example.starter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private String name = "World";
    private int version = 1;

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public int getVersion() {return version;}
    public void setVersion(int version) {this.version = version;}
}

    