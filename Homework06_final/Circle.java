/*
 * Written By: Ethan Russell
 */

public class Circle implements Shape {
  double radius;

  public Circle(Double radius) {
    if (radius <= 0) {
      radius = 10.0d;
    }
    this.radius = radius;
  }

  public String toString() {
    return "Circle Radius: " + radius + " Area: " + getArea();
  }

  @Override
  public double getArea() {
    return Math.PI * Math.pow(radius, 2);
  }

  @Override
  public String toTSV() {
    return "Circle\t" + radius;
  }
}
