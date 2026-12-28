
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] right = new int[n];

        // Find the farthest coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                right[l] = Math.max(right[l], r + 1);
            }
        }

        // Build maximum coverage prefix
        for (int i = 1; i < n; i++) {
            right[i] = Math.max(right[i], right[i - 1]);
        }

        int ans = 0;
        int i = 0;

        while (i < n) {
            if (right[i] > i) {
                i = right[i];
            } else {
                // Place an additional bulb at i + 1
                int pos = Math.min(n - 1, i + 1);

                ans++;
                i = pos + 2;
            }
        }

        return ans;
    }
}
