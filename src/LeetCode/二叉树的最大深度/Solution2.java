package LeetCode.二叉树的最大深度;

import LeetCode.TreeNode;

import java.util.ArrayDeque;

public class Solution2 {
    public int maxDepth(TreeNode root){
        if (root == null) { // 先拦截空树！
            return 0;
        }
        ArrayDeque<TreeNode>  queue= new ArrayDeque<>();
        int res = 0;
        queue.offer(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode cur = queue.poll();
                if(cur.left !=null) queue.offer(cur.left);
                if(cur.right !=null) queue.offer(cur.right);
            }
            res++;
        }
        return res;
    }
}
