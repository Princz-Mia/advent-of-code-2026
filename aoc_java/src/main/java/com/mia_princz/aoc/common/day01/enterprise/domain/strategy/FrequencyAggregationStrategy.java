package com.mia_princz.aoc.common.day01.enterprise.domain.strategy;

import com.mia_princz.aoc.common.day01.enterprise.domain.model.ContainerIdentifierValueObject;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.MutableFrequencyCounterHolder;

import java.util.Map;

public interface FrequencyAggregationStrategy {

    void registeredOccurence(ContainerIdentifierValueObject identifierValueObject);

    Map<ContainerIdentifierValueObject, MutableFrequencyCounterHolder> exposeAggregatedFrequencies();
}
