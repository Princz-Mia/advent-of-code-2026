package com.mia_princz.aoc.common.day01.enterprise.domain.strategy;

import java.math.BigInteger;
import java.util.function.BinaryOperator;

public enum MultiplicationArithmeticOperationStrategy implements BinaryOperator<BigInteger> {
    INSTANCE;

    @Override
    public BigInteger apply(BigInteger multiplicand, BigInteger multiplier) {
        return multiplicand.multiply(multiplier);
    }
}
