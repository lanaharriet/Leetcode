// Last updated: 12/28/2026, 12:03:13 PM
class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        int len1 = s1.length();
        int len2 = s2.length();

        // repeatCount[k] records the cumulative full matches of s2 after k copies of s1
        int[] repeatCount = new int[len2 + 1];
        // nextIndex[k] records the index in s2 we are matching after k copies of s1
        int[] nextIndex = new int[len2 + 1];

        int j = 0;
        int count = 0;

        for (int k = 1; k <= n1; k++) {
            for (int i = 0; i < len1; i++) {
                if (s1.charAt(i) == s2.charAt(j)) {
                    j++;
                    if (j == len2) {
                        j = 0;
                        count++;
                    }
                }
            }

            repeatCount[k] = count;
            nextIndex[k] = j;

            // Check if we have encountered this state (index j in s2) after an earlier copy of s1
            for (int start = 0; start < k; start++) {
                if (nextIndex[start] == j) {
                    // Pattern/cycle detected
                    int cycleS1 = k - start;
                    int cycleS2 = repeatCount[k] - repeatCount[start];

                    int remainingS1 = n1 - start;
                    int numCycles = remainingS1 / cycleS1;
                    int remainder = remainingS1 % cycleS1;

                    int totalS2 = repeatCount[start] + numCycles * cycleS2 + (repeatCount[start + remainder] - repeatCount[start]);

                    return totalS2 / n2;
                }
            }
        }

        return repeatCount[n1] / n2;
    }
}