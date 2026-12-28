// Last updated: 12/28/2026, 11:57:30 AM
class Solution {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
        int max=0;
        while(k>0){
            if(numOnes>0){
                numOnes--;
                max++;
                k--;
            }
            else if(numZeros>0){
                numZeros--;
                k--;
            }
            else{
                numNegOnes--;
                max--;
                k--;
            }
        }
        return max;
        
    }
}