package LeetCode.二叉树的直径;

import LeetCode.TreeNode;

class Solution1 {
    private int ans;
    public int diameterOfBinaryTree(TreeNode root) {
        dfs(root);
        return ans;
    }
    private int dfs(TreeNode node){
        if(node == null){
            return 0;
        }

        int lLen = dfs(node.left);
        int rLen = dfs(node.right);
        ans = Math.max(ans,lLen+rLen);
        return Math.max(lLen,rLen)+1;

    }
}