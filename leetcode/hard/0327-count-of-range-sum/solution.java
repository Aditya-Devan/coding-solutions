class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        long[] temp = new long[n + 1];
        return (int) countAndMerge(prefix, temp, 0, n + 1, (long) lower, (long) upper);
    }

    // Operates on half-open interval [start, end)
    private long countAndMerge(long[] prefix, long[] temp, int start, int end, long lower, long upper) {
        if (end - start <= 1) {
            return 0L;
        }

        int mid = start + (end - start) / 2;
        long count = countAndMerge(prefix, temp, start, mid, lower, upper)
                   + countAndMerge(prefix, temp, mid, end, lower, upper);

        // Count pairs (leftIdx, rightIdx) with leftIdx in [start, mid) and rightIdx in [mid, end)
        // such that lower <= prefix[rightIdx] - prefix[leftIdx] <= upper
        int lowBound = mid;
        int highBound = mid;
        for (int leftIdx = start; leftIdx < mid; leftIdx++) {
            while (lowBound < end && prefix[lowBound] - prefix[leftIdx] < lower) {
                lowBound++;
            }
            while (highBound < end && prefix[highBound] - prefix[leftIdx] <= upper) {
                highBound++;
            }
            count += (highBound - lowBound);
        }

        // Standard merge of two sorted halves [start, mid) and [mid, end)
        int i = start;
        int j = mid;
        int k = start;
        while (i < mid && j < end) {
            if (prefix[i] <= prefix[j]) {
                temp[k++] = prefix[i++];
            } else {
                temp[k++] = prefix[j++];
            }
        }
        while (i < mid) {
            temp[k++] = prefix[i++];
        }
        while (j < end) {
            temp[k++] = prefix[j++];
        }
        for (int idx = start; idx < end; idx++) {
            prefix[idx] = temp[idx];
        }

        return count;
    }
}