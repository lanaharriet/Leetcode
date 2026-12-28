// Last updated: 12/28/2026, 12:12:51 PM
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        int[] count = new int[51];
        for (int c : candidates) {
            if (c <= target) {
                count[c]++;
            }
        }

        int[] unique = new int[51];
        int size = 0;
        for (int i = 1; i <= 50; i++) {
            if (count[i] > 0) {
                unique[size++] = i;
            }
        }

        int[] buffer = new int[target + 1];
        backtrack(unique, count, size, 0, target, buffer, 0, result);
        return result;
    }

    private void backtrack(int[] unique, int[] count, int size, int index, int remain, int[] buffer, int len, List<List<Integer>> result) {
        if (remain == 0) {
            List<Integer> comb = new ArrayList<>(len);
            for (int i = 0; i < len; i++) {
                comb.add(buffer[i]);
            }
            result.add(comb);
            return;
        }

        for (int i = index; i < size; i++) {
            int val = unique[i];
            if (val > remain) {
                break;
            }

            int available = Math.min(count[val], remain / val);
            for (int k = 1; k <= available; k++) {
                buffer[len + k - 1] = val;
                backtrack(unique, count, size, i + 1, remain - k * val, buffer, len + k, result);
            }
        }
    }
}