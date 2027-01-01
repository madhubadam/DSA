class Solution {
    public int maxProduct(int[] nums) {
        int maxproduct=nums[0];
        int minproduct=nums[0];
        int result=nums[0];
        for(int i=1;i<nums.length;i++){
            int tempmax=maxproduct;
            int tempmin=minproduct;
            maxproduct=Math.max(nums[i],Math.max(nums[i]*tempmax,nums[i]*tempmin));
            minproduct=Math.min(nums[i],Math.min(nums[i]*tempmax,nums[i]*tempmin));
            result=Math.max(result,maxproduct);
        }
        return result;
        
    }
}