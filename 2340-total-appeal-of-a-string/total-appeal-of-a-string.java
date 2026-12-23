
class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long appeal = 0;
        long total = 0;

        for (int i = 0; i < s.length(); i++) {

            int c = s.charAt(i) - 'a';

            appeal += i - last[c];

            last[c] = i;

            total += appeal;
        }

        return total;
    }
}
