package com.example.demo.printer;

import com.example.demo.util.YamlDefaultsReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class KebabValuePrinter implements CommandLineRunner {

    @Value("${app.greeting}")
    private String greeting;

    @Value("${app.camel-case}")
    private String camelCase;

    @Value("${app.kebab-case}")
    private String kebabCase;

    @Value("${root-camel-case}")
    private String rootCamelCase;

    @Value("${root-kebab-case}")
    private String rootKebabCase;

    @Value("${camel-case.camel-case}")
    private String camelCaseCamelCase;

    @Value("${camel-case.kebab-case}")
    private String camelCaseKebabCase;

    @Value("${kebab-case.camel-case}")
    private String kebabCaseCamelCase;

    @Value("${kebab-case.kebab-case}")
    private String kebabCaseKebabCase;

    @Autowired
    private YamlDefaultsReader defaultsReader;

    @Override
    public void run(String... args) {
        System.out.println("=== @Value (Kebab Canonical) Printer Differences ===");
        printIfDifferent("app.greeting", greeting);
        printIfDifferent("app.camelCase", camelCase);
        printIfDifferent("app.kebab-case", kebabCase);
        printIfDifferent("rootCamelCase", rootCamelCase);
        printIfDifferent("root-kebab-case", rootKebabCase);
        printIfDifferent("camelCase.camelCase", camelCaseCamelCase);
        printIfDifferent("camelCase.kebab-case", camelCaseKebabCase);
        printIfDifferent("kebab-case.camelCase", kebabCaseCamelCase);
        printIfDifferent("kebab-case.kebab-case", kebabCaseKebabCase);
    }

    private void printIfDifferent(String key, String actualValue) {
        if (defaultsReader.isDifferent(key, actualValue)) {
            System.out.println(key + ": " + actualValue);
        }
    }

    public String getGreeting() {
        return greeting;
    }
}
