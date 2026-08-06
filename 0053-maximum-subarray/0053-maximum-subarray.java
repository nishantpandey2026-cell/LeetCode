class Solution {
    public int maxSubArray(int[] nums) {
        int currSum=nums[0];// kadane pattern to find sum
        int maxSum=nums[0];// to return answer
        for(int i=1;i<nums.length;i++)//to iterate all element of array
        {
             currSum=Math.max(nums[i],nums[i]+currSum);
             maxSum=Math.max(currSum,maxSum);
        }
        return maxSum;
    }
}