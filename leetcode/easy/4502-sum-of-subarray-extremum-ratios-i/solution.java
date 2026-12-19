class Solution {
    public double extremumRatioSum(int[] nums) {
        int n=nums.length;
        double totalSum=0.0;
        for(int i=0;i<n;i++){
            int mx=nums[i];
            int mn=nums[i];
            for(int j=i;j<n;j++){
                mx=Math.max(mx,nums[j]);
                mn=Math.min(mn,nums[j]);
                totalSum+=(double) mx/mn;
            }
        }

        return totalSum;
    }
}