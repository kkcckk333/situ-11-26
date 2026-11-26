package LeetCode.二叉树的右视图;

import LeetCode.TreeNode;

import java.util.ArrayList;
import java.util.List;
//BFS广度遍历二叉树
class Solution1 {
    public List<Integer> rightSideView(TreeNode root) {
        if(root == null){
            return List.of();
        }
        List<Integer> ans = new ArrayList<>();
//       List<TreeNode> cur = Stream.of(root).toList();
        List<TreeNode> cur = List.of(root);
        //while循环负责每层
        while (!cur.isEmpty()) {
            ans.add(cur.getLast().val);
            ArrayList<TreeNode> nxt = new ArrayList<>();
            //for循环需要每层里面的每个节点
            for (TreeNode node : cur) {
                if(node.left != null) nxt.add(node.left);
                if(node.right != null) nxt.add(node.right);
            }
            cur = nxt;
        }

        return ans;
    }
}