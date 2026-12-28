// Last updated: 12/28/2026, 12:01:29 PM
class Solution {
    public int countPrimeSetBits(int left, int right) {
        int primeMask = 0b10100010100010101100;
        int count = 0;

        for (int i = left; i <= right; i++) {
            if (((primeMask >> Integer.bitCount(i)) & 1) != 0) {
                count++;
            }
        }

        return count;
    }
}