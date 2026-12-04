package com.mia_princz.aoc.common.day01.enterprise.infrastructure.computation;

import com.mia_princz.aoc.common.day01.enterprise.domain.model.TopKRankedIdentifierResultAggregateRoot;
import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.MultiplicationArithmeticOperationStrategy;
import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.RankedResultVisitor;

import java.math.BigInteger;

public class ProductComputingRankedResultVisitorImpl implements RankedResultVisitor<BigInteger> {

    @Override
    public BigInteger visit(TopKRankedIdentifierResultAggregateRoot aggregateRoot) {
        return aggregateRoot.rankedEntries().stream()
                .map(entry -> BigInteger.valueOf(entry.identifier().rawIdentifierValue()))
                .reduce(BigInteger.ONE, MultiplicationArithmeticOperationStrategy.INSTANCE);
    }
}
