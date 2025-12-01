/*
 * Written By: Ethan Russell
 */

import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner keyboard = new Scanner(System.in);

    System.out.println("Welcome to the Video Game Database!");

    LinkedList<Game> game_list = new LinkedList<Game>();
    LinkedList<Game> search_list = new LinkedList<Game>();

    while (true) {
      System.out.println("Enter 1 to load the video game database");
      System.out.println("Enter 2 to search the database");
      System.out.println("Enter 3 to print current results to the console");
      System.out.println("Enter 4 to print current results to file");
      System.out.println("Enter 0 to quit");

      int option = keyboard.nextInt();
      keyboard.nextLine(); // handle unconsumed \n

      if (option == 1) {
        try {
          System.out.println("Enter the file name");
          String uri = keyboard.nextLine();
          // unsafe: usage of user input as unchecked file path
          Scanner input = new Scanner(new File(uri));
          while (input.hasNextLine()) {
            String[] line = input.nextLine().split("\t");
            if (line.length == 2) { // line is formatted correctly
              game_list.add(new Game(line[0], line[1]));
            }
          }
          input.close();
        } catch (Exception e) {
          e.printStackTrace();
        }
      } else if (option == 2) {
        System.out.println("Enter the name of the game or '*' for all");
        String name = keyboard.nextLine();

        System.out.println("Enter the name of the console or '*' for all");
        String console = keyboard.nextLine();

        search_list = new LinkedList<Game>();

        // handle each combination of "*"
        if (name.equals("*") && console.equals("*")) {
          game_list.reset();
          Game game = game_list.getCurrent();
          while (game != null) {
            search_list.add(game);
            System.out.println(game);
            game = game_list.next();
          }
        } else if (name.equals("*")) {
          game_list.reset();
          Game game = game_list.getCurrent();
          while (game != null) {
            if (game.console.toLowerCase().contains(console.toLowerCase())) {
              search_list.add(game);
              System.out.println(game);
            }
            game = game_list.next();
          }
        } else if (console.equals("*")) {
          game_list.reset();
          Game game = game_list.getCurrent();
          while (game != null) {
            if (game.name.toLowerCase().contains(name.toLowerCase())) {
              search_list.add(game);
              System.out.println(game);
            }
            game = game_list.next();
          }
        } else {
          game_list.reset();
          Game game = game_list.getCurrent();
          while (game != null) {
            if (game.name.toLowerCase().contains(name.toLowerCase())
                && game.console.toLowerCase().contains(console.toLowerCase())) {
              search_list.add(game);
              System.out.println(game);
            }
            game = game_list.next();
          }
        }

      } else if (option == 3) {
        search_list.reset();
        Game game = search_list.getCurrent();
        while (game != null) {
          System.out.println(game);
          game = search_list.next();
        }

      } else if (option == 4) {
        try {
          System.out.println("Enter the file name");
          String uri = keyboard.nextLine();
          System.out.println("Would you like to append? True or false?");
          Boolean append = keyboard.nextBoolean();

          PrintWriter output = new PrintWriter(new FileOutputStream(new File(uri), append)); // open the file in append
                                                                                             // mode if requested

          search_list.reset();
          Game game = search_list.getCurrent();
          while (game != null) {
            output.println(game.toFileRow());
            game = search_list.next();
          }

          output.close();
        } catch (Exception e) {
          e.printStackTrace();
        }

      } else if (option == 0) {
        System.out.println("Goodbye!");
        break;
      } else {

      }
    }
    keyboard.close();
  }
}
