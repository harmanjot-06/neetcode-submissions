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



    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        
        ArrayList<TreeNode> pTrav = new ArrayList<>();
        ArrayList<TreeNode> qTrav = new ArrayList<>();
        
        TreeNode curr = root;

        while(curr!=p){
            pTrav.add(curr);
            if(p.val < curr.val){
                curr = curr.left;
            }
            else{
                curr = curr.right;
            }
        }
        pTrav.add(curr);

        curr = root;
        while(curr!=q){
            qTrav.add(curr);
            if(q.val < curr.val){
                curr = curr.left;
            }
            else{
                curr = curr.right;
            }
        }
        qTrav.add(curr);

        int i=0; 
        TreeNode comanc = root;

        while(i < pTrav.size() && i<qTrav.size()){
            if(pTrav.get(i)==qTrav.get(i)){
                comanc = pTrav.get(i);
                i++;
            }
            else{
                break;
            }
        }

        return comanc;

    }
}
