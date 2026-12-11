package org.adventofcode2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import org.junit.jupiter.api.Test;

public class Day02Test {
  private Day02 day02Example01;
  private Day02 day02Example02;
  private Day02 day02Example03;
  private Day02 day02Example04;
  private Day02 day02Example05;
  private Day02 day02Example06;
  private Day02 day02;

  public Day02Test() throws IOException {
    this.day02Example01 = new Day02("day-02-01.example.txt");
    this.day02Example02 = new Day02("day-02-02.example.txt");
    this.day02Example03 = new Day02("day-02-03.example.txt");
    this.day02Example04 = new Day02("day-02-04.example.txt");
    this.day02Example05 = new Day02("day-02-05.example.txt");
    this.day02Example06 = new Day02("day-02-06.example.txt");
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
    assertEquals(3337, this.day02.solvePart01());
  }

  @Test
  void testExample04() {
    assertEquals(33, this.day02Example04.solvePart02());
  }

  @Test
  void testExample05() {
    assertEquals(55, this.day02Example05.solvePart02());
  }

  @Test
  void testExample06() {
    assertEquals(103, this.day02Example06.solvePart02());
  }

  @Test
  void testEscenario02() {
    assertEquals(5539, this.day02.solvePart02());
  }
}
