package com.mia_princz.aoc.common.day01.enterprise.framework.exception;

public class EnterpriseRuntimeException extends RuntimeException {

    private static final long serialVersionUID = 20261201L;

    public EnterpriseRuntimeException(final String message) {
        super(message);
    }

    EnterpriseRuntimeException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
