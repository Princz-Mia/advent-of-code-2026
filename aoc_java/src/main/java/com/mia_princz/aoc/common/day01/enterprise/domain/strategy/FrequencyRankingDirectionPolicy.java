package com.mia_princz.aoc.common.day01.enterprise.domain.strategy;

import com.mia_princz.aoc.common.day01.enterprise.domain.model.RankedIdentifierFrequencyEntry;

import java.util.Comparator;
import java.util.function.Supplier;

public enum FrequencyRankingDirectionPolicy {

    MOST_FREQUENT_FIRST(FrequencyDescendingIdentifierAscendingComparatorSingletonProvider.INSTANCE::provideComparator),
    LEAST_FREQUENT_FIRST(FrequencyAscendingIdentifierAscendingComparatorSingletonProvider.INSTANCE::provideComparator);

    private final Supplier<Comparator<RankedIdentifierFrequencyEntry>> comparatorSupplier;

    FrequencyRankingDirectionPolicy(Supplier<Comparator<RankedIdentifierFrequencyEntry>> comparatorSupplier) {
        this.comparatorSupplier = comparatorSupplier;
    }

    public Comparator<RankedIdentifierFrequencyEntry> provideComparator() {
        return comparatorSupplier.get();
    }
}
