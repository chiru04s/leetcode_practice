class Solution {
    public int[][] validArrangement(int[][] pairs) {
        
        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate in-degree/out-degree
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        List<int[]> result = new ArrayList<>();
        dfs(start, graph, result);

        // Reverse the result
        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int node,
                     Map<Integer, Stack<Integer>> graph,
                     List<int[]> result) {

        Stack<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {

            int next = edges.pop();

            dfs(next, graph, result);

            result.add(new int[]{node, next});
    }
}
}