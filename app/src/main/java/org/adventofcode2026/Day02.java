package org.adventofcode2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Day02 {
  private String program;
  private String pattern;

  public Day02(String input) throws IOException {
    this.pattern = "roygbv";
    this.program =
        Files.lines(
                Path.of(System.getProperty("user.dir"), "src", "main", "resources", "input", input))
            .collect(Collectors.joining());
  }

  public Integer solvePart01() {
    Integer patternPointer = 1;
    Integer programPointer = 0;

    while (programPointer < this.program.length()) {
      char programChar = this.program.charAt(programPointer % this.program.length());
      char patternChar = this.pattern.charAt(patternPointer % this.pattern.length());
      if (programChar == patternChar) {
        programPointer++;
      }
      patternPointer++;
    }

    return patternPointer - 1;
  }

  public Integer solvePart02() {
    List<Character> order = List.of('r', 'v', 'b', 'g', 'y', 'o');
    HashMap<Character, Integer> countPerCharacter =
        this.program
            .chars()
            .mapToObj(i -> (char) i)
            .collect(
                () -> new HashMap<Character, Integer>(),
                (acc, character) -> {
                  acc.put(character, acc.getOrDefault(character, 0) + 1);
                },
                (a, b) -> {});
    String sortedProgram =
        order.stream()
            .filter(i -> countPerCharacter.containsKey(i) && countPerCharacter.get(i) > 0)
            .map(i -> String.valueOf(i).repeat(countPerCharacter.get(i)))
            .collect(Collectors.joining());

    Integer patternPointer = 1;
    Integer programPointer = 0;

    while (programPointer < sortedProgram.length()) {
      char programChar = sortedProgram.charAt(programPointer % sortedProgram.length());
      char patternChar = this.pattern.charAt(patternPointer % this.pattern.length());
      if (programChar == patternChar) {
        programPointer++;
      }
      patternPointer++;
    }

    return patternPointer - 1;
  }
}
