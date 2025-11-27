
/*
Given the root of a binary tree and an integer targetSum, return true if the tree has a root-to-leaf path such that adding up all the values along the path equals targetSum.

A leaf is a node with no children.

Example 1:

Input: root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
Output: true
Explanation: The root-to-leaf path with the target sum is shown.

Example 2:

Input: root = [1,2,3], targetSum = 5
Output: false
Explanation: There are no root-to-leaf paths with sum = 5.

Example 3:

Input: root = [], targetSum = 0
Output: false
*/
class PathSum {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        if (root.left == null && root.right == null && targetSum - root.val == 0) {
            return true;
        }
        return hasPathSum(root.left, targetSum - root.val) || hasPathSum(root.right, targetSum - root.val);
    }

    public static void main(String[] args) {
        PathSum solution = new PathSum();

        // Example 1: Path sum exists
        TreeNode root1 = new TreeNode(5,
                new TreeNode(4, new TreeNode(11, new TreeNode(7), new TreeNode(2)), null),
                new TreeNode(8, new TreeNode(13), new TreeNode(4, null, new TreeNode(1)))
        );
        int targetSum1 = 22;
        boolean result1 = solution.hasPathSum(root1, targetSum1);
        System.out.println("Does the first tree have a path with the target sum? " + result1);

        // Example 2: Path sum does not exist
        TreeNode root2 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        int targetSum2 = 5;
        boolean result2 = solution.hasPathSum(root2, targetSum2);
        System.out.println("Does the second tree have a path with the target sum? " + result2);
    }
}
