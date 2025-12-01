/*
 * Written By: Ethan Russell
 */

public class ProcessScheduler {
  LLQueue<Process> processes;
  Process currentProcess;

  public ProcessScheduler() {
    processes = new LLQueue<>();
    currentProcess = null;
  }

  public Process getCurrentProcess() {
    return currentProcess;
  }

  public void addProcess(Process process) {
    if (currentProcess == null) { // if nothing is running, skip the queue
      currentProcess = process;
    } else {
      processes.enqueue(process);
    }
  }

  public void runNextProcess() {
    currentProcess = processes.dequeue();
  }

  public void cancelCurrentProcess() {
    currentProcess = processes.dequeue();
  }

  public void printProcessQueue() {
    processes.print();
  }
}
