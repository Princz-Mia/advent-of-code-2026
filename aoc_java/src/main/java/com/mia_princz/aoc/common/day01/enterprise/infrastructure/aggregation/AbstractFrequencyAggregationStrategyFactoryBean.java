package com.mia_princz.aoc.common.day01.enterprise.infrastructure.aggregation;

import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.FrequencyAggregationStrategy;

public abstract class AbstractFrequencyAggregationStrategyFactoryBean {

    public abstract FrequencyAggregationStrategy createFrequencyAggregationStrategyInstances();
}
