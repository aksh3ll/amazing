package fr.akshell.structs;

public record Vector2D(int x, int y) {
    public static Vector2D of(int x, int y) {
        return new Vector2D(x, y);
    }

    public Vector2D translate(int dx, int dy) {
        return new Vector2D(x + dx, y +dy);
    }

    public Vector2D translate(Vector2D vector) {
        return translate(vector.x, vector.y);
    }

    @Override
    public int hashCode() {
        return (x + "," + y).hashCode();
    }

    @Override
    public String toString() {
        return "[" + x + "," + y + "]";
    }
}
