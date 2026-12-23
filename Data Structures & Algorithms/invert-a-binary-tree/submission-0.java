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
    public TreeNode invertTree(TreeNode root) {
        if(root == null){return null;}

        //dfs appraoch
        //input: TreeNode root

        //[1,2,3,4,5,6,7]
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // [1,3,2,6,7,4,5]
        invertTree(root.left);
        invertTree(root.right);

        return root;


        //output: root 

    }
}
