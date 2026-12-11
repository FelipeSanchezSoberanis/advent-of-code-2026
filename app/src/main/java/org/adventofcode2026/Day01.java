package org.adventofcode2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Day01 {
  private List<Integer> ids;

  public Day01(String input) throws IOException {
    this.ids =
        Files.lines(
                Path.of(System.getProperty("user.dir"), "src", "main", "resources", "input", input))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
  }

  public Integer solvePart01() {
    return this.ids.stream()
        .collect(
            () -> new HashMap<Integer, Integer>(),
            (acc, id) -> {
              acc.put(id, acc.getOrDefault(id, 0) + 1);
            },
            (a, b) -> {})
        .entrySet()
        .stream()
        .sorted((a, b) -> b.getValue() - a.getValue())
        .limit(3)
        .reduce(1, (acc, entry) -> acc * entry.getKey(), (a, b) -> a * b);
  }

  public Integer solvePart02() {
    return this.ids.stream()
        .collect(
            () -> new HashMap<Integer, Integer>(),
            (acc, id) -> {
              acc.put(id, acc.getOrDefault(id, 0) + 1);
            },
            (a, b) -> {})
        .entrySet()
        .stream()
        .sorted((a, b) -> a.getValue() - b.getValue())
        .limit(3)
        .reduce(1, (acc, entry) -> acc * entry.getKey(), (a, b) -> a * b);
  }
}
