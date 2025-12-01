/* 
 * Written By: Ethan Russell
 */

public class OrderScheduler {
	MinHeap<Order> orders;
	Order currentOrder;
	int currentMinute;
	int totalOrders;
	int summedWaitingTimes;

	public OrderScheduler() {
		orders = new MinHeap<Order>();
	}

	public void addOrder(Order order) {
		if (currentOrder == null) {
			currentOrder = order;
		} else {
			orders.add(order);
		}
		totalOrders += 1;
	}

	public void advanceOneMinute() {
		currentMinute += 1;
		currentOrder.cookForOneMinute();
		if (currentOrder.isDone()) {
			int waitingTime = currentMinute - currentOrder.getArrivalTime();
			summedWaitingTimes += waitingTime;
			currentOrder = orders.remove();
		} else {
		}
	}

	public boolean isDone() {
		return currentOrder == null;
	}

	public Double getAverageWaitingTime() {
		return (double) summedWaitingTimes / totalOrders;
	}

	public Order getCurrentOrder() {
		return currentOrder;
	}
}
