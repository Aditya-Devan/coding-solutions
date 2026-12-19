class Solution {
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        int n=events.length;
        long NEG_INF=Long.MIN_VALUE/4;

        long[][] dp = new long[3][n + 1];
        
        for (int s = 0; s < 3; s++) {
            Arrays.fill(dp[s], NEG_INF);
            dp[s][1] = events[0][s];
        }

        for (int i = 1; i < n; i++) {
            long[][] nextDp = new long[3][n + 1];
            for (int s = 0; s < 3; s++) {
                Arrays.fill(nextDp[s], NEG_INF);
            }

            // Precompute the best score ending in each previous state
            long[] bestPrev = new long[3];
            Arrays.fill(bestPrev, NEG_INF);
            for (int prev = 0; prev < 3; prev++) {
                for (int k = 1; k <= i; k++) {
                    bestPrev[prev] = Math.max(bestPrev[prev], dp[prev][k]);
                }
            }

            for (int cur = 0; cur < 3; cur++) {
                // Case 1: Switch from a different state (cur != prev) -> streak resets to 1
                long bestSwitch = NEG_INF;
                for (int prev = 0; prev < 3; prev++) {
                    if (prev != cur && bestPrev[prev] != NEG_INF) {
                        bestSwitch = Math.max(bestSwitch, bestPrev[prev] - transitionCost[prev][cur]);
                    }
                }
                if (bestSwitch != NEG_INF) {
                    nextDp[cur][1] = Math.max(nextDp[cur][1], bestSwitch + events[i][cur]);
                }

                // Case 2: Stay in the same state (cur == prev) -> pay decay[cur] * k
                for (int k = 1; k <= i; k++) {
                    if (dp[cur][k] != NEG_INF) {
                        long score = dp[cur][k] + events[i][cur] - (long) decay[cur] * k;
                        nextDp[cur][k + 1] = Math.max(nextDp[cur][k + 1], score);
                    }
                }
            }

            dp = nextDp;
        }

        long ans = NEG_INF;
        for (int s = 0; s < 3; s++) {
            for (int k = 1; k <= n; k++) {
                ans = Math.max(ans, dp[s][k]);
            }
        }

        return ans;
        
    }
}