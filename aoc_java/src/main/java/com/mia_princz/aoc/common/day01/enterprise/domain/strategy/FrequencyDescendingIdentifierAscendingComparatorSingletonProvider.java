package com.mia_princz.aoc.common.day01.enterprise.domain.strategy;

import com.mia_princz.aoc.common.day01.enterprise.domain.model.RankedIdentifierFrequencyEntry;

import java.util.Comparator;

public enum FrequencyDescendingIdentifierAscendingComparatorSingletonProvider {

    INSTANCE;

    private final Comparator<RankedIdentifierFrequencyEntry> comparator = Comparator
            .comparingInt(RankedIdentifierFrequencyEntry::frequency)
            .reversed()
            .thenComparing(entry -> entry.identifier().rawIdentifierValue());

    public Comparator<RankedIdentifierFrequencyEntry> provideComparator() {
        return comparator;
    }
}
