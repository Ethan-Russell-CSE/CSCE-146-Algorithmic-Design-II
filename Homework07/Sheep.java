/*
 * Written By: Ethan Russell
 */

public class Sheep implements Comparable<Sheep> {
	String name;
	int arrivalTime;

	public int getArrivalTime() {
		return arrivalTime;
	}

	int shearingTime;

	public int getShearingTime() {
		return shearingTime;
	}

	public Sheep() {
		name = "none";
		arrivalTime = 0;
		shearingTime = 1;
	}

	public Sheep(String name, int arrivalTime, int shearingTime) {
		if (name == null) {
			name = "none";
		}
		if (arrivalTime < 0) {
			arrivalTime = 0;
		}
		if (shearingTime < 0) {
			shearingTime = 1;
		}

		this.name = name;
		this.arrivalTime = arrivalTime;
		this.shearingTime = shearingTime;
	}

	@Override
	public int compareTo(Sheep other) {
		if (other.shearingTime > shearingTime) {
			return -1;
		} else if (other.shearingTime < shearingTime) {
			return 1;
		}

		return name.compareTo(other.name);
	}

	public String toString() {
		return "Name: " + name + ", Shear Time: " + shearingTime + ", Arrival Time: " + arrivalTime;
	}
}
