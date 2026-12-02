class Solution{
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (List<Integer> pair : pairs) {
            union(parent, pair.get(0), pair.get(1));
        }
        List<List<Integer>> groups = new ArrayList<>();
        for (int i = 0; i < n; i++) groups.add(new ArrayList<>());
        for (int i = 0; i < n; i++) groups.get(find(parent, i)).add(i);
        char[] result = s.toCharArray();
        for (List<Integer> group : groups) {
            if (group.isEmpty()) continue;
            List<Character> chars = new ArrayList<>();
            for (int index : group) chars.add(s.charAt(index));
            Collections.sort(chars);
            for (int i = 0; i < group.size(); i++) {
                result[group.get(i)] = chars.get(i);
            }
        }
        return new String(result);
    }
    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }
    private void union(int[] parent, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);
        if (rootA != rootB) parent[rootA] = rootB;
    }
}