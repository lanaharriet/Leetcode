// Last updated: 12/28/2026, 11:59:22 AM
class Solution {
    public int subtractProductAndSum(int n) {
        int prod = 1, sum = 0;

        while (n > 0) {
            int digit = n % 10;
            prod *= digit;
            sum += digit;
            n /= 10;
        }

        return prod - sum;
    }
}