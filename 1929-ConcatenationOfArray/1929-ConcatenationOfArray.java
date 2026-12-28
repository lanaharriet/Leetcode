// Last updated: 12/28/2026, 11:57:56 AM
class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2 * n];

        for (int i = 0; i < n; i++) {
            ans[i] = nums[i];      
            ans[i + n] = nums[i];   
        }

        return ans;
    }
}