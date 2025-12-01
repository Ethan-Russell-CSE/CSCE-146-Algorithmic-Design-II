public class Main {
	public static void main(String[] args) {
		LinkedBST tree = new LinkedBST<>();
		tree.add(37);
		tree.add(25);
		tree.add(71);
		tree.add(4);
		tree.add(27);
		tree.add(60);
		tree.add(53);
		tree.add(19);
		tree.add(1);

		tree.remove(37);
		tree.remove(25);

		tree.add(28);
		tree.add(99);

		System.out.println("pre order:");
		tree.printPreOrder();

		System.out.println("\nin order:");
		tree.printInOrder();

		System.out.println("\npost order:");
		tree.printPostOrder();
	}
}
