package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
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
}
