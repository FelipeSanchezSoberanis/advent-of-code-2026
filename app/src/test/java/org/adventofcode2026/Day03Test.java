package org.adventofcode2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import org.junit.jupiter.api.Test;

public class Day03Test {
  private Day03 day03Example01;
  private Day03 day03Example02;
  private Day03 day03Example03;
  private Day03 day03Example04;
  private Day03 day03Example05;
  private Day03 day03Example06;
  private Day03 day03Example07;
  private Day03 day03Example08;
  private Day03 day03Example09;
  private Day03 day03Example10;
  private Day03 day03Escenario01;

  public Day03Test() throws IOException {
    this.day03Example01 = new Day03("day-03-01.example.txt");
    this.day03Example02 = new Day03("day-03-02.example.txt");
    this.day03Example03 = new Day03("day-03-03.example.txt");
    this.day03Example04 = new Day03("day-03-04.example.txt");
    this.day03Example05 = new Day03("day-03-05.example.txt");
    this.day03Example06 = new Day03("day-03-06.example.txt");
    this.day03Example07 = new Day03("day-03-07.example.txt");
    this.day03Example08 = new Day03("day-03-08.example.txt");
    this.day03Example09 = new Day03("day-03-09.example.txt");
    this.day03Example10 = new Day03("day-03-10.example.txt");
    this.day03Escenario01 = new Day03("day-03-01.txt");
  }

  @Test
  void testExample01() {
    assertEquals(1, this.day03Example01.solvePart01());
  }

  @Test
  void testExample02() {
    assertEquals(1, this.day03Example02.solvePart01());
  }

  @Test
  void testExample03() {
    assertEquals(1, this.day03Example03.solvePart01());
  }

  @Test
  void testExample04() {
    assertEquals(1, this.day03Example04.solvePart01());
  }

  @Test
  void testExample05() {
    assertEquals(2, this.day03Example05.solvePart01());
  }

  @Test
  void testExample06() {
    assertEquals(2, this.day03Example06.solvePart01());
  }

  @Test
  void testExample07() {
    assertEquals(2, this.day03Example07.solvePart01());
  }

  @Test
  void testExample08() {
    assertEquals(2, this.day03Example08.solvePart01());
  }

  @Test
  void testExample09() {
    assertEquals(5, this.day03Example09.solvePart01());
  }

  @Test
  void testExample10() {
    assertEquals(30, this.day03Example10.solvePart01());
  }

  @Test
  void testEscenario01() {
    assertEquals(279, this.day03Escenario01.solvePart01());
  }
}
