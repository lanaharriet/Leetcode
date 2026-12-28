// Last updated: 12/28/2026, 12:10:18 PM
class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        char[] w = word.toCharArray();

        if (m * n < w.length) return false;

        // Frequency count check for early pruning
        int[] count = new int[128];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                count[board[i][j]]++;
            }
        }
        for (char c : w) {
            if (--count[c] < 0) return false;
        }

        // Reverse word if the tail character is rarer than the head to reduce search space
        if (count[w[0]] > count[w[w.length - 1]]) {
            for (int i = 0, j = w.length - 1; i < j; i++, j--) {
                char temp = w[i];
                w[i] = w[j];
                w[j] = temp;
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == w[0] && dfs(board, i, j, w, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, int i, int j, char[] word, int index) {
        if (index == word.length) {
            return true;
        }

        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] != word[index]) {
            return false;
        }

        char temp = board[i][j];
        board[i][j] = '#'; // Mark cell as visited

        boolean found = dfs(board, i + 1, j, word, index + 1)
                     || dfs(board, i - 1, j, word, index + 1)
                     || dfs(board, i, j + 1, word, index + 1)
                     || dfs(board, i, j - 1, word, index + 1);

        board[i][j] = temp; // Backtrack

        return found;
    }
}