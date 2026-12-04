package com.mia_princz.aoc.common.day01.enterprise.application.port.out;

import java.io.InputStream;

public interface InputSourceProvider {

    InputStream provideInputStream();
}
