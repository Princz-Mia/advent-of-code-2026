package com.mia_princz.aoc.common.day01.enterprise.framework.config;

import java.util.List;

public class CommandLineArgumentValueHolder {

    private final List<String> arguments;

    public CommandLineArgumentValueHolder(String[] arguments) {
        this.arguments = List.of(arguments);
    }

    public List<String> getArguments() {
        return arguments;
    }
}
