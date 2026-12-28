// Last updated: 12/28/2026, 12:03:53 PM
import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        long totalArea = 0;
        Set<String> set = new HashSet<>();

        for (int[] rect : rectangles) {
            int x1 = rect[0], y1 = rect[1];
            int x2 = rect[2], y2 = rect[3];

            minX = Math.min(minX, x1);
            minY = Math.min(minY, y1);
            maxX = Math.max(maxX, x2);
            maxY = Math.max(maxY, y2);

            totalArea += (long) (x2 - x1) * (y2 - y1);

            // Toggle the 4 corners in the set
            toggle(set, x1 + " " + y1);
            toggle(set, x1 + " " + y2);
            toggle(set, x2 + " " + y1);
            toggle(set, x2 + " " + y2);
        }

        // 1. Check if exactly 4 corners remain
        if (set.size() != 4 ||
            !set.contains(minX + " " + minY) ||
            !set.contains(minX + " " + maxY) ||
            !set.contains(maxX + " " + minY) ||
            !set.contains(maxX + " " + maxY)) {
            return false;
        }

        // 2. Check if total sum of areas matches the bounding box area
        long boundingArea = (long) (maxX - minX) * (maxY - minY);
        return totalArea == boundingArea;
    }

    private void toggle(Set<String> set, String point) {
        if (!set.add(point)) {
            set.remove(point);
        }
    }
}