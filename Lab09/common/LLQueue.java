/*
 * Written By: Ethan Russell
 */

public class LLQueue<T> implements QueueI<T> {
  class Node {
    T data;
    Node link;

    public Node(T data, Node link) {
      this.data = data;
      this.link = link;
    }
  }

  Node head;
  Node tail;

  @Override
  public void enqueue(T data) {
    if (head == tail && tail == null) { // queue is empty
      head = tail = new Node(data, null);
    } else {
      tail.link = new Node(data, null);
      tail = tail.link;
    }
  }

  @Override
  public T dequeue() {
    if (head == null) { // queue is empty
      return null;
    }
    T data = head.data;
    head = head.link;

    return data;
  }

  @Override
  public T peek() {
    return head.data; // read without altering state
  }

  @Override
  public void print() {
    Node node = head;
    while (node != null) {
      System.out.println(node.data);
      node = node.link;
    }
  }

}
