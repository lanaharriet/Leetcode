// Last updated: 12/28/2026, 12:08:03 PM
class Solution {
    public int singleNumber(int[] nums) {
        int result=0;
        for(int x:nums){
            result^=x;
        }
        return result;
    }
}