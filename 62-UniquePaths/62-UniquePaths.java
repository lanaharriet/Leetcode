// Last updated: 12/28/2026, 12:11:09 PM
class Solution {
    public int uniquePaths(int m, int n) {
        // Total moves = (m - 1) down + (n - 1) right = m + n - 2
        // We choose (m - 1) down moves: C(m + n - 2, m - 1)
        int totalMoves = m + n - 2;
        int k = Math.min(m - 1, n - 1);

        long ans = 1;
        for (int i = 1; i <= k; i++) {
            ans = ans * (totalMoves - k + i) / i;
        }

        return (int) ans;
    }
}