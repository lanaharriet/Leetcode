// Last updated: 12/28/2026, 12:01:09 PM
class Solution {
    public double largestTriangleArea(int[][] points) {
        int n = points.length;
        if (n < 3) return 0.0;

        // Step 1: Compute Convex Hull (Monotone Chain)
        // Sort points by x, then y
        java.util.Arrays.sort(points, (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);

        int[] hullIdx = new int[2 * n];
        int k = 0;

        // Lower hull
        for (int i = 0; i < n; i++) {
            while (k >= 2 && cross(points[hullIdx[k - 2]], points[hullIdx[k - 1]], points[i]) <= 0) {
                k--;
            }
            hullIdx[k++] = i;
        }

        // Upper hull
        for (int i = n - 2, t = k + 1; i >= 0; i--) {
            while (k >= t && cross(points[hullIdx[k - 2]], points[hullIdx[k - 1]], points[i]) <= 0) {
                k--;
            }
            hullIdx[k++] = i;
        }

        int m = k - 1; // Number of unique vertices in the convex hull
        int[][] hull = new int[m][2];
        for (int i = 0; i < m; i++) {
            hull[i] = points[hullIdx[i]];
        }

        // Step 2: Rotating Calipers in O(m^2)
        int maxDoubleArea = 0;
        for (int i = 0; i < m; i++) {
            int p3 = (i + 2) % m;
            for (int j = (i + 1) % m; (j + 1) % m != i; j = (j + 1) % m) {
                while ((p3 + 1) % m != i && 
                       Math.abs(crossProduct(hull[i], hull[j], hull[(p3 + 1) % m])) > 
                       Math.abs(crossProduct(hull[i], hull[j], hull[p3]))) {
                    p3 = (p3 + 1) % m;
                }
                maxDoubleArea = Math.max(maxDoubleArea, Math.abs(crossProduct(hull[i], hull[j], hull[p3])));
            }
        }

        return maxDoubleArea * 0.5;
    }

    private long cross(int[] o, int[] a, int[] b) {
        return (long) (a[0] - o[0]) * (b[1] - o[1]) - (long) (a[1] - o[1]) * (b[0] - o[0]);
    }

    private int crossProduct(int[] a, int[] b, int[] c) {
        return a[0] * (b[1] - c[1]) + b[0] * (c[1] - a[1]) + c[0] * (a[1] - b[1]);
    }
}