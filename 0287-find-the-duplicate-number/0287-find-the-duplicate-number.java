class Solution {
    public int findDuplicate(int[] nums) {
        Arrays.sort(nums);
        int ans=0;
        int i=0;
        int j=1;
        while(j<nums.length)
        {
            if(nums[i]==nums[j])
            {
                ans=nums[i];
                break;
            }
            else
            {
                i++;
                j++;
            }
        }
        return ans;
    }
}