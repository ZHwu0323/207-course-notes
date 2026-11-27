/**
 * Represents a rectangle with width and height.
 */
public class Rectangle {

  private double width;
  private double height;

  /**
   * Constructs a new Rectangle with the given width and height.
   *
   * @param w the width
   * @param h the height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by the given factor.
   *
   * @param factor the factor by which to scale
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Reports whether this rectangle has a larger area than another rectangle.
   *
   * @param other the other rectangle to compare with
   * @return true if this rectangle is larger, false otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
