package com.mia_princz.aoc.common.day01.enterprise.application.event;

import com.mia_princz.aoc.common.day01.enterprise.domain.model.ContainerIdentifierValueObject;

public interface IdentifierParsedEventPublisher {

    void publish(ContainerIdentifierValueObject identifierValueObject);
}
