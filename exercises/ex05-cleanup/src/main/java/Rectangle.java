/**
 * Represents a rectangle with a width and height.
 */

public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with given dimensions.
   *
   * @param w the width of rectangle
   * @param h the height of rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of a rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by the given factor.
   *
   * @param factor the factor which we scale the rectangle by.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Determines whether this rectangle has a larger area than the other.
   *
   * @param other the rectangle we compare with
   * @return true if this rectangle has a larger area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
