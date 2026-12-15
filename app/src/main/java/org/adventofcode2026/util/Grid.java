package org.adventofcode2026.util;

import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;

public class Grid<T> {
  private List<List<T>> grid;

  public Grid(List<List<T>> grid) {
    this.grid = grid;
  }

  public Optional<T> get(Integer i, Integer j) {
    if (i < 0 || i >= this.grid.size()) return Optional.empty();
    if (j < 0 || j >= this.grid.get(0).size()) return Optional.empty();
    return Optional.of(this.grid.get(i).get(j));
  }

  public Coordinate getSize() {
    return new Coordinate(this.grid.size(), this.grid.get(0).size());
  }

  public void forEach(BiConsumer<T, Coordinate> biConsumer) {
    for (Integer i = 0; i < this.getSize().i(); i++) {
      for (Integer j = 0; j < this.getSize().j(); j++) {
        biConsumer.accept(this.get(i, j).orElseThrow(), new Coordinate(i, j));
      }
    }
  }

  public void prettyPrint() {
    for (Integer i = 0; i < this.getSize().i(); i++) {
      for (Integer j = 0; j < this.getSize().j(); j++) {
        this.get(i, j).ifPresent(k -> System.out.print(k));
      }
      System.out.println();
    }
  }
}
