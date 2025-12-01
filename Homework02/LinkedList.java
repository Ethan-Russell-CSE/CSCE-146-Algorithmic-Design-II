/* 
 * Written By: Ethan Russell
 */

public class LinkedList<T> {
  private class Node {
    T value;
    Node next;

    public Node(T value) {
      this.value = value;
    }

    public Node(T value, Node next) {
      this.value = value;
      this.next = next;
    }
  }

  Node head;
  Node previous;
  Node current;
  int size;

  public void add(T item) {
    if (current != null) {
      Node node = new Node(item, current.next);
      current.next = node;
      previous = current;
      current = node;
    } else {
      Node node = new Node(item, null);
      head = current = node;
    }
    size += 1;
  }

  public T getCurrent() {
    if (current != null) {
      return current.value;
    } else
      return null;
  }

  public T remove() {
    T value = null;
    if (previous != null) {
      previous.next = current.next;
      value = current.value;
      current = current.next;
    } else if (current == head) {
      head.next = current.next;
      value = current.value;
      current = current.next;
    }
    size -= 1;
    return value;
  }

  public T next() {
    previous = current;
    current = current.next;
    if (current != null) {

      return current.value;
    }
    return null;
  }

  public void reset() {
    previous = current = head;
  }

  public T get_item(int index) {
    Node current = head;
    while (index > 0) {
      current = current.next;
      index--;
    }
    return current.value;
  }

  public int getSize() {
    return size;
  }
}
