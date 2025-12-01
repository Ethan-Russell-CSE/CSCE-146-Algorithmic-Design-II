/* 
 * Written By: Ethan Russell
 */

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
}
