// Last updated: 12/28/2026, 12:08:10 PM
class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        if (n <= 1) return n;

        int candies = 1;
        int up = 0, down = 0, peak = 0;

        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                up++;
                down = 0;
                peak = up;
                candies += 1 + up;
            } else if (ratings[i] == ratings[i - 1]) {
                up = 0;
                down = 0;
                peak = 0;
                candies += 1;
            } else {
                down++;
                up = 0;
                candies += down + (down > peak ? 1 : 0);
            }
        }

        return candies;
    }
}