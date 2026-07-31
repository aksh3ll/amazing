package fr.akshell.structs;

public record Vertex<T>(T edge, int distance) {
    public static <T> Vertex<T> of(T edge, int distance) {
        return new Vertex<>(edge, distance);
    }

    @Override
    public String toString() {
        return "<" + edge + ": " + distance + ">";
    }
}
