package com.mia_princz.aoc.common.day01;

import java.io.IOException;
import java.util.Comparator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public final class Day01 {

    private static final Pattern NUMBER = Pattern.compile("\\d+");

    public static void main(String[] args) throws IOException {
        try (var in = Day01.class.getResourceAsStream("/day01/input.txt")) {
            var counts = countIds(new String(in.readAllBytes()));
            System.out.println(part1(counts));
            System.out.println(part2(counts));
        }
    }

    static Map<Integer, Long> countIds(String input) {
        return NUMBER.matcher(input).results()
                .map(MatchResult::group)
                .collect(groupingBy(Integer::parseInt, counting()));
    }

    /** Product of the three most frequent IDs. */
    static long part1(Map<Integer, Long> counts) {
        return productOfFirstThree(counts, Entry.<Integer, Long>comparingByValue().reversed());
    }

    /** Product of the three least frequent IDs. */
    static long part2(Map<Integer, Long> counts) {
        return productOfFirstThree(counts, Entry.comparingByValue());
    }

    /** Ties on frequency are broken by the smaller ID, so the result is deterministic. */
    private static long productOfFirstThree(Map<Integer, Long> counts, Comparator<Entry<Integer, Long>> byFrequency) {
        return counts.entrySet().stream()
                .sorted(byFrequency.thenComparing(Entry.comparingByKey()))
                .limit(3)
                .mapToLong(Entry::getKey)
                .reduce(1, Math::multiplyExact);
    }
}
