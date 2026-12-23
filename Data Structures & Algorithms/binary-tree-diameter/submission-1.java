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
    public int diameterOfBinaryTree(TreeNode root) {
        //input: root treenode
        
        if(root == null){return 0;}
        //output: int diameter: longest path between two connected nodes
        

        int ans[] = {0};
        dfs(root, ans);
        return ans[0];
        

    }

    public int dfs(TreeNode root, int[] ans){
        //return max length
        if(root == null){return 0;}
        int leftDepth = dfs(root.left, ans);
        int rightDepth = dfs(root.right, ans);
        if(leftDepth + rightDepth > ans[0]){ans[0] = leftDepth + rightDepth;}
        return 1+ Math.max(dfs(root.left ,ans), dfs(root.right, ans));
    }
}
