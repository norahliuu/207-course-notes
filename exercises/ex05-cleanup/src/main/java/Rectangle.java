/** A rectangle with a width and height. */
public class Rectangle {
    private double width;
    private double height;

    /**
   * Creates a rectangle with the given dimensions.
   *
   * @param w the width
   * @param h the height
   */
    public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
    }

    /**
   * Returns the rectangle's area.
   *
   * @return the width multiplied by the height
   */
    public double area() {
    return width * height;
    }

    /**
   * Scales the rectangle.
   *
   * @param factor the multiplier applied to width and height
   */
    public void scale(double factor) {
    width = width * factor;
    height = height * factor;
    }

    /**
   * Checks whether this rectangle has a larger area than another rectangle.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle has a strictly larger area
   */
    public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
        return true;
    } else {
        return false;
    }
    }
}