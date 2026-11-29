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
    public void solve(TreeNode root,String s, List<String> list){
        if(root==null) return;
        if(s.equals("")) s=s+root.val;
        else s=s+"->"+root.val;
        while(root.left ==null && root.right==null){
           list.add(s); 
           return ;
        }
        solve(root.left,s,list);
        solve(root.right,s,list);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> list=new ArrayList<>();
        solve(root,"",list);
        return list;
        }
}