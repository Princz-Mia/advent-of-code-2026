"""Advent of Code 2026 - Day 1: Dusty Shed."""
import re
import sys
from collections import Counter
from heapq import nsmallest
from math import prod
from pathlib import Path

DEFAULT_INPUT = Path(__file__).parents[1] / "aoc_python/resources/day01/input.txt"


def count_ids(text: str) -> Counter[int]:
    return Counter(map(int, re.findall(r"\d+", text)))


def part1(counts: Counter[int]) -> int:
    """Product of the three most frequent IDs."""
    return prod(id_ for id_, _ in counts.most_common(3))


def part2(counts: Counter[int]) -> int:
    """Product of the three least frequent IDs."""
    return prod(nsmallest(3, counts, key=counts.get))


if __name__ == "__main__":
    path = Path(sys.argv[1]) if len(sys.argv) > 1 else DEFAULT_INPUT
    counts = count_ids(path.read_text())
    print(part1(counts))
    print(part2(counts))
