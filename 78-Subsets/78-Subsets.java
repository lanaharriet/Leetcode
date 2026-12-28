// Last updated: 12/28/2026, 12:10:20 PM
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        int total = 1 << n;
        List<List<Integer>> result = new ArrayList<>(total);

        int[] buffer = new int[n];
        dfs(0, 0, nums, buffer, result);
        return result;
    }

    private void dfs(int index, int len, int[] nums, int[] buffer, List<List<Integer>> result) {
        if (index == nums.length) {
            List<Integer> sub = new ArrayList<>(len);
            for (int i = 0; i < len; i++) {
                sub.add(buffer[i]);
            }
            result.add(sub);
            return;
        }

        // Exclude nums[index]
        dfs(index + 1, len, nums, buffer, result);

        // Include nums[index]
        buffer[len] = nums[index];
        dfs(index + 1, len + 1, nums, buffer, result);
    }
}