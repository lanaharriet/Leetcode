// Last updated: 12/28/2026, 12:02:49 PM
class Solution {
    public int findMinMoves(int[] machines) {
        int total = 0;
        for (int load : machines) {
            total += load;
        }

        int n = machines.length;
        if (total % n != 0) {
            return -1;
        }

        int target = total / n;
        int maxMoves = 0;
        int runningBalance = 0;

        for (int load : machines) {
            int diff = load - target;
            runningBalance += diff;

            // At each step, the answer is bounded by:
            // 1. The net flow crossing between left and right partitions: |runningBalance|
            // 2. The dresses this single machine must export: diff
            maxMoves = Math.max(maxMoves, Math.max(Math.abs(runningBalance), diff));
        }

        return maxMoves;
    }
}