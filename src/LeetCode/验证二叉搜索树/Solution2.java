package LeetCode.验证二叉搜索树;

import LeetCode.TreeNode;

class Solution2 {
    private long pre = Long.MAX_VALUE;
    public boolean isValidBST(TreeNode root) {
        if(root == null){
            return true;
        }

        if(!isValidBST(root.left)){
            return false;
        }

        if(root.val <= pre){
            return false;
        }

        pre = root.val;

        return isValidBST(root.right);
    }
}