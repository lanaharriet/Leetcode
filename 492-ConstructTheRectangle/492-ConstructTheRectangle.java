// Last updated: 12/28/2026, 12:02:57 PM
class Solution {
    public int[] constructRectangle(int area) {
        int w = (int) Math.sqrt(area);

        while (area % w != 0) {
            w--;
        }

        return new int[]{area / w, w};
    }
}