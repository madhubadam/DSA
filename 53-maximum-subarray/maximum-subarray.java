class Solution {
    public int maxSubArray(int[] nums) {
        int currentsum=0;
        int maxsum=nums[0];
        for(int i:nums){
            currentsum+=i;
            maxsum=Math.max(currentsum,maxsum);

            if(currentsum<0){
                currentsum=0;
            }
        }
        return maxsum;
    }
}