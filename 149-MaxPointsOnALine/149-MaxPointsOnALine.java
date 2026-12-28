// Last updated: 12/28/2026, 12:07:35 PM
class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) {
            return n;
        }

        int max = 2;

        for (int i = 0; i < n; i++) {
            // Early exit if the remaining points cannot exceed the best result found
            if (max >= n - i || max > n / 2 && max >= n - i) {
                // optional optimization, but simple loop is fast enough for n <= 300
            }

            Map<String, Integer> map = new HashMap<>();
            int localMax = 0;

            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];

                int g = gcd(dx, dy);
                dx /= g;
                dy /= g;

                // Normalize sign so identical lines share the exact same key
                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }

                String key = dx + "/" + dy;
                int count = map.getOrDefault(key, 0) + 1;
                map.put(key, count);
                localMax = Math.max(localMax, count);
            }

            // +1 to count points[i] itself
            max = Math.max(max, localMax + 1);
        }

        return max;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}