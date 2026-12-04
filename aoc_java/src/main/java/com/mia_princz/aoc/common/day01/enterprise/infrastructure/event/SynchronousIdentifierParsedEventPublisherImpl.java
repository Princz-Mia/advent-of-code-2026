package com.mia_princz.aoc.common.day01.enterprise.infrastructure.event;

import com.mia_princz.aoc.common.day01.enterprise.application.event.IdentifierParsedEventListener;
import com.mia_princz.aoc.common.day01.enterprise.application.event.IdentifierParsedEventPublisher;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.ContainerIdentifierValueObject;
import com.mia_princz.aoc.common.day01.enterprise.framework.di.InjectPleaseIfItIsNotTooMuchTrouble;

import java.util.List;

public class SynchronousIdentifierParsedEventPublisherImpl implements IdentifierParsedEventPublisher {

    @InjectPleaseIfItIsNotTooMuchTrouble
    private List<IdentifierParsedEventListener> registeredEventListeners;

    @Override
    public void publish (ContainerIdentifierValueObject identifierParsedEvent) {
        for (IdentifierParsedEventListener listener : registeredEventListeners) {
            listener.onIdentifierParsed(identifierParsedEvent);
        }
    }
}
