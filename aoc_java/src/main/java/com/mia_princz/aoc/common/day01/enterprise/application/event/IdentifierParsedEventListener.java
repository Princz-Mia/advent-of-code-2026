package com.mia_princz.aoc.common.day01.enterprise.application.event;

import com.mia_princz.aoc.common.day01.enterprise.domain.model.ContainerIdentifierValueObject;

public interface IdentifierParsedEventListener {

    void onIdentifierParsed(ContainerIdentifierValueObject identifierParsedEvent);
}
