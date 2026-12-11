/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1);
        return dfs(root, 0L, (long) targetSum, prefixCount);
    }
    private int dfs(TreeNode node, long currSum, long target, Map<Long, Integer> prefixCount) {
        if (node == null) {
            return 0;
        }
        currSum += node.val;
        long needed = currSum - target;
        int pathsEndingHere = prefixCount.getOrDefault(needed, 0);
        prefixCount.put(currSum, prefixCount.getOrDefault(currSum, 0) + 1);
        pathsEndingHere += dfs(node.left, currSum, target, prefixCount);
        pathsEndingHere += dfs(node.right, currSum, target, prefixCount);
        int updatedCount = prefixCount.get(currSum) - 1;
        if (updatedCount == 0) {
            prefixCount.remove(currSum);
        } else {
            prefixCount.put(currSum, updatedCount);
        }
        return pathsEndingHere;
    }
}