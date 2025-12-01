/* 
 * Written By: Ethan Russell
 */

import java.util.function.Consumer;

public class LinkedBST<T extends Comparable<T>> {
  class Node {
    T data;
    Node left;
    Node right;

    public Node(T data) {
      this.data = data;
      this.left = this.right = null;
    }
  }

  Node root;

  public LinkedBST() {
    this.root = null;
  }

  public void add(T data) {
    root = add(root, data);
  }

  private Node add(Node node, T data) {
    if (node == null) {
      return new Node(data);
    }

    int comparison = data.compareTo(node.data);
    if (comparison > 0) {
      node.right = add(node.right, data);
    } else if (comparison < 0) {
      node.left = add(node.left, data);
    }
    return node;
  }

  public boolean search(T data) {
    return search(root, data);
  }

  private boolean search(Node node, T data) {
    if (node == null) {
      return false;
    }

    int comparison = data.compareTo(node.data);
    if (comparison > 0) {
      return search(node.right, data);
    } else if (comparison < 0) {
      return search(node.left, data);
    }
    return true;
  }

  public void remove(T data) {
    root = remove(root, data);
  }

  private Node remove(Node node, T data) {
    if (node == null) {
      return null;
    }

    int comparison = data.compareTo(node.data);
    if (comparison > 0) {
      node.right = remove(node.right, data);
      return node;
    } else if (comparison < 0) {
      node.left = remove(node.left, data);
      return node;
    } else {
      if (node.left == null && node.right == null) {
        return null;
      } else if (node.left == null) {
        return node.right;
      } else if (node.right == null) {
        return node.left;
      } else { // both children exist
        Node temp = node.right;
        while (temp.left != null) {
          temp = temp.left;
        }
        temp.left = node.left;
        return node.right;
      }
    }
  }

  public void postOrder(Consumer<T> func) {
    postOrder(root, func);
  }

  private void postOrder(Node node, Consumer<T> func) {
    if (node == null) {
      return;
    }

    postOrder(node.left, func);
    postOrder(node.right, func);
    func.accept(node.data);
  }

  public void inOrder(Consumer<T> func) {
    inOrder(root, func);
  }

  private void inOrder(Node node, Consumer<T> func) {
    if (node == null) {
      return;
    }

    inOrder(node.left, func);
    func.accept(node.data);
    inOrder(node.right, func);
  }

  public void preOrder(Consumer<T> func) {
    preOrder(root, func);
  }

  private void preOrder(Node node, Consumer<T> func) {
    if (node == null) {
      return;
    }

    func.accept(node.data);
    preOrder(node.left, func);
    preOrder(node.right, func);
  }

  public void printPostOrder() {
    printPostOrder(root);
  }

  private void printPostOrder(Node node) {
    if (node == null) {
      return;
    }

    printPostOrder(node.left);
    printPostOrder(node.right);
    System.out.println(node.data);
  }

  public void printPreOrder() {
    printPreOrder(root);
  }

  private void printPreOrder(Node node) {
    if (node == null) {
      return;
    }

    System.out.println(node.data);
    printPreOrder(node.left);
    printPreOrder(node.right);
  }

  public void printInOrder() {
    printInOrder(root);
  }

  private void printInOrder(Node node) {
    if (node == null) {
      return;
    }

    printInOrder(node.left);
    System.out.println(node.data);
    printInOrder(node.right);
  }

  public T max() {
    Node temp = root;
    if (temp == null) {
      return null;
    }
    while (temp.right != null) {
      temp = temp.right;
    }
    return temp.data;
  }

  public T min() {
    Node temp = root;
    if (temp == null) {
      return null;
    }
    while (temp.left != null) {
      temp = temp.left;
    }
    return temp.data;
  }

  public void removeGreater(T data) {
    root = removeGreater(root, data);
  }

  private Node removeGreater(Node node, T data) {
    if (node == null) {
      return null;
    }

    int comparison = data.compareTo(node.data);
    if (comparison > 0) {
      node.right = null;
      // return removeGreater(node.right, data);
    } else if (comparison < 0) {
      node.left = removeGreater(node.left, data);
    } else {
      return null;
    }
    return node;
  }

  public void removeLesser(T data) {
    root = removeLesser(root, data);
  }

  private Node removeLesser(Node node, T data) {
    if (node == null) {
      return null;
    }

    int comparison = data.compareTo(node.data);
    if (comparison > 0) {
      node.right = removeLesser(node.right, data);
    } else if (comparison < 0) {
      node.left = null;
      // return removeLesser(node.left, data);
    } else {
      return null;
    }
    return node;
  }
}
