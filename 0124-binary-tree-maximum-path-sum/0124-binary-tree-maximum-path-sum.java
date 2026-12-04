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
    int ans;
    public int maxPathSum(TreeNode root) {
        
        ans=Integer.MIN_VALUE;
        func(root);
        return ans;
    }
    public int func(TreeNode root){
        if(root==null)return 0;
        int left=Math.max(0,func(root.left));
        int right=Math.max(0,func(root.right));

        ans=Math.max(ans,root.val+left+right);

        return root.val+Math.max(left,right);
    }
}