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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> output = new ArrayList<>(); 

        if(root == null){return output;};
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(queue.size() != 0){
            //make an level arraylist for all the elements in the current queue 
            //add all children of those elemnts to queue but dont loop through them
            List<Integer> level = new ArrayList<>();
            int currSize = queue.size();
            for(int i = 0; i < currSize; i++){
                TreeNode n = queue.poll();
                level.add(n.val);
                if(n.left !=null){queue.offer(n.left);};
                if(n.right !=null){queue.offer(n.right);};
            }
            output.add(level);
        }
        return output;

    }
}
