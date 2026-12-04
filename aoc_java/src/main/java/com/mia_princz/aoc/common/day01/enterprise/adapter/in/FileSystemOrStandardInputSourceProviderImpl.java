package com.mia_princz.aoc.common.day01.enterprise.adapter.in;

import com.mia_princz.aoc.common.day01.enterprise.application.port.out.InputSourceProvider;
import com.mia_princz.aoc.common.day01.enterprise.framework.config.CommandLineArgumentValueHolder;
import com.mia_princz.aoc.common.day01.enterprise.framework.di.InjectPleaseIfItIsNotTooMuchTrouble;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;

public class FileSystemOrStandardInputSourceProviderImpl implements InputSourceProvider {

    @InjectPleaseIfItIsNotTooMuchTrouble
    private CommandLineArgumentValueHolder commandLineArgumentValueHolder;

    @Override
    public InputStream provideInputStream() {
        List<String> arguments = commandLineArgumentValueHolder.getArguments();
        if (arguments.isEmpty()) {
            return System.in;
        }
        try {
            return new FileInputStream(arguments.getFirst());
        } catch (IOException e) {
            throw new UncheckedIOException("Could not open file " + arguments.getFirst(), e);
        }
    }
}
