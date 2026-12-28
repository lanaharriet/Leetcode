// Last updated: 12/28/2026, 12:05:07 PM
class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;

        // 8 possible neighbor directions
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int liveNeighbors = 0;

                for (int i = 0; i < 8; i++) {
                    int nr = r + dx[i];
                    int nc = c + dy[i];

                    if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                        // 1: live cell, -1: live cell that will die
                        if (board[nr][nc] == 1 || board[nr][nc] == -1) {
                            liveNeighbors++;
                        }
                    }
                }

                // Apply rules using intermediate states
                if (board[r][c] == 1) {
                    if (liveNeighbors < 2 || liveNeighbors > 3) {
                        board[r][c] = -1; // Live -> Dead
                    }
                } else {
                    if (liveNeighbors == 3) {
                        board[r][c] = 2;  // Dead -> Live
                    }
                }
            }
        }

        // Final pass: convert intermediate states to 0 or 1
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 2) {
                    board[r][c] = 1;
                } else if (board[r][c] == -1) {
                    board[r][c] = 0;
                }
            }
        }
    }
}