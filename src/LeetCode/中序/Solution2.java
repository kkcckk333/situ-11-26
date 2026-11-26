package LeetCode.中序;

import LeetCode.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Solution2 {
    public List<Integer> inorederTraversal(TreeNode node){
        List<Integer> result = new ArrayList<Integer>();
        Deque<TreeNode> stk = new ArrayDeque<TreeNode>();

        while (node != null || !stk.isEmpty()) {
            while (node != null){
                stk.push(node);
                node = node.left;
            }
            node = stk.pop();
            result.add(node.val);
            node = node.right;
        }
        return result;

    }
}
