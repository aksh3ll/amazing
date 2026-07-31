package fr.akshell.structs;

public record Point(String name, Vector2D position) {

     public static Point of(String name, int x, int y) {
         return new Point(name, new Vector2D(x, y));
     }

     @Override
     public String toString() {
         return "{\"" + name + "\", " + position + "}";
     }
}
