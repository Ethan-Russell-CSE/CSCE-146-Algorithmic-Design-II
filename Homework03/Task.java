public class Task {
  public static final int MAX_PRIORITY = 4;

  int priority;
  String action;

  public Task() {
    priority = 4;
    action = "none";
  }

  public Task(int priority, String action) {
    // correctly bound priority
    if (priority > MAX_PRIORITY) {
      this.priority = MAX_PRIORITY;
    } else if (priority < 0) {
      this.priority = 0;
    } else {
      this.priority = priority;
    }

    if (action == null) {
      this.action = "none";
    } else {
      this.action = action;
    }
  }

  public String toString() {
    return "[Task] Priority: " + priority + " Task: " + action;
  }

  public String toTDV() {
    return priority + "\t" + action;
  }

  public boolean equals(Task other) {
    return this.priority == other.priority && this.action.equals(other.action);
  }

  public boolean equals(Object other) {
    if (other instanceof Task) {
      return this.equals((Task) other);
    }
    return false;
  }
}
