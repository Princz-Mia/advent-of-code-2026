package com.mia_princz.aoc.common.day01.enterprise.infrastructure.aggregation;

import com.mia_princz.aoc.common.day01.enterprise.domain.model.ContainerIdentifierValueObject;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.MutableFrequencyCounterHolder;
import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.FrequencyAggregationStrategy;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HashMapBackedFrequencyAggregationStrategyFactoryBeanImpl extends AbstractFrequencyAggregationStrategyFactoryBean {

    @Override
    public FrequencyAggregationStrategy createFrequencyAggregationStrategyInstances() {
        return new FrequencyAggregationStrategy() {
            private final Map<ContainerIdentifierValueObject, MutableFrequencyCounterHolder> frequencies = new HashMap<>();

            @Override
            public void registeredOccurence(ContainerIdentifierValueObject identifierValueObject) {
                frequencies.computeIfAbsent(identifierValueObject, ignored -> new MutableFrequencyCounterHolder())
                        .incrementFrequencyByExactlyOne();
            }

            @Override
            public Map<ContainerIdentifierValueObject, MutableFrequencyCounterHolder> exposeAggregatedFrequencies() {
                return Collections.unmodifiableMap(frequencies);
            }
        };
    }
}
