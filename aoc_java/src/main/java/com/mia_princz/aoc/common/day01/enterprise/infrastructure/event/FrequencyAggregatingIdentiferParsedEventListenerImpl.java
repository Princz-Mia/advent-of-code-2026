package com.mia_princz.aoc.common.day01.enterprise.infrastructure.event;

import com.mia_princz.aoc.common.day01.enterprise.application.event.IdentifierParsedEventListener;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.ContainerIdentifierValueObject;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.MutableFrequencyCounterHolder;
import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.FrequencyAggregationStrategy;
import com.mia_princz.aoc.common.day01.enterprise.framework.di.InjectPleaseIfItIsNotTooMuchTrouble;
import com.mia_princz.aoc.common.day01.enterprise.infrastructure.aggregation.AbstractFrequencyAggregationStrategyFactoryBean;

import java.util.Map;

public class FrequencyAggregatingIdentiferParsedEventListenerImpl implements IdentifierParsedEventListener {

    @InjectPleaseIfItIsNotTooMuchTrouble
    private AbstractFrequencyAggregationStrategyFactoryBean frequencyAggregationStrategyFactoryBean;

    private FrequencyAggregationStrategy lazilyInitializedFrequencyAggregationStrategy;

    @Override
    public void onIdentifierParsed(ContainerIdentifierValueObject identifierParsedEvent) {
        obtainStrategy().registeredOccurence(identifierParsedEvent);
    }

    public Map<ContainerIdentifierValueObject, MutableFrequencyCounterHolder> exposeAggregatedFrequencies() {
        return obtainStrategy().exposeAggregatedFrequencies();
    }

    private FrequencyAggregationStrategy obtainStrategy() {
        if (lazilyInitializedFrequencyAggregationStrategy == null) {
            lazilyInitializedFrequencyAggregationStrategy = frequencyAggregationStrategyFactoryBean.createFrequencyAggregationStrategyInstances();
        }
        return lazilyInitializedFrequencyAggregationStrategy;
    }
}
