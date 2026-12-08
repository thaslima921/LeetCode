import java.util.*;

class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        DSU dsu = new DSU(n);

        // Step 1: Connect all indices that can be swapped
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            dsu.union(a, b);
        }

        // Step 2: Group indices by their connected component
        List<Integer>[] groups = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);

            if (groups[root] == null) {
                groups[root] = new ArrayList<>();
            }

            groups[root].add(i);
        }

        // Step 3: Sort characters within each component
        char[] result = s.toCharArray();

        for (List<Integer> group : groups) {

            if (group == null) {
                continue;
            }

            // Extract characters from this component
            char[] chars = new char[group.size()];

            for (int i = 0; i < group.size(); i++) {
                chars[i] = s.charAt(group.get(i));
            }

            // Sort characters in ascending order
            Arrays.sort(chars);

            // Place sorted characters at sorted indices
            for (int i = 0; i < group.size(); i++) {
                result[group.get(i)] = chars[i];
            }
        }

        return new String(result);
    }

    // Disjoint Set Union
    static class DSU {

        int[] parent;
        int[] size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        // Find with path compression
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }

            return parent[x];
        }

        // Union by size
        void union(int a, int b) {

            int rootA = find(a);
            int rootB = find(b);

            if (rootA == rootB) {
                return;
            }

            if (size[rootA] < size[rootB]) {
                int temp = rootA;
                rootA = rootB;
                rootB = temp;
            }

            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }
}
