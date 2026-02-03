package com.example.demo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "kebab-case")
public class KebabCaseProperties {

    private String camelCase;
    private String kebabCase;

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
