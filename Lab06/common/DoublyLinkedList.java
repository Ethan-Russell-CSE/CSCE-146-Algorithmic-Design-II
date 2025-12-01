/*
 * Written By: Ethan Russell
 */

public class DoublyLinkedList<T> {
  class Node {
    T data;
    Node next;
    Node previous;

    public Node(T data, Node next, Node previous) {
      this.data = data;
      this.next = next;
      this.previous = previous;
    }
  }

  Node first;
  Node last;
  Node current;
  // no need to store previous as in a singly linked list

  public DoublyLinkedList() {
    first = current = last = new Node(null, null, null);
  }

  public void gotoNext() {
    if (current != null) {
      current = current.next;
    }
  }

  public void gotoPrev() {
    if (current != null) {
      current = current.previous;
    }
  }

  public void reset() {
    current = first;
  }

  public void gotoEnd() {
    current = last;
  }

  public boolean hasMore() {
    return current != null;
  }

  public T getCurrent() {
    if (current == null) {
      return null;
    }
    return current.data;
  }

  public void setCurrent(T data) {
    if (current != null) {
      current.data = data;
    }
  }

  public void add(T data) {
    if (last == null) {
      return;
    }

    if (last.data == null) {
      last.data = data; // if if there is no data, add the data to the already exiting node
    } else {
      last.next = new Node(data, null, last);
      last = last.next;
    }
  }

  public void addAfterCurrent(T data) {
    if (current == null) {
      return;
    }
    Node newNode = new Node(data, current.next, current);
    if (current.next != null) {
      current.next.previous = newNode; // add the new node before the next node
    } else {
      last = newNode;
    }
    current.next = newNode;
  }

  public void remove(T data) {
    Node ac = current;
    current = this.first;
    while (current != null) {
      if (current.data.equals(data)) {
        removeCurrent();
      }
      current = current.next;
    }
    current = ac;
  }

  public void removeCurrent() {
    if (current.previous != null) {
      current.previous.next = current.next; // update previous to point to next
    } else {
      first = current.next;
    }

    if (current.next != null) {
      current.next.previous = current.previous; // update next to point to previous
    } else {
      last = current.previous;
    }
    current = current.next;
  }

  public void print() {
    Node current = first;
    while (current != null) {
      System.out.println(current.data);
      current = current.next;
    }
  }

  public boolean contains(T data) {
    Node current = first;
    while (current != null) {
      if (current.data.equals(data)) {
        return true;
      }
      current = current.next;
    }
    return false;
  }

}
