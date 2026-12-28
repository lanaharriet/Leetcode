// Last updated: 12/28/2026, 12:08:16 PM
class Solution {
    public List<List<String>> partition(String s) {
        int n = s.length();
        char[] chars = s.toCharArray();
        boolean[][] dp = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (chars[i] == chars[j]) {
                    dp[i][j] = len == 2 || dp[i + 1][j - 1];
                }
            }
        }

        List<List<String>> result = new ArrayList<>();
        String[] current = new String[n];
        backtrack(s, chars, dp, 0, 0, current, result);
        return result;
    }

    private void backtrack(String s, char[] chars, boolean[][] dp, int start, int count, String[] current, List<List<String>> result) {
        int n = chars.length;
        if (start == n) {
            List<String> list = new ArrayList<>(count);
            for (int i = 0; i < count; i++) {
                list.add(current[i]);
            }
            result.add(list);
            return;
        }

        for (int end = start; end < n; end++) {
            if (dp[start][end]) {
                current[count] = s.substring(start, end + 1);
                backtrack(s, chars, dp, end + 1, count + 1, current, result);
            }
        }
    }
}