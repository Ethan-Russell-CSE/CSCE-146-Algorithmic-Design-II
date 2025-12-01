/*
 * Written By: Ethan Russell
 */

import java.io.File;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		System.out.println("Welcome to the sheep scheduler!");
		Scanner keyboard = new Scanner(System.in);
		while (true) {
			Scanner input = null;
			while (input == null) {
				try {
					System.out.println("Please enter the sheepfile filename.");
					String filename = keyboard.nextLine();
					input = new Scanner(new File(filename));
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			// sort the sheep from the sheep file by their arrival time
			MinHeap<Sheep> arrivingSheep = new MinHeap<Sheep>(128, Comparator.comparing(Sheep::getArrivalTime));

			while (input.hasNextLine()) {
				String[] line = input.nextLine().split("\t");
				if (line.length != 3) {
					continue;
				}
				Sheep sheep = new Sheep(line[0], Integer.parseInt(line[2]), Integer.parseInt(line[1]));

				arrivingSheep.add(sheep);
			}

			MinHeap<Sheep> sheepHeap = new MinHeap<Sheep>(128);
			Sheep[] finalSheep = new Sheep[128];

			int time = 0;
			int shearTime = 0;
			int scheduledSheep = 0;

			while (!arrivingSheep.isEmpty() || !sheepHeap.isEmpty()) {
				// System.out.println("TIME: " + time);
				while (arrivingSheep.peek() != null && arrivingSheep.peek().getArrivalTime() <= time) {
					// System.out.println("SHEEP ARIVED: " + arrivingSheep.peek());
					sheepHeap.add(arrivingSheep.remove());
				}
				if (shearTime <= 0) {
					// System.out.println("SHEEP SCHEDULED FOR SHEARING: " + sheepHeap.peek());
					shearTime = sheepHeap.peek().getShearingTime();
					finalSheep[scheduledSheep] = sheepHeap.remove();
					scheduledSheep += 1;
				}

				time++;
				shearTime--;
				// System.out.println();
			}
			for (Sheep sheep : finalSheep) {
				if (sheep == null) {
					break;
				}
				System.out.println(sheep);
			}

			input.close();

			System.out.println();
			System.out.println("would you like to schedule sheep again?");
			if (!keyboard.nextLine().equalsIgnoreCase("yes")) {
				System.out.println("Goodbye!");
				break;
			}
			System.out.println();
		}
	}
}
