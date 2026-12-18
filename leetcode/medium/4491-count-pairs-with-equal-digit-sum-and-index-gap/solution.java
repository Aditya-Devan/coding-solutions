class Solution {
    public long countPairs(int[] nums, int d) {
        long ans=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        for(int j=d;j<n;j++){
            int ds1=digitSum(nums[j-d]);
            map.put(ds1,map.getOrDefault(ds1,0)+1);

            int ds2=digitSum(nums[j]);
             if(map.containsKey(ds2)){
                 ans+=map.get(ds2);
             }
        }

        return ans;
        
    }

    public int digitSum(int num){
        int sum=0;
        while(num>0){
            sum+=num%10;
            num/=10;
        }
        return sum;
    }
    
}