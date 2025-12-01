/*
 * Written By: Ethan Russell
 */

public class Queue<T> implements QueueI<T> {
  T[] data;
  int head, tail;

  @SuppressWarnings("unchecked")
  public Queue(int size) {
    data = (T[]) new Object[size];
    head = tail = 0;
  }

  @Override
  public void enqueue(T item) {
    if (head == (tail + 1) % data.length) {
      return;
    }
    data[tail] = item;
    tail = (tail + 1) % data.length;
  }

  @Override
  public T dequeue() {
    if (head == tail) {
      return null;
    }
    T item = data[head];
    head = (head + 1) % data.length;
    return item;
  }

  @Override
  public T peek() {
    if (head != tail) {
      return data[head];
    }
    return null;
  }

  @Override
  public void print() {
    int count = (tail - head + data.length) % data.length;
    for (int i = 0; i < count; i++) {
      int index = (head + i) % data.length;
      System.out.println(data[index]);
    }
  }
}
