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
    List<Integer>ans;
    public List<Integer> postorderTraversal(TreeNode root) {
            ans=new ArrayList<>();
        if(root==null)return ans;
        func(root);
        return ans;
    }
    public void func(TreeNode root){
        if(root==null)return ;
        
        func(root.left);
        func(root.right);
        ans.add(root.val);
    }
}