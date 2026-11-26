package LeetCode.验证二叉搜索树;

import LeetCode.TreeNode;

class Solution3 {
    public boolean isValidBST(TreeNode root) {
        return  dfs(root)[1] != Long.MAX_VALUE;

    }
    private long[] dfs(TreeNode node){
        if(node == null){
            return new long[]{Long.MAX_VALUE,Long.MIN_VALUE};
        }

        long[] left = dfs(node.left);
        long[] right = dfs(node.right);

        long x = node.val;

        if(x<= left[1] || x>=right[0]){
            return new long[]{Long.MIN_VALUE,Long.MAX_VALUE};
        }

        return new long[] { Math.min(left[0],x),Math.max(x,right[1])};
    }
}