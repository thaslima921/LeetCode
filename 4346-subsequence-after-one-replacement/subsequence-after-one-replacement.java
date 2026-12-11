class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        final int INF = m + 1;

        // prefixEnd[i] = smallest index in t after matching s[0..i-1]
        // (i.e., last matched index in t for s[0..i-1], or -1 for empty prefix)
        int[] prefixEnd = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                prefixEnd[i] = -1;
            } else {
                while (j < m && t.charAt(j) != s.charAt(i - 1)) {
                    j++;
                }
                if (j == m) {
                    prefixEnd[i] = INF;
                } else {
                    prefixEnd[i] = j;
                    j++;
                }
            }
        }

        // Check if full string s is already a subsequence of t
        int fullMatchIdx = 0;
        for (int idx = 0; idx < m && fullMatchIdx < n; idx++) {
            if (t.charAt(idx) == s.charAt(fullMatchIdx)) {
                fullMatchIdx++;
            }
        }
        if (fullMatchIdx == n) {
            return true;
        }

        // suffixStart[i] = largest index in t where matching s[i+1..n-1] can start
        // (or m if s[i+1..n-1] is empty)
        int[] suffixStart = new int[n];
        int k = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (i == n - 1) {
                suffixStart[i] = m;
            } else {
                while (k >= 0 && t.charAt(k) != s.charAt(i + 1)) {
                    k--;
                }
                if (k < 0) {
                    suffixStart[i] = -1;
                } else {
                    suffixStart[i] = k;
                    k--;
                }
            }
        }

        // Try replacing character at index i
        for (int i = 0; i < n; i++) {
            int left = prefixEnd[i];
            int right = suffixStart[i];
            if (left != INF && right != -1 && right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}