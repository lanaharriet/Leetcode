// Last updated: 12/28/2026, 12:01:49 PM
class Solution {
    private static final double EPSILON = 1e-6;

    public boolean judgePoint24(int[] cards) {
        double[] nums = new double[cards.length];
        for (int i = 0; i < cards.length; i++) {
            nums[i] = cards[i];
        }
        return solve(nums);
    }

    private boolean solve(double[] nums) {
        int n = nums.length;
        if (n == 1) {
            return Math.abs(nums[0] - 24.0) < EPSILON;
        }

        // Pick two distinct numbers nums[i] and nums[j]
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                // Create the next array of size n - 1
                double[] next = new double[n - 1];
                int idx = 0;
                for (int k = 0; k < n; k++) {
                    if (k != i && k != j) {
                        next[idx++] = nums[k];
                    }
                }

                double a = nums[i];
                double b = nums[j];

                // Compute all possible results of binary operations
                double[] results = new double[]{
                    a + b,
                    a - b,
                    a * b,
                    b != 0 ? a / b : Double.NaN
                };

                for (double res : results) {
                    if (Double.isNaN(res)) continue;

                    next[next.length - 1] = res;
                    if (solve(next)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}