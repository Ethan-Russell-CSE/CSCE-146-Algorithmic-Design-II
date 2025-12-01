/*
 * Written By: Ethan Russell
 */

public class GroceryList {
  class ListNode {
    GroceryItem data;
    ListNode link;

    public ListNode() {
      data = null;
      link = null;
    }

    public ListNode(GroceryItem data, ListNode link) {
      this.data = data;
      this.link = link;
    }
  }

  ListNode head;
  ListNode current;
  ListNode previous;

  public GroceryList() {
    head = current = previous = new ListNode();
  }

  public void gotoNext() {
    if (current != null) {
      previous = current;
      current = current.link;
    }
  }

  public GroceryItem getCurrent() {
    if (current == null) {
      return null;
    }
    return current.data;
  }

  public void setCurrent(GroceryItem data) {
    if (data == null || current == null) {
      return;
    }
    current.data = data;
  }

  public void addItem(GroceryItem data) {
    // set value of current if it is null
    if (head.data == null) {
      head.data = data;
      return;
    }
    if (data == null) {
      return;
    }
    ListNode current = head;
    while (current.link != null) {
      current = current.link;
    }
    current.link = new ListNode(data, null); // new item has not link
  }

  public void addItemAfterCurrent(GroceryItem data) {
    if (current == null || data == null) { // do not add null items
      return;
    }
    if (current.data == null) {
      current.data = data;
      return;
    }
    ListNode next = new ListNode(data, current.link);
    current.link = next;
  }

  public void removeCurrent() {
    if (current == null) {
      return;
    }
    if (head == current) {
      head = current = current.link;
      previous = null; // there is no element before the first
    } else {
      previous.link = current.link;
      current = current.link;
    }
  }

  public void showList() {
    ListNode current = head;
    while (current != null) {
      System.out.println(current.data);
      current = current.link;
    }
  }

  public boolean contains(GroceryItem data) {
    ListNode current = head;
    while (current != null && current.data != null) {
      if (current.data.equals(data)) {
        return true;
      }
      current = current.link;
    }
    return false;
  }

  public double totalCost() {
    double total = 0.0d;
    ListNode current = head;
    while (current != null) { // check null before value
      total += current.data.value;
      current = current.link;
    }
    return total;
  }
}
