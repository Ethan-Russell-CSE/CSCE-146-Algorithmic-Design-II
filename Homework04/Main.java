/* 
 * Written By: Ethan Russell
 */

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		System.out.println("Welcome to the Robot Simulator");
		Scanner keyboard = new Scanner(System.in);

		while (true) {
			try {
				System.out.println("Enter file for the Board");
				String filename = keyboard.nextLine();
				Board board = new Board(filename, 10, 10);

				System.out.println("Enter file for the Robot Commands");
				filename = keyboard.nextLine();
				Commands commands = new Commands(filename, 25);

				System.out.println(board);
				System.out.println("Simulation begin");

				int commandNumber = 0;

				while (commands.hasNext()) {
					Command command = commands.next();
					System.out.println("Command " + commandNumber);
					if (!board.moveRobot(command)) { // end if the robot crashes
						System.out.println("CRASH!");
						break;
					}
					commandNumber++;
					System.out.println(board);
				}
				System.out.println("Simulation end");
				System.out.println("Quit? Enter \"true\" to quit or hit enter to run another simulation");

				if (keyboard.nextLine().equalsIgnoreCase("true")) {
					break;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		keyboard.close();
	}
}
