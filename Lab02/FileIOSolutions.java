/*
 * Written By: Ethan Russell
 */

import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;
import java.lang.Math;

public class FileIOSolutions {
  public static void pastTense(String input_file_name, String output_file_name) {
    try {
      Scanner input = new Scanner(new File(input_file_name)); // read the input file
      PrintWriter output = new PrintWriter(new File(output_file_name)); // create the writer for the output file
      while (input.hasNext()) {

        String word = input.next();
        if (word.toLowerCase().equals("is")) { // detect "is"
          output.println("was");
          System.out.println("was");
        } else {
          output.println(word);
          System.out.println(word);
        }
      }
      input.close();
      output.close();
    } catch (Exception e) {
      e.printStackTrace(); // correctly handle errors
    }
  }

  public static double totalTubeVolume(String tube_file_name) {
    double total = 0.0d;
    try {
      Scanner input = new Scanner(new File(tube_file_name));
      while (input.hasNextLine()) {
        String[] line = input.nextLine().split("\t");
        if (line.length == 3) { // ensure correct number of columns in line
          double radius = Double.parseDouble(line[1]);
          double height = Double.parseDouble(line[2]);
          total += Math.PI * Math.pow(radius, 2) * height;
        }
      }
      input.close();
    } catch (Exception e) {
      e.printStackTrace();
    }
    return total;
  }
}
