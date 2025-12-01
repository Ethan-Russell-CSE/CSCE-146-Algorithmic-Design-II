/*
 * Written By: Ethan Russell
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    LinkedBST<Shape> shapeTree = new LinkedBST<>();
    System.out.println("Welcome to the Shape Tree!");

    Scanner keyboard = new Scanner(System.in);

    while (true) {
      System.out.println("Enter 1. To Read a Shape Tree from a File.");
      System.out.println("Enter 2. To Print a Tree Traversal to the Console");
      System.out.println("Enter 3. To Add a Shape.");
      System.out.println("Enter 4. To Remove a Shape.");
      System.out.println("Enter 5. To Search for a Shape.");
      System.out.println("Enter 6. To Find the Shape with the Max Area.");
      System.out.println("Enter 7. To Remove All Shapes Greater than an Area.");
      System.out.println("Enter 8. To Print Shape Tree to File.");
      System.out.println("Enter 0. To Quit.");

      int choice = keyboard.nextInt();
      keyboard.nextLine();

      if (choice == 1) {
        System.out.println("Enter the file's name");
        String filename = keyboard.nextLine();
        try {
          Scanner file = new Scanner(new File(filename));
          while (file.hasNextLine()) {
            String[] shape = file.nextLine().split("\t");
            if (shape.length > 0) { // ensure line has the valid lengths for the given type
              if (shape[0].equalsIgnoreCase("rectangle") && shape.length == 3) {
                shapeTree.add(new Rectangle(Double.parseDouble(shape[1]), Double.parseDouble(shape[2])));
              } else if (shape[0].equalsIgnoreCase("circle") && shape.length == 2) {
                shapeTree.add(new Circle(Double.parseDouble(shape[1])));
              } else if (shape[0].equalsIgnoreCase("right triangle") && shape.length == 3) {
                shapeTree.add(new RightTriangle(Double.parseDouble(shape[1]), Double.parseDouble(shape[2])));
              }
            }
          }
          file.close();

          System.out.println("Printing after Reading In-Order");
          shapeTree.printInOrder();

        } catch (FileNotFoundException e) {
          System.out.println(filename + " is not in this directory");
        } catch (Exception e) {
          e.printStackTrace();
        }
      } else if (choice == 2) {
        System.out.println("Which traversal?");
        System.out.println("Enter 1. For Pre-order.");
        System.out.println("Enter 2. For In-order");
        System.out.println("Enter 3. For Post-order");

        choice = keyboard.nextInt();
        keyboard.nextLine();
        if (choice == 1) {
          shapeTree.printPreOrder();
        } else if (choice == 2) {
          shapeTree.printInOrder();
        } else if (choice == 3) {
          shapeTree.printPostOrder();
        } else {
          System.out.println("that is not a valid choice");
        }
      } else if (choice == 3) {
        System.out.println("Enter the type of shape to add");
        Shape shape = getShape(keyboard);
        if (shape != null) {
          shapeTree.add(shape);
        }
      } else if (choice == 4) {
        System.out.println("Enter the type of shape to remove");
        Shape shape = getShape(keyboard);
        if (shape != null) {
          shapeTree.remove(shape);
        }
      } else if (choice == 5) {
        System.out.println("Enter the type of shape to Search");
        Shape shape = getShape(keyboard);
        boolean found = false;
        if (shape != null) {
          found = shapeTree.search(shape);
        }

        System.out.println("Was the shape in the tree? " + found);
      } else if (choice == 6) {
        Shape greatest = shapeTree.max();
        System.out.println("The shape with the max area " + greatest);
      } else if (choice == 7) {
        System.out.println("Enter the maximum area");

        double max = keyboard.nextDouble();
        keyboard.nextLine();

        shapeTree.removeGreater(new Area(max)); // Area class allows for using this method generically
      } else if (choice == 8) {
        System.out.println("Enter the file's name");

        String filename = keyboard.nextLine();

        try {
          PrintWriter file = new PrintWriter(new File(filename));
          shapeTree.inOrder(shape -> {
            file.println(shape.toTSV()); // write each line to the file
          });
          file.close();
        } catch (Exception e) {
          e.printStackTrace();
        }

      } else if (choice == 0) {
        break;
      } else {
        System.out.println("please enter a valid integer");
      }
      System.out.println();
    }

    System.out.println();
    System.out.println("Goodbye!");
    keyboard.close();
  }

  private static Shape getShape(Scanner keyboard) { // extracted common functionality to new method
    String type = keyboard.nextLine();
    if (type.equalsIgnoreCase("rectangle")) {
      System.out.println("Enter the length followed by the width");
      double length = keyboard.nextDouble();
      keyboard.nextLine();
      double width = keyboard.nextDouble();
      keyboard.nextLine();
      return new Rectangle(length, width);
    } else if (type.equalsIgnoreCase("circle")) {
      System.out.println("Enter the radius");
      double radius = keyboard.nextDouble();
      keyboard.nextLine();
      return new Circle(radius);
    } else if (type.equalsIgnoreCase("right triangle")) {
      System.out.println("Enter the base followed by the height");
      double base = keyboard.nextDouble();
      keyboard.nextLine();
      double height = keyboard.nextDouble();
      keyboard.nextLine();
      return new RightTriangle(base, height);
    }
    return null; // no shape can be created with the given input
  }
}
