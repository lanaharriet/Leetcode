// Last updated: 12/28/2026, 12:03:01 PM
class Solution {
    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);

        for (int m = 62; m >= 2; m--) {
            long k = (long) Math.pow(num, 1.0 / m);
            if (k >= 2) {
                long sum = 0;
                for (int i = 0; i <= m; i++) {
                    sum = sum * k + 1;
                }
                if (sum == num) {
                    return String.valueOf(k);
                }
            }
        }

        return String.valueOf(num - 1);
    }
}