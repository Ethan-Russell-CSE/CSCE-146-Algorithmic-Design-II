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

  private Node getTail() {
    Node current = head;
    while (current.next != null) {
      current = current.next;
    }
    return current;
  }

  public static <U extends Comparable<U>> void sort(LinkedList<U> list) {
    LinkedList<U>.Node head = list.head;
    LinkedList<U>.Node tail = list.getTail();

    list.head = sort(head, tail);
  }

  public static <U extends Comparable<U>> LinkedList<U>.Node sort(LinkedList<U>.Node head, LinkedList<U>.Node tail) { // head
                                                                                                                      // and
                                                                                                                      // tail
                                                                                                                      // of
                                                                                                                      // the
                                                                                                                      // sub-list
    LinkedList<U>.Node taemp = head;
    while (taemp != null) {
      taemp = taemp.next;
    }
    if (head == tail) { // partition contains only a single item
      return head;
    }
    if (head.next == null) {
    }
    if (head.data.compareTo(head.next.data) > 0) {
      LinkedList<U>.Node temp = head.next;
      head.next = head.next.next;
      temp.next = head;
      head = temp;
    }
    if (head == tail) {
      return head;
    }
    LinkedList<U>.Node beforePivot = head;
    LinkedList<U>.Node beforeCursor = head;

    while (beforeCursor.next != tail.next) {
      if (beforeCursor.next.data.compareTo(
          beforePivot.next.data) < 0) {

        LinkedList<U>.Node cursor = beforeCursor.next;
        if (beforePivot == tail) {
          break;
        }

        beforeCursor.next = cursor.next;
        cursor.next = beforePivot.next;
        beforePivot.next = cursor;
        beforePivot = cursor;
        if (beforePivot == tail) {
          break;
        }
      } else {
        beforeCursor = beforeCursor.next; // do not move the cursor if the item is removed
                                          // (will skip next the item after a swap otherwise)
      }
    }

    head = sort(head, beforePivot);
    tail = head;
    while (tail.next != null) {
      tail = tail.next;
    }
    beforePivot.next = sort(beforePivot.next, tail);
    return head;
  }
}
