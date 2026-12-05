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
    int idx;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        idx=postorder.length-1;
        return func(inorder,postorder,0,postorder.length-1);
    }
    public TreeNode func(int[] inorder, int[] postorder,int left,int right){
        if(left>right)return null;

        int rootval=postorder[idx];
        idx--;
        TreeNode root=new TreeNode(rootval);
        int i=left;

        while(i<=right){
            if(inorder[i]==rootval){
                break;

            }
            i++;
        }
        root.right=func(inorder,postorder,i+1,right);
        root.left=func(inorder,postorder,left,i-1);
        return root;
    }
}