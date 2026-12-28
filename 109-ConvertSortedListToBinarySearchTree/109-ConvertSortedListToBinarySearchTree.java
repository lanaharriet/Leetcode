// Last updated: 12/28/2026, 12:09:06 PM
class Solution {
    private ListNode current;

    public TreeNode sortedListToBST(ListNode head) {
        int length = 0;
        ListNode curr = head;
        while (curr != null) {
            length++;
            curr = curr.next;
        }

        this.current = head;
        return buildBST(0, length - 1);
    }

    private TreeNode buildBST(int left, int right) {
        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;

        // Build left subtree
        TreeNode leftChild = buildBST(left, mid - 1);

        // Process current root
        TreeNode root = new TreeNode(this.current.val);
        root.left = leftChild;
        this.current = this.current.next;

        // Build right subtree
        root.right = buildBST(mid + 1, right);

        return root;
    }
}