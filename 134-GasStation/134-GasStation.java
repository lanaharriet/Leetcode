// Last updated: 12/28/2026, 12:08:14 PM
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int totalTank = 0;
        int minTank = Integer.MAX_VALUE;
        int minIndex = 0;

        for (int i = 0; i < n; i++) {
            totalTank += gas[i] - cost[i];
            if (totalTank < minTank) {
                minTank = totalTank;
                minIndex = i;
            }
        }

        return totalTank < 0 ? -1 : (minIndex + 1) % n;
    }
}