class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;

        // Calculate the sum of all elements
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDifference = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];

            // Average of the first i + 1 elements
            long leftAvg = leftSum / (i + 1);

            // Average of the remaining elements
            long rightAvg = 0;

            if (i < n - 1) {
                rightAvg = (totalSum - leftSum) / (n - i - 1);
            }

            // Calculate the absolute difference
            long difference = Math.abs(leftAvg - rightAvg);

            // Update only if the difference is strictly smaller
            if (difference < minDifference) {
                minDifference = difference;
                result = i;
            }
        }

        return result;
    }
}