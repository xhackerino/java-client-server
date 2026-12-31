package studyGroup;

import java.io.Serializable;

/**
 * Coordinates
 */
public class Coordinates implements Serializable {

    private static final long serialVersionUID = 7895807501343981770L;

    private final Long x; //Not null
    private final double y; //Greater than -352

    /**
     * Coordinates constructor
     * @param x X coordinate. Not null
     * @param y Y coordinate. Greater than -352
     */
    public Coordinates(Long x, double y) {
        this.x = x;
        this.y = y;
    }
    /**
     * @return X coordinate. Not null
     * @throws IllegalArgumentException if a required field is null
     */
    public Long getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public String toString() {
        return "Coordinates{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
