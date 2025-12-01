/*
 * Written By: Ethan Russell
 */

import java.io.File;
import java.util.Scanner;

public class Board {
	enum Cell { // cells may be either be empty or contain an obsticale
		EMPTY,
		OBSTICALE;
	};

	Cell[][] board;
	int width, height;
	int robotX, robotY;

	public Board(String fileName, int width, int height) throws Exception {
		Scanner input = new Scanner(new File(fileName));
		board = new Cell[width][height];
		int y = 0;
		while (input.hasNextLine()) {
			String line = input.nextLine();
			for (int x = 0; x < line.length(); x++) { // convert every character to a usable form
				char c = line.charAt(x);
				if (c == '_') {
					board[x][y] = Cell.EMPTY;
				} else if (c == 'X') {
					board[x][y] = Cell.OBSTICALE;
				}
			}
			y++;
		}

		input.close();
		this.width = width;
		this.height = height;
	}

	public boolean moveRobot(Command command) {
		int newRobotX = robotX;
		int newRobotY = robotY;
		switch (command) { // update the robot's position as appropriate given by the command
			case MOVE_UP:
				newRobotY--;
				break;
			case MOVE_DOWN:
				newRobotY++;
				break;
			case MOVE_LEFT:
				newRobotX--;
				break;
			case MOVE_RIGHT:
				newRobotX++;
				break;
		}
		if (newRobotY < height && newRobotX < width && newRobotY >= 0 && newRobotX >= 0
				&& board[newRobotX][newRobotY] != Cell.OBSTICALE) { // check if the robot is within the valid spaces
			robotY = newRobotY;
			robotX = newRobotX;
			return true;
		}
		return false;
	}

	public String toString() {
		String output = "";
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				if (x == robotX && y == robotY) {
					output += "O";
				} else if (board[x][y] == Cell.EMPTY) {
					output += "_";
				} else if (board[x][y] == Cell.OBSTICALE) {
					output += "X";
				}
			}
			output += "\n";
		}
		return output;
	}
}
