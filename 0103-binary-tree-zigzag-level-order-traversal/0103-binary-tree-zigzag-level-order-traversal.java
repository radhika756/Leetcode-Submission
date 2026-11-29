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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        Queue <TreeNode> q=new LinkedList<>();
        int level=0;
        if(root==null) return ans;
        q.offer(root);
        while(!q.isEmpty()){
            List<Integer> curr=new ArrayList<>();
            int s=q.size();
            while(s--!=0){
                TreeNode t=q.poll();
                curr.add(t.val);

                if(t.left!=null) q.offer(t.left);
                 if(t.right!=null) q.offer(t.right);
            }
            ans.add(curr);
            if(level%2!=0) Collections.reverse(curr);
            level++;
        }
        return ans;
    }
}