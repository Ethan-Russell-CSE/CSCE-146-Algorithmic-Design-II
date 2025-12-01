/*
 * Written By: Ethan Russell
 */

public class Fruit implements Comparable<Fruit> {
  String type;
  double weight;

  public Fruit() {
    type = "apple";
    weight = 1.0d;
  }

  public Fruit(String type, double weight) {
    if (type == null) {
      type = "apple";
    }
    if (weight < 0.0d) {
      weight = 1.0d;
    }

    this.type = type;
    this.weight = weight;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    if (type == null) {
      type = "apple";
    }

    this.type = type;
  }

  public double getWeight() {
    return weight;
  }

  public void setWeight(double weight) {
    if (weight < 0.0d) {
      weight = 1.0d;
    }
    this.weight = weight;
  }

  @Override
  public String toString() {
    return "Type:" + type + " Weight: " + weight;
  }

  @Override
  public int compareTo(Fruit other) {
    int compare = ((Double) weight).compareTo(other.weight);
    if (compare == 0) {
      compare = type.compareTo(other.type);
    }
    return compare;
  }

}
