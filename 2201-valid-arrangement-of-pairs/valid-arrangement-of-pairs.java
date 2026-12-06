class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();
        for (int[] pair : pairs) {
            graph.computeIfAbsent(pair[0], k -> new ArrayList<>()).add(pair[1]);
            out.put(pair[0], out.getOrDefault(pair[0], 0) + 1);
            in.put(pair[1], in.getOrDefault(pair[1], 0) + 1);
        }
        int start = pairs[0][0];
        for (int node : out.keySet()) {
            if (out.getOrDefault(node, 0) > in.getOrDefault(node, 0)) {
                start = node;
                break;
            }
        }
        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int node = stack.peek();
            List<Integer> edges = graph.get(node);
            if (edges != null && !edges.isEmpty()) {
                stack.push(edges.remove(edges.size() - 1));
            } else {
                path.add(stack.pop());
            }
        }
        int[][] result = new int[pairs.length][2];
        int index = 0;
        for (int i = path.size() - 1; i > 0; i--) {
            result[index][0] = path.get(i);
            result[index][1] = path.get(i - 1);
            index++;
        }
        return result;
    }
}