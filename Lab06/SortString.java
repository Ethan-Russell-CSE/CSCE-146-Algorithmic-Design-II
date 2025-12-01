/* 
 * Written By: Ethan Russell
 */

public class SortString implements Comparable<SortString> {
  int count;
  String string;

  public SortString(String string) {
    this.string = string;
    count = string.split("(?i)sort", -1).length - 1;
  }

  public String toString() {
    return string;
  }

  @Override
  public int compareTo(SortString other) {
    return count - other.count;
  }

}
