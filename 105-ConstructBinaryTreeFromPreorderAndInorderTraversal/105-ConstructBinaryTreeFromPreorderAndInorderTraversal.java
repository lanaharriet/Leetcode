// Last updated: 12/28/2026, 12:09:22 PM
class Solution {
    private int preIndex = 0;
    private int inIndex = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return build(preorder, inorder, Integer.MIN_VALUE - 1);
    }

    private TreeNode build(int[] preorder, int[] inorder, int stop) {
        if (preIndex >= preorder.length) {
            return null;
        }
        if (inorder[inIndex] == stop) {
            inIndex++;
            return null;
        }

        TreeNode root = new TreeNode(preorder[preIndex++]);
        root.left = build(preorder, inorder, root.val);
        root.right = build(preorder, inorder, stop);

        return root;
    }
}