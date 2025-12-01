/*
 * Written By: Ethan Russell
 */

import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    LinkedList<Task>[] organizedTasks = (LinkedList<Task>[]) new LinkedList[Task.MAX_PRIORITY + 1];

    for (int i = 0; i < organizedTasks.length; i++) {
      organizedTasks[i] = new LinkedList<Task>();
    }

    System.out.println("Welcome to the Task Organizer!");

    Scanner keyboard = new Scanner(System.in);

    while (true) {
      System.out.println();
      System.out.println("Enter 1. To Add a Task");
      System.out.println("Enter 2. To Remove a Task");
      System.out.println("Enter 3. To Print Tasks To Console");
      System.out.println("Enter 4. To Read from a Task File");
      System.out.println("Enter 5. To Write to a Task File");
      System.out.println("Enter 9. To Quit");

      int input;

      while (true) {
        try {
          input = keyboard.nextInt();
          break;
        } catch (Exception e) {
          System.out.println("please input a number");
          keyboard.nextLine();
        }
      }
      keyboard.nextLine(); // consume unused \n

      if (input == 9) {
        break;
      } else if (input == 1) {
        System.out.println("Enter the task's priority");
        int priority = keyboard.nextInt();
        keyboard.nextLine();

        System.out.println("Enter the task's action");
        String action = keyboard.nextLine();
        if (priority >= 0 && priority <= Task.MAX_PRIORITY) { // ensure given priority is valid
          addTask(organizedTasks[priority], new Task(priority, action));
        }
      } else if (input == 2) {
        System.out.println("Enter the task's priority");
        int priority = keyboard.nextInt();
        keyboard.nextLine();

        System.out.println("Enter the task's action");
        String action = keyboard.nextLine();
        if (priority >= 0 && priority <= Task.MAX_PRIORITY) {
          organizedTasks[priority].removeItem(new Task(priority, action));
        }
      } else if (input == 3) {
        for (LinkedList<Task> taskList : organizedTasks) {
          taskList.print();
        }
      } else if (input == 4) {
        System.out.println("Enter the file name");
        String fileName = keyboard.nextLine();

        Scanner FileScanner = null;

        try {
          FileScanner = new Scanner(new File(fileName));
        } catch (Exception e) {
          e.printStackTrace();
          continue; // FileScanner must be non-null
        }

        while (FileScanner.hasNextLine()) {
          String[] line = FileScanner.nextLine().split("\t");
          if (line.length == 2) {
            try {
              int priority = Integer.parseInt(line[0]);
              String action = line[1];
              if (priority >= 0 && priority <= Task.MAX_PRIORITY) {
                addTask(organizedTasks[priority], new Task(priority, action));
              }
            } catch (Exception e) {
            }
          }
        }

        FileScanner.close();
      } else if (input == 5) {
        System.out.println("Enter the file name");
        String fileName = keyboard.nextLine();

        PrintWriter fileWriter = null;

        try {
          fileWriter = new PrintWriter(new File(fileName));
        } catch (Exception e) {
          fileWriter.println();
          e.printStackTrace();
          continue; // FileScanner must be non-null
        }

        for (LinkedList<Task> taskList : organizedTasks) {
          taskList.reset();
          Task task = taskList.GetCurrent();
          while (task != null) {
            fileWriter.println(task.toTDV());
            task = taskList.next();
          }
        }

        fileWriter.close();
      }
    }

    System.out.println("Goodbye!");
  }

  static void addTask(LinkedList<Task> taskList, Task task) {
    if (!taskList.contains(task)) {
      taskList.add(task);
    } else {
      System.out.println("Task already exists"); // inform user of duplicate
    }
  }
}
