/*
 * Written By: Ethan Russell
 */

public class Area implements Shape {
  Double area;

  public Area(double area) {
    if (area < 0) {
      area = 10;
    }
    this.area = area;
  }

  @Override
  public double getArea() {
    return area;
  }
}
