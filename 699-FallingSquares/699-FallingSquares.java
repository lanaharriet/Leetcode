// Last updated: 12/28/2026, 12:01:43 PM
class Solution {
    public List<Integer> fallingSquares(int[][] positions) {
        int n = positions.length;
        int[] heights = new int[n];
        List<Integer> res = new ArrayList<>(n);
        int maxHeight = 0;

        for (int i = 0; i < n; i++) {
            int left1 = positions[i][0];
            int size = positions[i][1];
            int right1 = left1 + size;
            int baseHeight = 0;

            for (int j = 0; j < i; j++) {
                int left2 = positions[j][0];
                int right2 = left2 + positions[j][1];

                if (left1 < right2 && right1 > left2) {
                    if (heights[j] > baseHeight) {
                        baseHeight = heights[j];
                    }
                }
            }

            int currHeight = baseHeight + size;
            heights[i] = currHeight;
            if (currHeight > maxHeight) {
                maxHeight = currHeight;
            }
            res.add(maxHeight);
        }

        return res;
    }
}