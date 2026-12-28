// Last updated: 12/28/2026, 11:57:42 AM
class Solution {
    public int numberOfCuts(int n) {
        if(n==1){
            return 0;
        }
        if(n%2==0){
            return n/2;
        }
        return n;
        
    }
}