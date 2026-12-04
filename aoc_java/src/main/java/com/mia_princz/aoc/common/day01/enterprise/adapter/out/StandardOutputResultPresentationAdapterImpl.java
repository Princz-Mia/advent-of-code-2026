package com.mia_princz.aoc.common.day01.enterprise.adapter.out;

import com.mia_princz.aoc.common.day01.enterprise.application.port.out.ResultPresentationOutputPort;

import java.math.BigInteger;

public class StandardOutputResultPresentationAdapterImpl implements ResultPresentationOutputPort {
    @Override
    public void presentResult(BigInteger computedResult) {
        System.out.println(computedResult);
    }
}
