/*
 * Written By: Ethan Russell
 */

import java.io.File;
import java.util.Scanner;

public class FruitTreeTester {
  public static void main(String[] args) {
    LinkedBST<Fruit> fruitTree = new LinkedBST<Fruit>();
    Scanner keyboard = new Scanner(System.in);
    Scanner file = null;

    System.out.println("Welcome to the fruit tree!");

    while (file == null) {
      System.out.println("Please enter a Fruit File Name");
      String filename = keyboard.nextLine();
      try {
        file = new Scanner(new File(filename));
      } catch (Exception e) {
        e.printStackTrace();
      }
    }

    System.out.println("Populating tree file");

    while (file.hasNextLine()) {
      String[] fruit = file.nextLine().split("\t");

      if (fruit.length == 2) {
        fruitTree.add(new Fruit(fruit[0], Double.parseDouble(fruit[1])));
      }

    }

    System.out.println("Printing the in-order traversal");
    fruitTree.printInOrder();

    System.out.println();

    System.out.println("Printing the pre-order traversal");
    fruitTree.printPreOrder();

    System.out.println();

    System.out.println("Printing the post-order traversal");
    fruitTree.printPostOrder();

    System.out.println();

    System.out.println("Deleting Apple    0.4859853412170728");
    fruitTree.remove(new Fruit("Apple", 0.4859853412170728));
    System.out.println("Printing in-order traversal");
    fruitTree.printInOrder();

    file.close();
    keyboard.close();
  }
}
