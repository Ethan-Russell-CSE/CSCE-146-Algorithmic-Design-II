/*
 * Written By: Ethan Russell
 */

public class Order implements Comparable<Order> {
	String customer;
	String foodOrder;
	int cookingTime;
	int arrivalTime;
	int cookingTimeLeft;

	public Order() {
		customer = "none";
		foodOrder = "none";
		cookingTime = 1;
		arrivalTime = 0;
		cookingTimeLeft = cookingTime;
	}

	public Order(String customer, String foodOrder, int cookingTime, int arrivalTime) {
		// ensure proper defaults
		if (customer == null) {
			customer = "none";
		}
		if (foodOrder == null) {
			foodOrder = "none";
		}
		if (cookingTime < 0) {
			cookingTime = 1;
		}
		if (arrivalTime < 0) {
			arrivalTime = 0;
		}
		this.customer = customer;
		this.foodOrder = foodOrder;
		this.cookingTime = cookingTime;
		this.arrivalTime = arrivalTime;
		this.cookingTimeLeft = cookingTime;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		if (customer == null) {
			customer = "none";
		}
		this.customer = customer;
	}

	public String getFoodOrder() {
		return foodOrder;
	}

	public void setFoodOrder(String foodOrder) {
		if (foodOrder == null) {
			customer = "none";
		}
		this.foodOrder = foodOrder;
	}

	public int getCookingTime() {
		return cookingTime;
	}

	public void setCookingTime(int cookingTime) {
		if (cookingTime < 0) {
			cookingTime = 1;
		}
		this.cookingTime = cookingTime;
	}

	public int getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(int arrivalTime) {
		if (arrivalTime < 0) {
			arrivalTime = 0;
		}
		this.arrivalTime = arrivalTime;
	}

	public int getCookingTimeLeft() {
		return cookingTimeLeft;
	}

	public void setCookingTimeLeft(int cookingTimeLeft) {
		if (cookingTimeLeft < 0) {
			cookingTimeLeft = 0;
		}
		this.cookingTimeLeft = cookingTimeLeft;
	}

	@Override
	public String toString() {
		return "Customer: " + customer + ", Order: " + foodOrder + ", Cooking Time Left: " + cookingTimeLeft;
	}

	@Override
	public int compareTo(Order other) {
		return this.cookingTime - other.cookingTime;
	}

	public boolean isDone() {
		return cookingTimeLeft == 0;
	}

	public void cookForOneMinute() {
		setCookingTimeLeft(cookingTimeLeft - 1);
	}
}
