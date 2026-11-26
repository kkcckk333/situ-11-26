package LeetCode.反转二叉树;

import LeetCode.TreeNode;

public class Solution1 {
    public TreeNode invertTree(TreeNode root){

        if(root == null){
            return null;
        }
        TreeNode tmp = root.left;
        root.left =root.right;
        root.right = tmp;
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }
}
