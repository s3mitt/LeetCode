class Solution {
    private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression
            x = parent[x];
        }
        return x;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        // Union the indices
        for (List<Integer> p : pairs) {
            int a = find(p.get(0));
            int b = find(p.get(1));
            if (a != b) parent[a] = b;
        }

        // Collect characters of each component in a min-heap
        PriorityQueue<Character>[] groups = new PriorityQueue[n];
        for (int i = 0; i < n; i++) {
            int root = find(i);
            if (groups[root] == null) groups[root] = new PriorityQueue<>();
            groups[root].add(s.charAt(i));
        }

        // Rebuild: at each index take the smallest char from its component
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(groups[find(i)].poll());
        }
        return sb.toString();
    }
}