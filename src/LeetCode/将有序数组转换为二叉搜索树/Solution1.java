package LeetCode.将有序数组转换为二叉搜索树;

import LeetCode.TreeNode;

public class Solution1 {
    public TreeNode sortedArrayToBST(int[] nums) {
        return dfs(nums,0,nums.length);
    }

    private TreeNode dfs(int[] nums,int lo, int hi){
        if(lo>hi){
            return null;
        }

        int mid = lo + (hi-lo)/2;

        TreeNode treeNode = new TreeNode(nums[mid]);

        treeNode.left = dfs(nums,lo,mid-1);
        treeNode.right = dfs(nums,mid+1,hi);

        return  treeNode;
    }
}
