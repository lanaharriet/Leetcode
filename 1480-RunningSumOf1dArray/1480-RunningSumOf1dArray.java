// Last updated: 12/28/2026, 11:58:53 AM
class Solution {
    public int[] runningSum(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            nums[i]=sum;
        }
    return nums;  
    }
}