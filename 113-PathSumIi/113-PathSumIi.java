// Last updated: 12/28/2026, 12:08:53 PM
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        int[] path = new int[5000];
        findPaths(root, targetSum, path, 0, result);
        return result;
    }

    private void findPaths(TreeNode node, int target, int[] path, int len, List<List<Integer>> result) {
        path[len++] = node.val;
        target -= node.val;

        if (node.left == null && node.right == null) {
            if (target == 0) {
                List<Integer> validPath = new ArrayList<>(len);
                for (int i = 0; i < len; i++) {
                    validPath.add(path[i]);
                }
                result.add(validPath);
            }
            return;
        }

        if (node.left != null) {
            findPaths(node.left, target, path, len, result);
        }
        if (node.right != null) {
            findPaths(node.right, target, path, len, result);
        }
    }
}