package org.adventofcode2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import org.junit.jupiter.api.Test;

public class Day01Test {
  private Day01 day01Example;
  private Day01 day01;

  public Day01Test() throws IOException {
    this.day01Example = new Day01("day-01-01.example.txt");
    this.day01 = new Day01("day-01-01.txt");
  }

  @Test
  void testExample01() {
    assertEquals(186276, this.day01Example.solvePart01());
  }

  @Test
  void testEscenario01() {
    assertEquals(225441216, this.day01.solvePart01());
  }

  @Test
  void testExample02() {
    assertEquals(193050, this.day01Example.solvePart02());
  }

  @Test
  void testEscenario02() {
    assertEquals(62025920, this.day01.solvePart02());
  }
}
