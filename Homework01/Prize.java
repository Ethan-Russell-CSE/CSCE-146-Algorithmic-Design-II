/* 
 * Written By: Ethan Russell
 */

public class Prize {
  String name;
  int price;

  public Prize(String name, int price) {
    this.name = name;
    this.price = price;
  }

  public int getPrice() {
    return price;
  }

  public String getName() {
    return name;
  }
}
