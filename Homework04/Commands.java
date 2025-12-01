/* 
 * Written By: Ethan Russell
 */

import java.io.File;
import java.util.Scanner;

public class Commands {
  Queue<Command> commands;

  public Commands(String filename, int length) throws Exception {
    Scanner input = new Scanner(new File(filename));
    commands = new Queue<Command>(length);
    while (input.hasNextLine()) {
      String line = input.nextLine();

      if (line.equals("Move Up")) {
        commands.enqueue(Command.MOVE_UP);
      } else if (line.equals("Move Down")) {
        commands.enqueue(Command.MOVE_DOWN);
      } else if (line.equals("Move Left")) {
        commands.enqueue(Command.MOVE_LEFT);
      } else if (line.equals("Move Right")) {
        commands.enqueue(Command.MOVE_RIGHT);
      }
    }
    input.close();
  }

  public boolean hasNext() {
    return commands.peek() != null;
  }

  public Command next() {
    return commands.dequeue();
  }

}
