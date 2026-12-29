package me.adamix.platformer;

import java.util.Objects;

public class str {
    public int x;
    public int y;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        str str = (str) o;
        return x == str.x && y == str.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
