// Last updated: 12/28/2026, 12:02:44 PM
class Solution {
    public int removeBoxes(int[] boxes) {
        int n = boxes.length;
        int[][][] dp = new int[n][n][n];
        return calculatePoints(boxes, dp, 0, n - 1, 0);
    }

    private int calculatePoints(int[] boxes, int[][][] dp, int l, int r, int k) {
        if (l > r) {
            return 0;
        }

        if (dp[l][r][k] != 0) {
            return dp[l][r][k];
        }

        // Optimization: group contiguous identical boxes at the end of the range
        int origR = r;
        int origK = k;
        while (r > l && boxes[r] == boxes[r - 1]) {
            r--;
            k++;
        }

        // Option 1: Remove the last box (and all identical boxes attached to it)
        int res = calculatePoints(boxes, dp, l, r - 1, 0) + (k + 1) * (k + 1);

        // Option 2: Try to merge boxes[r] with an earlier matching box boxes[i]
        for (int i = l; i < r; i++) {
            if (boxes[i] == boxes[r]) {
                res = Math.max(res, calculatePoints(boxes, dp, l, i, k + 1) 
                                   + calculatePoints(boxes, dp, i + 1, r - 1, 0));
            }
        }

        return dp[l][origR][origK] = res;
    }
}