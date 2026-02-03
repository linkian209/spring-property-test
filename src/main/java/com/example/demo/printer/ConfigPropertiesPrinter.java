package com.example.demo.printer;

import com.example.demo.util.YamlDefaultsReader;
import com.example.demo.config.AppProperties;
import com.example.demo.config.CamelCaseProperties;
import com.example.demo.config.KebabCaseProperties;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ConfigPropertiesPrinter implements CommandLineRunner {

    private final AppProperties appProperties;
    private final CamelCaseProperties camelCaseProperties;
    private final KebabCaseProperties kebabCaseProperties;
    private final YamlDefaultsReader defaultsReader;

    public ConfigPropertiesPrinter(AppProperties appProperties,
                                   CamelCaseProperties camelCaseProperties,
                                   KebabCaseProperties kebabCaseProperties,
                                   YamlDefaultsReader defaultsReader) {
        this.appProperties = appProperties;
        this.camelCaseProperties = camelCaseProperties;
        this.kebabCaseProperties = kebabCaseProperties;
        this.defaultsReader = defaultsReader;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== ConfigurationProperties Printer Differences ===");
        printIfDifferent("app.greeting", appProperties.getGreeting());
        printIfDifferent("app.camelCase", appProperties.getCamelCase());
        printIfDifferent("app.kebab-case", appProperties.getKebabCase());
        printIfDifferent("camelCase.camelCase", camelCaseProperties.getCamelCase());
        printIfDifferent("camelCase.kebab-case", camelCaseProperties.getKebabCase());
        printIfDifferent("kebab-case.camelCase", kebabCaseProperties.getCamelCase());
        printIfDifferent("kebab-case.kebab-case", kebabCaseProperties.getKebabCase());
    }

    private void printIfDifferent(String key, String actualValue) {
        if (defaultsReader.isDifferent(key, actualValue)) {
            System.out.println(key + ": " + actualValue);
        }
    }
}
