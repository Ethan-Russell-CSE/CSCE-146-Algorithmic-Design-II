/*
 * Written By: Ethan Russell
 */

public class AdjMatrixGraph {
	double[][] adjMatrix;

	private static final int DEF_VERT_COUNT = 10;

	public AdjMatrixGraph() {
		adjMatrix = new double[DEF_VERT_COUNT][DEF_VERT_COUNT];
	}

	public AdjMatrixGraph(int verts) {
		adjMatrix = new double[verts][verts];
	}

	public void addEdge(int from, int to, double weight) {
		if (from < adjMatrix.length && to < adjMatrix.length) { // square, so both dimensions are the same
			adjMatrix[from][to] = weight;
		}
	}

	public void printAdjMatrix() {
		for (double[] line : adjMatrix) {
			for (double value : line) {
				System.out.print(value + " ");
			}
			System.out.println();
		}
	}

	public void printDFS() {
		printDFSFrom(0);
	}

	public void printDFSFrom(int node) {
		System.out.println(node);
		boolean[] checked = new boolean[adjMatrix.length];
		checked[node] = true;
		printDFSFrom(node, checked);
	}

	private boolean[] printDFSFrom(int node, boolean[] checked) {
		for (int i = 0; i < adjMatrix.length; i++) {
			if (adjMatrix[node][i] > 0) { // ensure edge exists
				if (checked[i]) {
					return checked;
				}
				System.out.println(i);
				checked[i] = true;
				checked = printDFSFrom(i, checked);
			}
		}
		return checked;
	}

	public void printBFS() {
		printBFSFrom(0);
	}

	public void printBFSFrom(int node) {
		System.out.println(node);

		boolean[] checked = new boolean[adjMatrix.length];
		checked[node] = true;
		printBFSFrom(node, checked);
	}

	private void printBFSFrom(int node, boolean[] checked) {
		boolean[] todo = new boolean[adjMatrix.length]; // track which nodes must be checked on the next iteration
		todo[node] = true;
		boolean done = false;
		while (!done) { // continue until todo is empty
			done = true;
			boolean[] nextTodo = new boolean[adjMatrix.length];
			for (node = 0; node < todo.length; node++) {
				if (!todo[node]) {
					continue;
				}
				for (int i = 0; i < adjMatrix.length; i++) {
					if (!checked[i] && adjMatrix[node][i] > 0) {
						System.out.println(i);
						checked[i] = true;
						nextTodo[i] = true;
						done = false; // not done when there are still nodes to explore
					}
				}
			}
			todo = nextTodo;
		}
	}
}
