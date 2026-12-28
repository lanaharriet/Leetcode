// Last updated: 12/28/2026, 12:04:51 PM
class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        char[] s = num.toCharArray();

        // i is the length of the first number s[0...i-1]
        for (int i = 1; i <= n / 2; i++) {
            if (s[0] == '0' && i > 1) {
                break;
            }
            long n1 = parse(s, 0, i);
            if (n1 == -1) break;

            // j is the length of the second number s[i...i+j-1]
            for (int j = 1; n - i - j >= Math.max(i, j); j++) {
                if (s[i] == '0' && j > 1) {
                    break;
                }
                long n2 = parse(s, i, i + j);
                if (n2 == -1) break;

                if (isValid(n1, n2, i + j, s)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean isValid(long n1, long n2, int start, char[] s) {
        int n = s.length;
        while (start < n) {
            long sum = n1 + n2;
            // Check for potential long overflow during addition
            if (sum < 0) return false;

            // Measure length of sum
            long temp = sum;
            int len = (temp == 0) ? 1 : 0;
            while (temp > 0) {
                len++;
                temp /= 10;
            }

            if (start + len > n) return false;

            // Verify whether s[start ... start + len - 1] matches sum
            long val = parse(s, start, start + len);
            if (val != sum) return false;

            start += len;
            n1 = n2;
            n2 = sum;
        }

        return true;
    }

    // Fast parse without object creation; returns -1 on overflow (> 18 digits)
    private long parse(char[] s, int start, int end) {
        if (end - start > 18) return -1;
        long res = 0;
        for (int k = start; k < end; k++) {
            res = res * 10 + (s[k] - '0');
        }
        return res;
    }
}