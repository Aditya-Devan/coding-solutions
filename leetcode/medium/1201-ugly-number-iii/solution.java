class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1;
        long high = 2_000_000_000L;   

        long ans = 0;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            if (countUgly(mid, a, b, c) >= n) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return (int) ans;
    }

    private long countUgly(long x, int a, int b, int c) {
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        return x / a + x / b + x / c
             - x / ab - x / ac - x / bc
             + x / abc;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }
}
