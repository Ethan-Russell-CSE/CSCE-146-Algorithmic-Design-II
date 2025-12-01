/* 
 * Written By: Ethan Ruseell
 */

import java.io.File;
import java.util.Scanner;
import java.lang.Math;

public class Showdown {

  public static void main(String[] args) {
    System.out.println("Welcome to the showcase show down!");
    try {
      Scanner input = new Scanner(new File("./prizeList.txt"));
      Scanner keyboard = new Scanner(System.in);
      LinkedList<Prize> prizeList = new LinkedList<Prize>();

      while (input.hasNextLine()) {
        String[] prize = input.nextLine().split("\t");
        if (prize.length == 2) { // regect improper lines
          prizeList.add(new Prize(prize[0], Integer.parseInt(prize[1])));
        }
      }

      while (true) {
        int cost = 0;

        int[] chosenIndices = new int[5];
        int prizeListSize = prizeList.getSize();
        int index = (int) (Math.random() * prizeListSize);
        System.out.println("Your prizes are:");

        for (int i = 0; i < chosenIndices.length; i++) {
          boolean loop = true;
          while (loop) {
            loop = false;
            for (int j : chosenIndices) {
              if (i == index) {
                index += 1;
                loop = true;
              }
            }
            index = index % prizeListSize; // ensure index is within the collection
          }
          Prize chosenPrize = prizeList.get_item(index);
          cost += chosenPrize.getPrice();
          System.out.println(chosenPrize.getName());
          // fairly generate random items from a collection without altering it;
          index = (index + (int) (Math.random() * prizeListSize) - i) % prizeListSize;
        }

        System.out.println(
            "You must guess the total cost of the prizes without going over and within $1,300 of its actual price");
        System.out.println("Enter your guess:");

        int guess = keyboard.nextInt();

        if (cost - guess < 1300 && cost - guess > 0) {
          // win
          System.out.println("The actual cost was " + cost);
          System.out.println("You win!!!");
        } else if (guess > cost) {
          System.out.println("The actual cost was " + cost);
          System.out.println("Your guess was over. You lose");
        } else {
          System.out.println("The actual cost was " + cost);
          System.out.println("Your guess was close, but not close enough. You lose.");
        }

        System.out.println("Would you like to quit? Enter \"yes\" to quit");
        if (keyboard.next().equalsIgnoreCase("yes")) {
          break;
        }

      }

      System.out.println("Goodbye!");

      input.close();
    } catch (Exception e) {
      e.printStackTrace();
    }

  }
}
