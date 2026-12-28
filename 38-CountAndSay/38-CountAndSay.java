// Last updated: 12/28/2026, 12:13:06 PM
class Solution {
    private static final String[] TABLE = new String[31];

    static {
        TABLE[1] = "1";
        for (int i = 2; i <= 30; i++) {
            char[] prev = TABLE[i - 1].toCharArray();
            StringBuilder sb = new StringBuilder();
            int n = prev.length;
            int count = 1;

            for (int j = 1; j < n; j++) {
                if (prev[j] == prev[j - 1]) {
                    count++;
                } else {
                    sb.append(count).append(prev[j - 1]);
                    count = 1;
                }
            }
            sb.append(count).append(prev[n - 1]);
            TABLE[i] = sb.toString();
        }
    }

    public String countAndSay(int n) {
        return TABLE[n];
    }
}