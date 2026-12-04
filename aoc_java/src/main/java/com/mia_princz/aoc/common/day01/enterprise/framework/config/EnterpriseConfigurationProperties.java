package com.mia_princz.aoc.common.day01.enterprise.framework.config;

import java.util.Map;

public class EnterpriseConfigurationProperties {

    private final Map<String, String> properties;

    public EnterpriseConfigurationProperties(Map<String, String> properties) {
        this.properties = Map.copyOf(properties);
    }

    public int getTopKSelectionCardinality() {
        return Integer.parseInt(properties.get("topKSelectionCardinality"));
    }

    public int getInputBufferSizeInBytes() {
        return Integer.parseInt(properties.get("inputBufferSizeInBytes"));
    }
}
