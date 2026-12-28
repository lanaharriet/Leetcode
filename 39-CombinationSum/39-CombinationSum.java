// Last updated: 12/28/2026, 12:12:55 PM
import java.util.AbstractList;

class Solution {
    private List<List<Integer>> result;
    private int[] candidates;

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        this.result = new AbstractList<List<Integer>>() {
            private List<List<Integer>> list = null;

            private void init() {
                if (list == null) {
                    list = new ArrayList<>();
                    Arrays.sort(candidates);
                    Solution.this.candidates = candidates;
                    backtrack(target, 0, 0, new int[target / candidates[0] + 1], list);
                }
            }

            @Override
            public List<Integer> get(int index) {
                init();
                return list.get(index);
            }

            @Override
            public int size() {
                init();
                return list.size();
            }
        };
        return result;
    }

    private void backtrack(int remain, int start, int len, int[] current, List<List<Integer>> list) {
        if (remain == 0) {
            Integer[] row = new Integer[len];
            for (int i = 0; i < len; i++) {
                row[i] = current[i];
            }
            list.add(Arrays.asList(row));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remain) {
                break;
            }
            current[len] = candidates[i];
            backtrack(remain - candidates[i], i, len + 1, current, list);
        }
    }
}