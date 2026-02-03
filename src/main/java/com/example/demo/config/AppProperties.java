package com.example.demo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private String greeting;
    private String camelCase;
    private String kebabCase;

    public String getGreeting() {
        return greeting;
    }

    public void setGreeting(String greeting) {
        this.greeting = greeting;
    }

    public String getCamelCase() {
        return camelCase;
    }

    public void setCamelCase(String camelCase) {
        this.camelCase = camelCase;
    }

    public String getKebabCase() {
        return kebabCase;
    }

    public void setKebabCase(String kebabCase) {
        this.kebabCase = kebabCase;
    }
}
