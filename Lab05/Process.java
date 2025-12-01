/*
 * Written By: Ethan Russell
 */

public class Process {
  String name;
  double completionTime;

  public Process() {
    name = "none";
    completionTime = 0.0d;
  }

  public Process(String name, double completionTime) {
    // ensure valid values
    if (name == null) {
      name = "none";
    }
    if (completionTime < 0.0d) {
      completionTime = 0.0d;
    }

    this.name = name;
    this.completionTime = completionTime;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    if (name == null) {
      name = "none";
    }
    this.name = name;
  }

  public double getCompletionTime() {
    return completionTime;
  }

  public void setCompletionTime(double completionTime) {
    if (completionTime < 0.0d) {
      completionTime = 0.0d;
    }

    this.completionTime = completionTime;
  }

  public String toString() {
    return "Process Name: " + name + " Completion Time: " + completionTime;
  }
}
