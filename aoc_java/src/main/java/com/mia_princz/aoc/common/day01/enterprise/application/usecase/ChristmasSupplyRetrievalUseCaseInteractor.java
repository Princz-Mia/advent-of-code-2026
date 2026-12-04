package com.mia_princz.aoc.common.day01.enterprise.application.usecase;

import com.mia_princz.aoc.common.day01.enterprise.application.port.out.InputSourceProvider;
import com.mia_princz.aoc.common.day01.enterprise.application.port.out.ResultPresentationOutputPort;
import com.mia_princz.aoc.common.day01.enterprise.application.port.out.TokenizationStrategy;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.TopKRankedIdentifierResultAggregateRoot;
import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.FrequencyRankingDirectionPolicy;
import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.RankedResultVisitor;
import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.TokKSelectionStrategy;
import com.mia_princz.aoc.common.day01.enterprise.framework.di.InjectPleaseIfItIsNotTooMuchTrouble;
import com.mia_princz.aoc.common.day01.enterprise.infrastructure.event.ComplianceAuditTrailIdentifierParsedEventListenerImpl;
import com.mia_princz.aoc.common.day01.enterprise.infrastructure.event.FrequencyAggregatingIdentiferParsedEventListenerImpl;

import java.math.BigInteger;

public class ChristmasSupplyRetrievalUseCaseInteractor {

    @InjectPleaseIfItIsNotTooMuchTrouble
    private InputSourceProvider inputSourceProvider;

    @InjectPleaseIfItIsNotTooMuchTrouble
    private TokenizationStrategy tokenizationStrategy;

    @InjectPleaseIfItIsNotTooMuchTrouble
    private FrequencyAggregatingIdentiferParsedEventListenerImpl frequencyAggregatingIdentiferParsedEventListener;

    @InjectPleaseIfItIsNotTooMuchTrouble
    private ComplianceAuditTrailIdentifierParsedEventListenerImpl complianceAuditTrailIdentifierParsedEventListener;

    @InjectPleaseIfItIsNotTooMuchTrouble
    private TokKSelectionStrategy tokKSelectionStrategy;

    @InjectPleaseIfItIsNotTooMuchTrouble
    private RankedResultVisitor<?> productComputingVisitor;

    @InjectPleaseIfItIsNotTooMuchTrouble
    private ResultPresentationOutputPort resultPresentationOutputPort;

    public void executeUseCase() {
        tokenizationStrategy.tokenizeAndPublish(inputSourceProvider.provideInputStream());
        var frequencies = frequencyAggregatingIdentiferParsedEventListener.exposeAggregatedFrequencies();
        for (FrequencyRankingDirectionPolicy rankingDirectionPolicy : FrequencyRankingDirectionPolicy.values()) {
            TopKRankedIdentifierResultAggregateRoot aggregateRoot = tokKSelectionStrategy.selectTopK(frequencies, rankingDirectionPolicy);
            BigInteger result = (BigInteger) aggregateRoot.accept(productComputingVisitor);
            resultPresentationOutputPort.presentResult(result);
            System.err.println(new StringBuilder().append((new StringBuilder().append("[AUDIT] Processed IDs via SOX-compliant mode: ").append(complianceAuditTrailIdentifierParsedEventListener.getTotalProcessedIdentifierCountForSoxCompliance()).toString())).append(" | Policy: ").append(rankingDirectionPolicy).append(" | Top ").append(aggregateRoot.rankedEntries().size()).append(": ").append(aggregateRoot.rankedEntries()).toString());
        }
    }
}
