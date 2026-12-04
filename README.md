# Advent of Code 2026

My solutions for [Advent of Code 2026](https://adventofcode.com/2026).

## Progress

| Day | Puzzle | Part 1 | Part 2 | Solutions |
|:---:|--------|:------:|:------:|-----------|
| 1 | [Dusty Shed](https://adventofcode.com/2026/day/1) | ⭐ | ⭐ | [Python](aoc_python/day01.py), [Java (Stream API)](aoc_java/src/main/java/com/mia_princz/aoc/common/day01/Day01.java), [Java EE](aoc_java/src/main/java/com/mia_princz/aoc/common/day01/enterprise) |

## Day 1: how a joke got out of hand

Day 1 is a short puzzle: count the IDs, then multiply the three most common ones (and in part 2, the three least common ones). It started with a joke about how a "proper" enterprise Java solution would solve this problem.

The **Enterprise Edition** is 38 classes, including:

- its own dependency injection container, driven by the `@InjectPleaseIfItIsNotTooMuchTrouble` annotation
- an XML configuration (`synergyLevel = MAXIMUM`, `blockchainEnabled = soon`)
- every parsed ID published as an event, with a SOX compliance audit listener
- an `AbstractFrequencyAggregationStrategyFactoryBean` that wraps a `HashMap`
- a Visitor for a single multiplication
- hexagonal architecture, with a port and an adapter for one `println`

It still gives the right answer, and it still runs in linear time.

A joke shouldn't be the only solution, so Day 1 also has a short **Java Stream API** version and a **Python** version. All three give the same answers.

From Day 2 on, I'm solving the puzzles **in Python only**. Writing every day in several languages takes too much time, and the Enterprise Edition was a one-time joke.

## Project structure

```
aoc_python/                                        Python solutions (all days)
  day01.py
  resources/dayXX/input.txt                        (not committed)
aoc_java/                                          Maven project, Java 25 (Day 1 only)
  src/main/java/com/mia_princz/aoc/common/day01/
    Day01.java                                     Stream API solution
    enterprise/                                    Enterprise Edition
  src/main/resources/dayXX/input.txt               (not committed)
```

## Running

**Python** (3.9+)

```bash
python aoc_python/day01.py                     # reads aoc_python/resources/day01/input.txt
python aoc_python/day01.py path/to/input.txt
```

**Java** (from the `aoc_java` folder)

```bash
# Stream API: reads src/main/resources/day01/input.txt from the classpath
mvn -q compile exec:java -Dexec.mainClass=com.mia_princz.aoc.common.day01.Day01

# Enterprise Edition: expects the input path as an argument
mvn -q compile exec:java -Dexec.mainClass=com.mia_princz.aoc.common.day01.enterprise.Day01Enterprise -Dexec.args="src/main/resources/day01/input.txt"
```

Every solution prints the answer to part 1, then part 2. The Enterprise Edition also prints a corporate banner and an audit log to stderr, so stdout only contains the answers.

## Puzzle inputs

The puzzle inputs are not part of this repository, because the creator of Advent of Code asks people not to share them. To run the solutions, download your own input from the puzzle page and save it to the paths above.
