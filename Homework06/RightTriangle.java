/*
 * Written By: Ethan Russell
 */

public class RightTriangle implements Shape {
  double base;
  double height;

  public RightTriangle(double base, double height) {
    if (base <= 0) {
      base = 10.0d;
    }
    if (height <= 0) {
      height = 10.0d;
    }

    this.base = base;
    this.height = height;
  }

  public String toString() {
    return "Right Triangle Base: " + base + " Height: " + height + " Area: " + getArea();
  }

  @Override
  public double getArea() {
    return base * height * 0.5d;
  }

  @Override
  public String toTSV() {
    return "Right Triangle\t" + base + "\t" + height;
  }
}
