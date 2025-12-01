/* 
 * Written By: Ethan Russell
 */

public interface Shape extends Comparable<Shape> {
  public double getArea();

  default public int compareTo(Shape other) {
    double otherArea = other.getArea();
    double thisArea = this.getArea();
    if (otherArea > thisArea) {
      return -1;
    } else if (thisArea > otherArea) {
      return 1;
    } else {
      return 0;
    }
  }

  public String toTSV();
}
