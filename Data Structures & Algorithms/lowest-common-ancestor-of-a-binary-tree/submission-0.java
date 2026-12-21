/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {

    TreeNode ans = null;

    public int ca(TreeNode root, TreeNode p, TreeNode q){
        
        if(root == null){
            return 2;
        }

        // System.out.println("reached " + root.val);

        // 0 -> ca = true
        // 1 -> ca = false, p/q present
        // 2-> ca = false; p/q absent

        int leftca = ca(root.left, p, q);
        int rightca = ca(root.right, p, q);

        if(root.val == 5){
            System.out.println("leftca " + leftca + " rightca " + rightca);
        }

        if(leftca == 0){
            if(ans==null){
                System.out.println("reached " + root.val);
                ans = root.left;
            }
            return 0;
        }

        if(rightca == 0){
            if(ans==null){
                System.out.println("reached " + root.val);
                ans = root.right;
            }
            return 0;
        }

        if(leftca == 1 && rightca == 1){
            if(ans==null){
                System.out.println("reached " + root.val);
                ans = root;
            }
            return 0;
        }

        if(leftca==1 && rightca==2){
            if(root.val == p.val || root.val == q.val){
                if(ans==null){
                System.out.println("reached " + root.val);
                ans = root;
                }
                return 0;
            }
            return 1;
        }
        if(leftca==2 && rightca==1){
            if(root.val == p.val || root.val == q.val){
                if(ans==null){
                System.out.println("reached " + root.val);
                ans = root;
                }
                return 0;
            }
            return 1;
        }

        if(leftca==2 && rightca==2){
            if(root.val == p.val || root.val == q.val){
                return 1;
            }
            return 2;
        }
        
        return 2;

    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        
        ca(root, p, q);
        return ans;

    }
}