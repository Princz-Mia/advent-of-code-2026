package com.mia_princz.aoc.common.day01.enterprise.domain.model;

public class MutableFrequencyCounterHolder {

    private int frequency;

    public void incrementFrequencyByExactlyOne() {
        frequency++;
    }

    public int getFrequency() {
        return frequency;
    }
}
