class Solution {
    public int countSubarrays(int[] nums) {
        Set<Integer> seen=new HashSet<>();
        int count=0;
        for(int num: nums){
            if(!seen.add(num)){
                count++;
            }
        }
        return count;
    }
}