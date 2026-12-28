// Last updated: 12/28/2026, 12:11:41 PM
class Solution {
    private int count = 0;

    public int totalNQueens(int n) {
        count = 0;
        int all = (1 << n) - 1;
        solve(0, 0, 0, all);
        return count;
    }

    private void solve(int cols, int diag1, int diag2, int all) {
        if (cols == all) {
            count++;
            return;
        }

        // Available spots where a queen can be placed
        int availablePositions = ~(cols | diag1 | diag2) & all;

        while (availablePositions != 0) {
            // Extract the lowest set bit (pick the first available position)
            int position = availablePositions & -availablePositions;

            // Place queen and recurse for next row
            solve(cols | position, (diag1 | position) << 1, (diag2 | position) >> 1, all);

            // Remove the tried position
            availablePositions -= position;
        }
    }
}