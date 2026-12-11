package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import org.junit.jupiter.api.Test;

public class Day02Test {
  private Day02 day02Example01;
  private Day02 day02Example02;
  private Day02 day02Example03;
  private Day02 day02;

  public Day02Test() throws IOException {
    this.day02Example01 = new Day02("day-02-01.example.txt");
    this.day02Example02 = new Day02("day-02-02.example.txt");
    this.day02Example03 = new Day02("day-02-03.example.txt");
    this.day02 = new Day02("day-02-01.txt");
  }

  @Test
  void testExample01() {
    assertEquals(11, this.day02Example01.solvePart01());
  }

  @Test
  void testExample02() {
    assertEquals(30, this.day02Example02.solvePart01());
  }

  @Test
  void testExample03() {
    assertEquals(35, this.day02Example03.solvePart01());
  }

  @Test
  void testEscenario01() {
    assertEquals(35, this.day02.solvePart01());
  }
}
