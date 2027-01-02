class Solution {
    public int longestValidSubarray(int[] nums) {
        int n=nums.length;
        int ans=0;
        for(int i=0;i<n;i++){
            long sum=0;
            HashSet<Integer> set=new HashSet<>();
            for(int j=i;j<n;j++){
                sum+=nums[j];
                set.add(nums[j]);

                int len=j-i+1;
                if(sum%len==0){
                    long avg=sum/len;
                    if(!set.contains((int) avg)){
                        ans=Math.max(ans,len);
                    }
                }
            }
        }
        return ans;
    }
}      