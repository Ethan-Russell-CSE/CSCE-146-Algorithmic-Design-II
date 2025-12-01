/*
 * Written By: Ethan Russell;
 */

public class Test {
	public static void main(String[] args) {
		MinHeap<Integer> h = new MinHeap<Integer>();

		h.add(5);
		h.add(9);
		h.add(5);
		h.add(3);
		h.add(5);
		h.add(18);
		h.add(18);
		h.add(18);
		h.add(18);
		h.add(18);
		h.add(18);
		h.add(18);
		h.add(18);
		h.add(18);
		h.add(18);

		Integer item = h.remove();
		while (item != null) {
			System.out.println(item);
			item = h.remove();
		}
	}
}
