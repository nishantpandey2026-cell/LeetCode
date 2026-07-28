class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int left=0;
        int right=nums.length-1;

        while(left<nums.length-1 && nums[left]<=nums[left+1])
        {
            left++;
        }
        if(left==nums.length-1)
        {
            return 0;
        }
        while(right>0 && nums[right]>=nums[right-1])
        {
            right--;
        }
        int xmin=nums[left];
        int xmax=nums[left];
        for(int i=left;i<=right;i++)
        {
            xmin=Math.min(xmin,nums[i]);
            xmax=Math.max(xmax,nums[i]);
        }
        while(left>0 && nums[left-1]>xmin)
        {
            left--;
        }
        while (right <  nums.length-1 && nums[right + 1] < xmax) {
            right++;
        }
        return right-left+1;
    }
}