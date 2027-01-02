class Solution {
    static final long MOD= 1_000_000_007L;
    public int maximumPowerValue(int n) {
        int bestx=1;
        int besty=n-1;

         double maxLog = Double.NEGATIVE_INFINITY;

        for(int x=1;x<=n;x++){
            int y=n-x;
            double score=y * Math.log(x);

            if(score>maxLog){
                maxLog=score;
                bestx=x;
                besty=y;
            }
        }

        return (int) modPow(bestx,besty);
        
    }
        

        private long modPow(long base, int exp) {
        long ans = 1;

        base %= MOD;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                ans = (ans * base) % MOD;
            }

            base = (base * base) % MOD;
            exp >>= 1;
        }

        return ans;
    }
}