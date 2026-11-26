package LeetCode.二叉树展开为链表;

import LeetCode.TreeNode;
//链表的顺序与先序的顺序一致
class Solution1 {
    //从上往下每一个节点都进行操作--》将左子树的最右子树作为连接root.right的中间点
    public void flatten(TreeNode root) {
        while(root != null){
            if(root.left == null){
                //该节点的左子树是null，所以不需要操作该节点了，直接去下一个节点
                root = root.right;
            }else {
                //说明有左子树，找到左子树的最右节点
                TreeNode pre = root.left;
                while (pre.right != null){
                    pre = pre.right;
                }

                //找到这个节点 pre，现在让根节点root的right连接这个，让root的left为root的right
                pre.right = root.right;
                root.right = root.left;
                root.left = null;
                root = root.right;
            }
        }
    }
}