class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int minVal = nums[0], maxVal = nums[0];
        for (int num : nums) {
            minVal = Math.min(minVal, num);
            maxVal = Math.max(maxVal, num);
        }
        int maxDiff = maxVal - minVal;

        // Sieve of Eratosthenes: false = prime, true = composite
        boolean[] isComposite = new boolean[maxDiff + 1];
        if (maxDiff >= 0) isComposite[0] = true;
        if (maxDiff >= 1) isComposite[1] = true;
        for (int i = 2; i * i <= maxDiff; i++) {
            if (!isComposite[i]) {
                for (int j = i * i; j <= maxDiff; j += i) {
                    isComposite[j] = true;
                }
            }
        }

        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int ans = 1;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int diff = Math.abs(nums[i] - nums[j]);
                if (!isComposite[diff]) {
                    dp[j] = Math.max(dp[j], dp[i] + 1);
                    ans = Math.max(ans, dp[j]);
                }
            }
        }
        return ans;
    }
}