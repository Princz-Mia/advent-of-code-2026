package com.mia_princz.aoc.common.day01.enterprise.framework.exception;

public final class AmbigousOrMissingBeanDefinitionEnterpriseException extends EnterpriseRuntimeException {

    private static final long serialVersionUID = 20261202L;

    public AmbigousOrMissingBeanDefinitionEnterpriseException(final String message) {
        super(message);
    }
}
