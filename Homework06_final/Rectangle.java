/*
 * Written By: Ethan Russell
 */

public class Rectangle implements Shape {
  double length;
  double width;

  public Rectangle(double length, double width) {
    if (length <= 0) {
      length = 10.0d;
    }

    if (width <= 0) {
      width = 10.0d;
    }
    this.length = length;
    this.width = width;
  }

  public String toString() {
    return "Rectangle Length: " + length + "  Width: " + width + " Area: " + getArea();
  }

  @Override
  public double getArea() {
    return length * width;
  }

  @Override
  public String toTSV() {
    return "Rectangle\t" + length + "\t" + width;
  }
}
