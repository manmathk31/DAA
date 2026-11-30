
public class GraphColoring {

    static int V = 4;
    static int M = 2;

    static int[][] graph = {
        {0, 1, 1, 0},
        {1, 0, 1, 1},
        {1, 1, 0, 1},
        {0, 1, 1, 0}
    };

    static String[] colors = {"Red", "Green"};
    static int[] color = new int[V];

    static boolean isSafe(int vertex, int c) {

        for (int i = 0; i < V; i++) {

            if (graph[vertex][i] == 1 && color[i] == c) {
                return false;
            }
        }

        return true;
    }

    static boolean graphColoring(int vertex) {

        if (vertex == V) {
            return true;
        }

        for (int c = 0; c < M; c++) {

            if (isSafe(vertex, c)) {

                color[vertex] = c;

                if (graphColoring(vertex + 1)) {
                    return true;
                }

                color[vertex] = -1;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        for (int i = 0; i < V; i++) {
            color[i] = -1;
        }

        System.out.println("Graph Coloring using Backtracking");
        System.out.println("Available colors: Red and Green\n");

        if (graphColoring(0)) {

            System.out.println("Graph colored successfully:");

            for (int i = 0; i < V; i++) {
                System.out.println((char)('A' + i) + " : " + colors[color[i]]);
            }

        } else {
            System.out.println("No solution exists using two colors.");
        }
    }
}
