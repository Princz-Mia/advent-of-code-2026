package com.mia_princz.aoc.common.day01.enterprise.domain.strategy;

import com.mia_princz.aoc.common.day01.enterprise.domain.model.TopKRankedIdentifierResultAggregateRoot;

public interface RankedResultVisitor<R> {

    R visit(TopKRankedIdentifierResultAggregateRoot aggregateRoot);
}
