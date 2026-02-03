package com.example.demo.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

@Component
public class YamlDefaultsReader {

    private final Map<String, String> defaults;

    public YamlDefaultsReader() {
        this.defaults = loadDefaults();
    }

    private Map<String, String> loadDefaults() {
        Map<String, String> result = new HashMap<>();
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        try (InputStream inputStream = new ClassPathResource("application.yml").getInputStream()) {
            @SuppressWarnings("unchecked")
            Map<String, Object> yamlMap = mapper.readValue(inputStream, Map.class);
            if (yamlMap != null) {
                flattenYaml("", yamlMap, result);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load application.yml", e);
        }
        return result;
    }

    @SuppressWarnings("unchecked")
    private void flattenYaml(String prefix, Map<String, Object> map, Map<String, String> result) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = prefix.isEmpty() ? entry.getKey() : prefix + "." + entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                flattenYaml(key, (Map<String, Object>) value, result);
            } else if (value != null) {
                result.put(key, value.toString());
            }
        }
    }

    public String getDefault(String key) {
        return defaults.get(key);
    }

    public boolean isDifferent(String key, String actualValue) {
        String defaultValue = defaults.get(key);
        if (defaultValue == null && actualValue == null) {
            return false;
        }
        if (defaultValue == null || actualValue == null) {
            return true;
        }
        return !defaultValue.equals(actualValue);
    }
}
