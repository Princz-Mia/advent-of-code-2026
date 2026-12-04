package com.mia_princz.aoc.common.day01.enterprise.domain.model;

import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.RankedResultVisitor;

import java.util.List;

public record TopKRankedIdentifierResultAggregateRoot(List<RankedIdentifierFrequencyEntry> rankedEntries) {

    public <R> R accept(RankedResultVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
