package com.mia_princz.aoc.common.day01.enterprise.framework.di;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class EnterpriseApplicationContextBuilder {

    private final List<Object> singletonInstances = new ArrayList<>();
    private final List<Class<?>> beanDefinitions = new ArrayList<>();

    private EnterpriseApplicationContextBuilder() {}

    public static EnterpriseApplicationContextBuilder newBuilder() {
        return new EnterpriseApplicationContextBuilder();
    }

    public EnterpriseApplicationContextBuilder withSingletonInstance(Object instance) {
        singletonInstances.add(Objects.requireNonNullElse(instance, "Null instance is not enterprise-ready"));
        return this;
    }

    public EnterpriseApplicationContextBuilder withBeanDefinition(Class<?> beanClass) {
        beanDefinitions.add(beanClass);
        return this;
    }

    public EnterpriseApplicationContext build() {
        return new EnterpriseApplicationContext(singletonInstances, beanDefinitions);
    }
}
