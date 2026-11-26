package LeetCode.中序;

import LeetCode.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class Solution1 {
    public List<Integer> inorderTraversal(TreeNode node){
        ArrayList<Integer> integers = new ArrayList<>();
        dfs(node,integers);
        return integers;
    }
    private  void dfs(TreeNode node, List<Integer> integers){
        if(node == null){
            return;
        }

        dfs(node.left,integers);
        integers.add(node.val);
        dfs(node.right,integers);
    }

}
