package com.mia_princz.aoc.common.day01.enterprise.framework.di;

import com.mia_princz.aoc.common.day01.enterprise.framework.exception.AmbigousOrMissingBeanDefinitionEnterpriseException;
import com.mia_princz.aoc.common.day01.enterprise.framework.exception.EnterpriseRuntimeException;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.*;

public class EnterpriseApplicationContext {

    private final List<Object> singletonInstances;
    private final Map<Class<?>, Object> instantatedBeans = new LinkedHashMap<>();
    private final List<Class<?>> beanDefinitions;

    EnterpriseApplicationContext(List<Object> singletons, List<Class<?>> beanDefinitions) {
        this.singletonInstances = List.copyOf(singletons);
        this.beanDefinitions = List.copyOf(beanDefinitions);
    }

    public <T> T getBean(Class<T> requestedType) {
        List<T> candidates = getBeansOfType(requestedType);
        if (candidates.size() != 1) {
            throw new AmbigousOrMissingBeanDefinitionEnterpriseException(
                    "From" + requestedType.getSimpleName() + " type of Bean there are " + candidates.size() + " number of. It should be exactly 1."
            );
        }
        return candidates.getFirst();
    }

    <T> List<T> getBeansOfType(Class<T> requestedType) {
        List<T> result = new ArrayList<>();
        for (Object singleton : singletonInstances) {
            if (requestedType.isInstance(singleton)) {
                result.add(requestedType.cast(singleton));
            }
        }
        for (Class<?> definition : beanDefinitions) {
            if (!requestedType.isAssignableFrom(definition)) {
                continue;
            }
            Object bean = instantatedBeans.containsKey(definition)
                    ? instantatedBeans.get(definition)
                    : instantiateAndWire(definition);
            result.add(requestedType.cast(bean));
        }
        return result;
    }

    private Object instantiateAndWire(Class<?> beanClass) {
        try {
            var constructor = beanClass.getDeclaredConstructor();
            constructor.setAccessible(true);
            Object bean = constructor.newInstance();
            instantatedBeans.put(beanClass, bean);
            for (Field field : beanClass.getDeclaredFields()) {
                if (!field.isAnnotationPresent(InjectPleaseIfItIsNotTooMuchTrouble.class)) {
                    continue;
                }
                field.setAccessible(true);
                if (field.getType() == List.class) {
                    var elementType = (Class<?>) ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0];
                    field.set(bean, Collections.unmodifiableList(getBeansOfType(elementType)));
                } else {
                    field.set(bean, getBean(field.getType()));
                }
            }
            return bean;
        } catch (ReflectiveOperationException e) {
            throw new EnterpriseRuntimeException("Bean wiring failed. Open a Jira ticket.");
        }
    }
}
