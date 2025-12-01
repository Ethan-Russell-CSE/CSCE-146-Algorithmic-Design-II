/* 
 * Written By: Ethan Russell
 */

public class LinkedList<T> {
  private class Node {
    T data;
    Node next;

    public Node(T value) {
      this.data = value;
    }

    public Node(T value, Node next) {
      this.data = value;
      this.next = next;
    }
  }

  Node head;
  Node previous;
  Node current;

  public void add(T item) {
    if (head == null && current == null) {
      head = current = new Node(item, null);
      return;
    } else if (head != null && current == null) {
      current = head;
    }
    while (current.next != null) {
      current = current.next;
    }

    if (current == head && current.data == null) {
      current.data = item;
    } else {
      Node newNode = new Node(item, null);
      current.next = newNode;
    }
  }

  public void reset() {
    current = head;
  }

  public void removeItem(T data) {
    Node temp = current;
    current = head;
    while (current != null) {
      if (current.data.equals(data)) {
        remove();
        break;
      }
      current = current.next;
    }
    current = temp;
  }

  public T remove() {
    T value = null;

    if (previous != null) {
      previous.next = current.next;
    } else if (current == head) {
      head = head.next;
    }
    value = current.data;
    current = current.next;
    return value;
  }

  public T next() {
    if (current != null) {

      previous = current;
      current = current.next;
      if (current != null) {
        return current.data;
      }
    }
    return null;
  }

  public T getItem(int index) {
    Node current = head;
    while (index > 0) {
      current = current.next;
      index--;
    }
    return current.data;
  }

  public T GetCurrent() {
    if (current != null) {
      return current.data;
    }
    return null;
  }

  public boolean contains(T data) {
    Node temp = head;
    while (temp != null) {
      if (temp.data.equals(data)) {
        return true;
      }
      temp = temp.next;
    }
    return false;
  }

  public void print() {
    Node temp = head;
    while (temp != null) {
      System.out.println(temp.data);
      temp = temp.next;
    }

  }
}
