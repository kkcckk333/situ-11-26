package LeetCode.二叉搜索树第k小元素;

import LeetCode.TreeNode;

class Solution {
    int res , k;
    public int kthSmallest(TreeNode root, int k) {
        this.k = k;
        dfs(root);
        return res;
        
    }

    private void dfs(TreeNode node){
        if(node == null) return ;
        dfs(node.left);
        if(k ==0 )return;
        if(--k ==0){
            res = node.val;
            return;
        }
        dfs(node.right);
    }
}