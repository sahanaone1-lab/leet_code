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
    public int minValue(TreeNode root){
        if(root.left == null) return root.val;
        return minValue(root.left);
    }
    public TreeNode deleteNode(TreeNode root, int num) {
         if(root == null) return null;
         if(root.val<num){
            root.right =deleteNode(root.right,num);
         }
         else if(root.val>num) root.left = deleteNode(root.left,num);
        else{
            if(root.left == null){
                return root.right;
            }
            else if(root.right == null){
                return root.left;
            }
            else{
                int min = minValue(root.right);
                root.val = min;
                root.right =deleteNode(root.right,min);
            }
        }
        return root;
    }
}