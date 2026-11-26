package LeetCode.二叉树展开为链表;

import LeetCode.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;


class Solution3 {

    public void flatten(TreeNode root) {
        if(root == null) return;
       Deque<TreeNode> stack = new ArrayDeque<>();
       stack.push(root);
       TreeNode pre = null;
       while (!stack.isEmpty()){
            TreeNode temp = stack.pop();

            if(pre !=null){
                pre.left= null;
                pre.right = temp;
            }

           if (temp.right != null) {
               stack.push(temp.right);
           }

           if (temp.left != null) {
               stack.push(temp.left);
           }
           pre = temp;
       }
    }
}