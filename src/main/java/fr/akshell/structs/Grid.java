package fr.akshell.structs;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public record Grid(int width, int height, char[][] grid) {

    public static Grid of(String[] lines) {
        if  (lines == null || lines.length == 0) {
            throw new IllegalArgumentException("Input lines cannot be null or empty");
        }
        int width = lines[0].length();
        int height = lines.length;
        char[][] grid = new char[height][width];
        for (int i = 0; i < height; i++) {
            grid[i] = lines[i].toCharArray();
        }
        return new Grid(width, height, grid);
    }

    public boolean isValidCoordinate(int x, int y) {
        return x >= 0 && y >= 0 && y < height && x < width;
    }

    public static Grid of(String input) {
        return of(Arrays.stream(input.split("\n"))
                        .filter(line -> !line.isBlank())
                        .toArray(String[]::new));
    }

    public Stream<Point> stream() {
        int characteristics = Spliterator.DISTINCT | Spliterator.SORTED | Spliterator.ORDERED;
        return StreamSupport.stream(
                Spliterators.spliterator(iterator(), (long) width * height, characteristics), false);
    }

    public Iterator<Point> iterator() {
        return new Iterator<>() {
            private int x = 0;
            private int y = 0;

            @Override
            public boolean hasNext() {
                return y < height;
            }

            @Override
            public Point next() {
                if (y == height) {
                    throw new java.util.NoSuchElementException();
                }
                Point current = Point.of(String.valueOf(grid[y][x]), x, y);
                x++;
                if (x == width) {
                    x = 0;
                    y++;
                }
                return current;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (char[] row : grid) {
            sb.append(row).append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Grid(int width1, int height1, char[][] grid2))) {
            return false;
        }
        if (width != width1 || height != height1) {
            return false;
        }
        for (int i = 0; i < height; i++) {
            if (!java.util.Arrays.equals(grid[i], grid2[i])) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        int result = java.util.Objects.hash(width, height);
        for (char[] row : grid) {
            result = 31 * result + java.util.Arrays.hashCode(row);
        }
        return result;
    }
}
