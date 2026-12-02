import java.util.*;

class Solution {
    private static class FenwickTree {
        private final int[] bit;

        FenwickTree(int size) {
            this.bit = new int[size + 1];
        }

        void add(int idx, int delta) {
            for (int i = idx; i < bit.length; i += i & -i) {
                bit[i] += delta;
            }
        }

        int query(int idx) {
            int sum = 0;
            for (int i = idx; i > 0; i -= i & -i) {
                sum += bit[i];
            }
            return sum;
        }
    }

    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        long lo = lower;
        long hi = upper;

        // Collect all values that will be queried or inserted
        long[] candidates = new long[(n + 1) * 3];
        int ptr = 0;
        for (long p : prefix) {
            candidates[ptr++] = p;
            candidates[ptr++] = p - lo;
            candidates[ptr++] = p - hi;
        }

        Arrays.sort(candidates);
        int m = 0;
        for (int i = 0; i < candidates.length; i++) {
            if (i == 0 || candidates[i] != candidates[i - 1]) {
                candidates[m++] = candidates[i];
            }
        }
        long[] uniqueVals = Arrays.copyOf(candidates, m);

        FenwickTree ft = new FenwickTree(m);
        int count = 0;

        for (long p : prefix) {
            // Number of prior prefix sums <= p - lo
            int rightRank = lowerBound(uniqueVals, p - lo) + 1;
            // Number of prior prefix sums < p - hi
            int leftRank = lowerBound(uniqueVals, p - hi) + 1;

            count += ft.query(rightRank) - ft.query(leftRank - 1);

            int curRank = lowerBound(uniqueVals, p) + 1;
            ft.add(curRank, 1);
        }

        return count;
    }

    // First index in sorted arr where arr[idx] >= target
    private int lowerBound(long[] arr, long target) {
        int left = 0;
        int right = arr.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}