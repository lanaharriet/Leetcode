// Last updated: 12/28/2026, 12:04:30 PM
class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] memo = new int[m][n];
        int maxLen = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int len = dfs(matrix, i, j, memo, m, n);
                if (len > maxLen) {
                    maxLen = len;
                }
            }
        }

        return maxLen;
    }

    private int dfs(int[][] matrix, int r, int c, int[][] memo, int m, int n) {
        if (memo[r][c] != 0) return memo[r][c];

        int val = matrix[r][c];
        int max = 1;

        if (r > 0 && matrix[r - 1][c] > val) {
            int len = 1 + dfs(matrix, r - 1, c, memo, m, n);
            if (len > max) max = len;
        }
        if (r + 1 < m && matrix[r + 1][c] > val) {
            int len = 1 + dfs(matrix, r + 1, c, memo, m, n);
            if (len > max) max = len;
        }
        if (c > 0 && matrix[r][c - 1] > val) {
            int len = 1 + dfs(matrix, r, c - 1, memo, m, n);
            if (len > max) max = len;
        }
        if (c + 1 < n && matrix[r][c + 1] > val) {
            int len = 1 + dfs(matrix, r, c + 1, memo, m, n);
            if (len > max) max = len;
        }

        memo[r][c] = max;
        return max;
    }
}