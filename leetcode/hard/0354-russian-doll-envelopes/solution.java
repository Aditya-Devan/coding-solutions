class Solution {
    public int maxEnvelopes(int[][] envelopes) {
       
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] == b[0]) {
                return b[1] - a[1]; 
            }
            return a[0] - b[0]; 
        });

      int[] heights = Arrays.stream(envelopes).mapToInt(e -> e[1]).toArray();
        return lengthOfLIS(heights);

    }

     public static int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int num : nums) {
            int left = 0;
            int right = size;
            while (left < right) {
                int mid = (left + right) >> 1;
                if (tails[mid] < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            tails[left] = num;      
            if (left == size) {
                size++;                                                              
            }
        }

        return size;
    }
    
}
