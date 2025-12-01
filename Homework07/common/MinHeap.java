/*
 * Written By: Ethan Russell
 */

import java.util.Comparator;

public class MinHeap<T extends Comparable<T>> {
	static final int DEFAULT_CAPACITY = 10;
	T[] items;
	int size;
	private final Comparator<T> comparator;

	public MinHeap() {
		comparator = Comparator.naturalOrder();
		items = (T[]) (new Comparable[DEFAULT_CAPACITY]);
		size = 0;
	}

	public MinHeap(int capacity) {
		comparator = Comparator.naturalOrder();
		items = (T[]) (new Comparable[capacity]);
		size = 0;
	}

	public MinHeap(int capacity, Comparator<T> comparator) {
		if (comparator == null) {
			comparator = Comparator.naturalOrder();
		}
		this.comparator = comparator;
		items = (T[]) (new Comparable[capacity]);
		size = 0;
	}

	public void add(T data) {
		if (size >= items.length) {
			return;
		}
		items[size] = data;
		size++;
		bubbleUp(); // ensure the heap property is maintained
	}

	public T remove() {
		if (size == 0) {
			return null;
		}
		T temp = items[0];
		items[0] = items[size - 1];
		items[size - 1] = null;
		size--;
		bubbleDown(); // ensure the heap property is maintained

		return temp;
	}

	private void bubbleUp() {
		for (int i = size - 1; i > 0; i = parent(i)) { // travel up the tree throguh the nodes' parents
			if (comparator.compare(items[i], items[parent(i)]) < 0) {
				swap(i, parent(i));
			}
		}
	}

	private void bubbleDown() {
		int i = 0;
		while (i < size) {
			int child = leftChild(i);
			if (child + 1 < size && comparator.compare(items[child], items[child + 1]) > 0) { // determine greatest child
				child = child + 1;
			}

			if (child < size && comparator.compare(items[i], items[child]) > 0) {
				swap(i, child);
				i = child;
			} else {
				return;
			}
		}
	}

	private static int parent(int i) {
		return (i - 1) / 2;
	}

	private static int leftChild(int i) {
		return (i * 2) + 1;
	}

	private void swap(int a, int b) {
		T temp = items[a];
		items[a] = items[b];
		items[b] = temp;
	}

	public boolean isEmpty() {
		return items[0] == null;
	}

	public T peek() {
		return items[0];
	}
}
