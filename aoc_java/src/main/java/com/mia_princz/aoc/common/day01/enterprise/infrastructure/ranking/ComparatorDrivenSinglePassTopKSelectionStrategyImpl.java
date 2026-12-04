package com.mia_princz.aoc.common.day01.enterprise.infrastructure.ranking;

import com.mia_princz.aoc.common.day01.enterprise.domain.exception.InsufficientDistinctIdentifierCardinalityException;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.ContainerIdentifierValueObject;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.MutableFrequencyCounterHolder;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.RankedIdentifierFrequencyEntry;
import com.mia_princz.aoc.common.day01.enterprise.domain.model.TopKRankedIdentifierResultAggregateRoot;
import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.FrequencyRankingDirectionPolicy;
import com.mia_princz.aoc.common.day01.enterprise.domain.strategy.TokKSelectionStrategy;
import com.mia_princz.aoc.common.day01.enterprise.framework.config.EnterpriseConfigurationProperties;
import com.mia_princz.aoc.common.day01.enterprise.framework.di.InjectPleaseIfItIsNotTooMuchTrouble;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class ComparatorDrivenSinglePassTopKSelectionStrategyImpl implements TokKSelectionStrategy {

    @InjectPleaseIfItIsNotTooMuchTrouble
    private EnterpriseConfigurationProperties configurationProperties;

    @Override
    public TopKRankedIdentifierResultAggregateRoot selectTopK(Map<ContainerIdentifierValueObject, MutableFrequencyCounterHolder> frequencies,
                                                              FrequencyRankingDirectionPolicy rankingDirectionPolicy) {
        int k = configurationProperties.getTopKSelectionCardinality();
        if (frequencies.size() < k) {
            throw new InsufficientDistinctIdentifierCardinalityException(k, frequencies.size());
        }

        Comparator<RankedIdentifierFrequencyEntry> comparator = rankingDirectionPolicy.provideComparator();
        List<RankedIdentifierFrequencyEntry> leaderboard = new ArrayList<>(k + 1);
        for (var entry : frequencies.entrySet()) {
            var candidate = new RankedIdentifierFrequencyEntry(entry.getKey(), entry.getValue().getFrequency());
            if (leaderboard.size() == k && comparator.compare(candidate, leaderboard.get(k - 1)) >= 0) {
                continue;
            }
            int position = leaderboard.size();
            while (position > 0 && comparator.compare(candidate, leaderboard.get(position - 1)) < 0) {
                position--;
            }
            leaderboard.add(position, candidate);
            if (leaderboard.size() > k) {
                leaderboard.remove(k);
            }
        }
        return new TopKRankedIdentifierResultAggregateRoot(List.copyOf(leaderboard));
    }
}
