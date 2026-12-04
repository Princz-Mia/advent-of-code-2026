package com.mia_princz.aoc.common.day01.enterprise.domain.exception;

import com.mia_princz.aoc.common.day01.enterprise.framework.exception.EnterpriseRuntimeException;

public class InsufficientDistinctIdentifierCardinalityException extends EnterpriseRuntimeException {

    private static final long serialVersionUID = 20261203L;

    public InsufficientDistinctIdentifierCardinalityException(int required, int actual) {
        super("Should be " + required + " but was " + actual + ". This made Santa sad.");
    }
}
