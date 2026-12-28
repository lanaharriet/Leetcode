// Last updated: 12/28/2026, 12:09:38 PM
class Solution {
    public int numTrees(int n) {
        // Catalan number C_n = C_{n-1} * 2 * (2n - 1) / (n + 1)
        long ans = 1;
        for (int i = 0; i < n; i++) {
            ans = ans * 2 * (2L * i + 1) / (i + 2);
        }
        return (int) ans;
    }
}