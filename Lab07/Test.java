/*
 * Written By: Ethan Russell
 */

public class Test {
  public static void main(String[] args) {
    LinkedBST<Integer> bst = new LinkedBST<Integer>();

    bst.printInOrder();
    bst.add(1);
    bst.add(1);
    bst.add(2);
    bst.add(4);
    bst.add(10);
    bst.add(8);
    bst.add(5);

    System.out.println(bst.search(3));
    System.out.println(bst.search(4));
    bst.printInOrder();

    System.out.println();

    bst.remove(7);
    bst.remove(1);
    bst.remove(2);

    bst.printInOrder();

    System.out.println();

    bst.remove(8);

    System.out.println(bst.search(2));
    bst.printInOrder();
  }
}
