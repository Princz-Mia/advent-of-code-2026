package com.mia_princz.aoc.common.day01.enterprise.infrastructure.event;

import com.mia_princz.aoc.common.day01.enterprise.application.event.IdentifierParsedEventListener;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.ContainerIdentifierValueObject;

public class ComplianceAuditTrailIdentifierParsedEventListenerImpl implements IdentifierParsedEventListener {

    private long totalProcessedIdentifierCountForSoxCompliance;

    @Override
    public void onIdentifierParsed(ContainerIdentifierValueObject identifierParsedEvent) {
        totalProcessedIdentifierCountForSoxCompliance++;
    }

    public long getTotalProcessedIdentifierCountForSoxCompliance() {
        return totalProcessedIdentifierCountForSoxCompliance;
    }
}
