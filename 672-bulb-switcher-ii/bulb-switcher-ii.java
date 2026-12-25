
class Solution {
    public int flipLights(int n, int presses) {

        n = Math.min(n, 6);
        presses = Math.min(presses, 3);

        boolean[] visited = new boolean[64];

        int initial = (1 << n) - 1;

        dfs(initial, n, presses, visited);

        int count = 0;

        for (boolean status : visited) {
            if (status) {
                count++;
            }
        }

        return count;
    }

    void dfs(int state, int n, int presses,
             boolean[] visited) {

        if (presses == 0) {
            visited[state] = true;
            return;
        }

        int all = (1 << n) - 1;

        int even = 0;
        int odd = 0;
        int three = 0;

        for (int i = 0; i < n; i++) {

            int pos = i + 1;

            if (pos % 2 == 0)
                even |= (1 << i);

            if (pos % 2 == 1)
                odd |= (1 << i);

            if ((pos - 1) % 3 == 0)
                three |= (1 << i);
        }

        dfs(state ^ all, n, presses - 1, visited);
        dfs(state ^ even, n, presses - 1, visited);
        dfs(state ^ odd, n, presses - 1, visited);
        dfs(state ^ three, n, presses - 1, visited);
    }
}
