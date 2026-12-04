package com.mia_princz.aoc.common.day01.enterprise.domain.strategy;

import com.mia_princz.aoc.common.day01.enterprise.domain.model.ContainerIdentifierValueObject;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.MutableFrequencyCounterHolder;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.TopKRankedIdentifierResultAggregateRoot;

import java.util.Map;

public interface TokKSelectionStrategy {

    TopKRankedIdentifierResultAggregateRoot selectTopK(Map<ContainerIdentifierValueObject, MutableFrequencyCounterHolder> frequencies,
                                                       FrequencyRankingDirectionPolicy rankingDirectionPolicy);
}
