/*
 * Written By: Ethan Russell
 */

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner keyboard = new Scanner(System.in);
    while (true) {
      LinkedList<SortString> strings = new LinkedList<SortString>();
      System.out.println(
          "Enter any number of strings and I will sort by SORT’s.  Once you’re done entering sentences enter “quit”.");
      System.out.println();

      String input;
      input = keyboard.nextLine();

      while (!input.equalsIgnoreCase("quit")) {
        strings.add(new SortString(input));

        input = keyboard.nextLine();
      }

      LinkedList.sort(strings);

      System.out.println("sort SORTED!");

      strings.print();
      System.out.println();
      System.out.println("Would you like to sort more Strings?");

      input = keyboard.nextLine();
      if (input.equalsIgnoreCase("no")) {
        break;
      }
    }

    System.out.println("Goodbye!");

    keyboard.close();

  }
}
