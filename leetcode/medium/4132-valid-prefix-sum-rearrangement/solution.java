class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        Arrays.sort(nums);

        long totalSum = 0;
        int badIndex = -1;

        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
            if (totalSum == k) {
                badIndex = i;
            }
        }

        if (totalSum == k) {
            return new int[0];
        }

        if (badIndex == -1) {
            return nums;
        }

        if (nums[badIndex] != nums[n - 1]) {
            swap(nums, badIndex, n - 1);
            return nums;
        }

        if (nums[0] < nums[n - 1]) {
            swap(nums, 0, n - 1);
            return nums;
        }

        return new int[0];
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}

