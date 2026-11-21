
import java.util.*;

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;

        List<Integer>[] children = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            children[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            children[parent[i]].add(i);
        }

        int[] newParent = parent.clone();
        int[] last = new int[26];
        Arrays.fill(last, -1);

        int[] stack = new int[n];
        int[] next = new int[n];
        int[] previous = new int[n];

        int top = 0;
        stack[top++] = 0;

        // DFS on original tree
        while (top > 0) {
            int u = stack[top - 1];
            int c = s.charAt(u) - 'a';

            if (next[u] == 0) {
                previous[u] = last[c];

                if (last[c] != -1) {
                    newParent[u] = last[c];
                }

                last[c] = u;
            }

            if (next[u] < children[u].size()) {
                int v = children[u].get(next[u]++);
                stack[top++] = v;
            } else {
                last[c] = previous[u];
                top--;
            }
        }

        // Build modified tree
        List<Integer>[] modified = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            modified[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            modified[newParent[i]].add(i);
        }

        // Get traversal order
        int[] order = new int[n];
        top = 0;
        int count = 0;

        stack[top++] = 0;

        while (top > 0) {
            int u = stack[--top];
            order[count++] = u;

            for (int v : modified[u]) {
                stack[top++] = v;
            }
        }

        // Calculate subtree sizes in reverse order
        int[] ans = new int[n];
        Arrays.fill(ans, 1);

        for (int i = count - 1; i > 0; i--) {
            int u = order[i];
            ans[newParent[u]] += ans[u];
        }

        return ans;
    }
}
