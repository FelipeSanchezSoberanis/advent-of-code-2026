package org.adventofcode2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import org.adventofcode2026.util.Coordinate;
import org.adventofcode2026.util.Grid;

public class Day03 {
  private Grid<Character> grid;

  public Day03(String input) throws IOException {
    this.grid =
        new Grid<Character>(
            Files.lines(
                    Path.of(
                        System.getProperty("user.dir"), "src", "main", "resources", "input", input))
                .map(line -> line.chars().mapToObj(c -> (char) c).collect(Collectors.toList()))
                .collect(Collectors.toList()));
  }

  public Integer solvePart01() {
    List<Coordinate> diagonalsStartCoordinates = new ArrayList<>();
    for (Integer i = 0; i < this.grid.getSize().i(); i++) {
      diagonalsStartCoordinates.add(new Coordinate(i, 0));
    }
    for (Integer j = 1; j < this.grid.getSize().j(); j++) {
      diagonalsStartCoordinates.add(new Coordinate(0, j));
    }

    List<List<Coordinate>> treesDiagonals =
        diagonalsStartCoordinates.stream()
            .map(
                diagonalStartCoordinate -> {
                  List<Coordinate> coordinates = new ArrayList<>();
                  for (Integer delta = 0;
                      this.grid
                          .get(
                              diagonalStartCoordinate.i() + delta,
                              diagonalStartCoordinate.j() + delta)
                          .isPresent();
                      delta++) {
                    if (this.grid
                        .get(
                            diagonalStartCoordinate.i() + delta,
                            diagonalStartCoordinate.j() + delta)
                        .map(character -> character.equals('#'))
                        .orElse(false)) {
                      coordinates.add(
                          new Coordinate(
                              diagonalStartCoordinate.i() + delta,
                              diagonalStartCoordinate.j() + delta));
                    }
                  }
                  return coordinates;
                })
            .collect(Collectors.toList());

    Integer squares = 0;
    for (List<Coordinate> treeDiagonal : treesDiagonals) {
      for (Integer i = 0; i < treeDiagonal.size(); i++) {
        for (Integer j = i + 1; j < treeDiagonal.size(); j++) {
          Coordinate cornerOne = treeDiagonal.get(i);
          Coordinate cornerTwo = treeDiagonal.get(j);
          if (this.grid
                  .get(cornerOne.i(), cornerTwo.j())
                  .map(character -> character.equals('#'))
                  .orElse(false)
              && this.grid
                  .get(cornerTwo.i(), cornerOne.j())
                  .map(character -> character.equals('#'))
                  .orElse(false)) {
            squares++;
          }
        }
      }
    }

    return squares;
  }

  public Integer solvePart02() {
    AtomicInteger squares = new AtomicInteger(0);
    this.grid.forEach(
        (cornerOneCharacter, cornerOneCoordinate) -> {
          if (!cornerOneCharacter.equals('#')) return;
          this.grid.forEach(
              (cornerTwoCharacter, cornerTwoCoordinate) -> {
                if (!cornerTwoCharacter.equals('#')
                    || cornerOneCoordinate.equals(cornerTwoCoordinate)) return;

                Integer deltaI = cornerTwoCoordinate.i() - cornerOneCoordinate.i();
                Integer deltaJ = cornerTwoCoordinate.j() - cornerOneCoordinate.j();

                Coordinate cornerThreeCoordinate =
                    new Coordinate(
                        cornerOneCoordinate.i() + deltaJ, cornerOneCoordinate.j() - deltaI);
                if (!this.grid
                    .get(cornerThreeCoordinate.i(), cornerThreeCoordinate.j())
                    .map(character -> character.equals('#'))
                    .orElse(false)) return;

                Coordinate cornerFourCoordinate =
                    new Coordinate(
                        cornerThreeCoordinate.i() + deltaI, cornerThreeCoordinate.j() + deltaJ);
                if (!this.grid
                    .get(cornerFourCoordinate.i(), cornerFourCoordinate.j())
                    .map(character -> character.equals('#'))
                    .orElse(false)) return;

                squares.addAndGet(1);
              });
        });
    return squares.get() / 4;
  }
}
