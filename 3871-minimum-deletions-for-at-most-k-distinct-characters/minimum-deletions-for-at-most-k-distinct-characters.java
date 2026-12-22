
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequency of each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Count distinct characters
        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        // If distinct characters are already <= k
        if (distinct <= k) {
            return 0;
        }

        // Sort frequencies in ascending order
        Arrays.sort(freq);

        int deletions = 0;
        int remove = distinct - k;

        // Remove characters having smallest frequencies
        for (int i = 0; i < 26 && remove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                remove--;
            }
        }

        return deletions;
    }
}
