package LeetCode.反转二叉树;

import LeetCode.TreeNode;

import java.util.ArrayDeque;
import java.util.Queue;

public class Solution2 {
    public TreeNode invertTree(TreeNode root){
        if(root == null){
            return null;
        }
        Queue<TreeNode> queue  = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode cur = queue.poll();
            TreeNode tmp = cur.left;
            cur.left = cur.right;
            cur.right = tmp;
            if(cur.left !=null) {
                queue.offer(cur.left);
            }
            if(cur.right !=null) {
                queue.offer(cur.right);
            }

        }
        return root;
    }
}
