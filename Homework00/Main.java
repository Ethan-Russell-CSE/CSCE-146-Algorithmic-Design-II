/*
 * Written By: Ethan Russell
 */

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner keyboard = new Scanner(System.in);
    outer: while (true) {
      try {
        System.out.println("Welcome to the Vector Opperations Program!");
        System.out.println("Enter 1. To add 2 Vectors");
        System.out.println("Enter 2. To Subtract 2 Vectors");
        System.out.println("Enter 3. To Find the Magnitude of a Vector");
        System.out.println("Enter 9. To Quit");

        int mode = keyboard.nextInt();

        if (mode == 1 || mode == 2) {
          System.out.println("Enter the Size of the Vectors");
          int size = keyboard.nextInt();

          // read first vector from user
          float[] u = new float[size];
          System.out.println("Enter values for Vector1");
          for (int i = 0; i < size; i++) {
            u[i] = keyboard.nextFloat();
          }

          // read second vector from user
          float[] v = new float[size];
          System.out.println("Enter values for Vector2");
          for (int i = 0; i < size; i++) {
            v[i] = keyboard.nextFloat();
          }

          System.out.println("Result:");
          for (float component : u) {
            System.out.println(component);
          }

          if (mode == 1) { // correct symbol when adding or subtracting
            System.out.println("+");
          } else {
            System.out.println("+");
          }

          for (float component : v) {
            System.out.println(component);
          }

          System.out.println("=");

          for (int i = 0; i < size; i++) {
            if (mode == 1) {
              System.out.println(u[i] + v[i]);
            } else {
              System.out.println(u[i] - v[i]);
            }
          }
        } else if (mode == 3) {
          System.out.println("Enter the Size of the Vectors");
          int size = keyboard.nextInt();

          System.out.println("Enter values for the Vector");
          float sum = 0.0f;
          for (int i = 0; i < size; i++) {
            float component = keyboard.nextFloat();
            sum += Math.pow(component, 2); // add squares of vector components
          }

          float magnitude = (float) Math.sqrt(sum);

          System.out.println("The magnitude is: " + magnitude);
        } else if (mode == 9) {
          System.out.println("Goodbye!");
          break outer;
        } else { // restart if user inputs an invalid number
          System.out.println(mode + " is not a valid input");
        }
        System.out.println();
      } catch (Exception e) {
        System.out.println("Please give valid (numerical) input");
        System.out.println();
        keyboard.next();
      }
    }

    keyboard.close();
  }
}
