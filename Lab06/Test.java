/*
 * Written By: Ethan Russell
 */

public class Test {
  public static void main(String[] args) {
    LinkedList<Integer> list = new LinkedList<Integer>();

    for (int i = 0; i < 50; i++) {
      // list.add(5 - i);
      // list.add(i);
      list.add((int) (Math.random() * 100));
    }

    LinkedList.sort(list);

    System.out.println("after sorting:");
    list.print();

  }
}
