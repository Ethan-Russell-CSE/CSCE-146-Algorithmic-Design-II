/*
 * Written By: Ethan Russell 
 */

public class GroceryItem {
  String name;
  double value;

  public GroceryItem() {
    name = "none";
    value = 0.0d;
  }

  public GroceryItem(String name, double value) {
    if (name != null) {
      this.name = name;
    } else {
      this.name = "none";
    }
    this.value = value;
  }

  public String toString() {
    return "Grocery Item Name: " + name + " Value: " + value;
  }

  public boolean equals(GroceryItem other) {
    return name.equals(other.name) && value == other.value;
  }
}
