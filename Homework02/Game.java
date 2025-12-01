public class Game {
  public String name;
  public String console;

  public Game(String name, String console) {
    this.name = name;
    this.console = console;
  }

  public String toString() {
    return name + " " + console;
  }

  public String toFileRow() {
    return name + "\t" + console;
  }
}
