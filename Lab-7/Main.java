class Main {
    public static void main(String[] args) {

        // Buildings (vertices)
        String[] vertices = {
            "Liberal Arts",
            "Student Services",
            "Health Careers & Sciences",
            "Health Technologies Center",
            "Recreation Center",
            "Technology Learning Center",
            "Business & Technology",
            "Theatre"
        };

        // Walkway connections (edges)
        int[][] edges = {
            {0,1},{1,0},
            {0,7},{7,0},
            {1,2},{2,1},
            {1,5},{5,1},
            {2,3},{3,2},
            {2,4},{4,2},
            {4,5},{5,4},
            {5,6},{6,5},
            {6,7},{7,6}
        };

        // Create graph
        UnweightedGraph<String> graph = new UnweightedGraph<>(vertices, edges);

        // DFS starting from Business & Technology (vertex 6)
        UnweightedGraph<String>.SearchTree dfs = graph.dfs(6);

        // Search order
        System.out.println("Search Order:");
        for (int i : dfs.getSearchOrder()) {
            System.out.println(graph.getVertex(i));
        }

        // Parent-child relationships
        System.out.println("\nParent Relationships:");
        for (int i = 0; i < graph.getSize(); i++) {
            if (dfs.getParent(i) == -1)
                System.out.println(graph.getVertex(i) + " is the root");
            else
                System.out.println(graph.getVertex(dfs.getParent(i)) +
                        " -> " + graph.getVertex(i));
        }

        // Paths
        System.out.println();
        dfs.printPath(3);
        System.out.println();

        dfs.printPath(1);
        System.out.println();

        dfs.printPath(4);
        System.out.println();

        // Print DFS tree
        System.out.println();
        dfs.printTree();
    }
}