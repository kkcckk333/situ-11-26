package LeetCode.验证二叉搜索树;

import LeetCode.TreeNode;

class Solution1 {
    public boolean isValidBST(TreeNode root) {

        return isValidBST(root,Long.MIN_VALUE,Long.MAX_VALUE);
        
    }

    private boolean  isValidBST(TreeNode node, long left ,long right){
        if(node ==null){
            return true;
        }
        long x = node.val;

        return left < x && x<right
                && isValidBST(node.left,left,x)
                && isValidBST(node.right,x,right);
    }
}