package com.mia_princz.aoc.common.day01.enterprise;

import com.mia_princz.aoc.common.day01.enterprise.adapter.in.FileSystemOrStandardInputSourceProviderImpl;
import com.mia_princz.aoc.common.day01.enterprise.adapter.in.StreamingDigitSequenceTokenizationStrategyImpl;
import com.mia_princz.aoc.common.day01.enterprise.adapter.out.StandardOutputResultPresentationAdapterImpl;
import com.mia_princz.aoc.common.day01.enterprise.application.usecase.ChristmasSupplyRetrievalUseCaseInteractor;
import com.mia_princz.aoc.common.day01.enterprise.framework.banner.EnterpriseBannerRenderingServiceUtility;
import com.mia_princz.aoc.common.day01.enterprise.framework.config.CommandLineArgumentValueHolder;
import com.mia_princz.aoc.common.day01.enterprise.framework.config.EnterpriseXmlConfigurationPropertiesLoader;
import com.mia_princz.aoc.common.day01.enterprise.framework.di.EnterpriseApplicationContext;
import com.mia_princz.aoc.common.day01.enterprise.framework.di.EnterpriseApplicationContextBuilder;
import com.mia_princz.aoc.common.day01.enterprise.infrastructure.aggregation.HashMapBackedFrequencyAggregationStrategyFactoryBeanImpl;
import com.mia_princz.aoc.common.day01.enterprise.infrastructure.computation.ProductComputingRankedResultVisitorImpl;
import com.mia_princz.aoc.common.day01.enterprise.infrastructure.event.ComplianceAuditTrailIdentifierParsedEventListenerImpl;
import com.mia_princz.aoc.common.day01.enterprise.infrastructure.event.FrequencyAggregatingIdentiferParsedEventListenerImpl;
import com.mia_princz.aoc.common.day01.enterprise.infrastructure.event.SynchronousIdentifierParsedEventPublisherImpl;
import com.mia_princz.aoc.common.day01.enterprise.infrastructure.ranking.ComparatorDrivenSinglePassTopKSelectionStrategyImpl;

public class Day01Enterprise {

    private Day01Enterprise() {
        throw new UnsupportedOperationException("Day01Enterprise is a utility class");
    }

    public static void main(String[] args) {
        EnterpriseBannerRenderingServiceUtility.renderCorporateBannerToStandardErrorStream();

        EnterpriseApplicationContext applicationContext = EnterpriseApplicationContextBuilder.newBuilder()
                .withSingletonInstance(EnterpriseXmlConfigurationPropertiesLoader.loadDefaultConfiguration())
                .withSingletonInstance(new CommandLineArgumentValueHolder(args))
                .withBeanDefinition(FileSystemOrStandardInputSourceProviderImpl.class)
                .withBeanDefinition(StreamingDigitSequenceTokenizationStrategyImpl.class)
                .withBeanDefinition(SynchronousIdentifierParsedEventPublisherImpl.class)
                .withBeanDefinition(FrequencyAggregatingIdentiferParsedEventListenerImpl.class)
                .withBeanDefinition(ComplianceAuditTrailIdentifierParsedEventListenerImpl.class)
                .withBeanDefinition(HashMapBackedFrequencyAggregationStrategyFactoryBeanImpl.class)
                .withBeanDefinition(ComparatorDrivenSinglePassTopKSelectionStrategyImpl.class)
                .withBeanDefinition(ProductComputingRankedResultVisitorImpl.class)
                .withBeanDefinition(StandardOutputResultPresentationAdapterImpl.class)
                .withBeanDefinition(ChristmasSupplyRetrievalUseCaseInteractor.class)
                .build();

        applicationContext.getBean(ChristmasSupplyRetrievalUseCaseInteractor.class).executeUseCase();
    }
}