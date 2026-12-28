// Last updated: 12/28/2026, 12:02:39 PM
class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;

        // If total elements do not match, the reshape operation is invalid
        if (m * n != r * c) {
            return mat;
        }

        int[][] res = new int[r][c];
        int total = m * n;

        for (int i = 0; i < total; i++) {
            res[i / c][i % c] = mat[i / n][i % n];
        }

        return res;
    }
}