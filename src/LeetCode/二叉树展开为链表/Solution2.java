package LeetCode.二叉树展开为链表;

import LeetCode.TreeNode;

import java.util.ArrayDeque;
import java.util.Deque;
/**
 * 将二叉树展开为单链表（先序遍历顺序：根 → 左 → 右）
 *
 * 核心思路：
 *   利用栈模拟「右 → 左 → 根」的逆序遍历，
 *   从后往前把节点一个个接到链表头部，
 *   这样每接一个，链表就自动是正确顺序，无需回头修改。
 *
 * 时间复杂度：O(n)  每个节点入栈、出栈各一次
 * 空间复杂度：O(n)  栈最多存放一条路径上的节点
 */
class Solution2 {
    public void flatten(TreeNode root) {
        // toVisit：栈，，记录路过但还没处理完的节点
        Deque<TreeNode> toVisit = new ArrayDeque<>();

        // cur：当前指针，代表"手里正拿着的节点"，负责探路和判断
        TreeNode cur = root;

        // pre：前驱指针，代表"已经串好的那截链表的头"
        //      初始为 null，因为链表尾部没有下一个节点
        TreeNode pre = null;

        // 【外层循环】只要"手里有任务"(cur != null) 或 "栈里还有存货"(!toVisit.isEmpty())，就继续干活
        //   cur != null          → 还有节点要往深处探索
        //   !toVisit.isEmpty()   → 手里没节点了，但栈里还留着待处理的节点，需要往回退
        while (cur != null || !toVisit.isEmpty()) {

            // 【第一步：探路】顺着右子树一路向下，把沿途节点全部压栈，直到走到尽头(cur == null)
            while (cur != null) {
                toVisit.push(cur);
                cur = cur.right;
            }

            // 【第二步：回头】走到尽头了，看一眼栈顶节点（即当前这条路径上最后一个未处理的节点）
            //   用 peek() 而不是 pop()：因为还没确认它的左子树处理完没，
            // 没出来左子树就用先去操作左子树的即else的操作，所以不能直接pop
            cur = toVisit.peek();

            // 【第三步：判断左子树状态】
            //   cur.left == null  → 没有左孩子，左子树天然"已完成"
            //   cur.left == pre   → 左孩子刚好是上一个处理完的节点，说明左子树刚刚处理完毕
            //   两种情况都意味着：轮到处理当前节点了
            if (cur.left == null || cur.left == pre) {
                toVisit.pop();
                //该节点 右连接 已处理的，左为null（因为左不是null就是pre）
                cur.right = pre;
                cur.left = null;


                pre = cur;           // 更新 pre：当前节点成为新的"链表头"，等待下一个节点来接
                cur = null;          // 从 cur = toVisit.peek();拿到的节点已经完全处理了，
                // 所以下次循环中，直接从栈里查看下一个操作的节点就行,不需要再重复
                // while (cur != null) {
                //                toVisit.push(cur);
                //                cur = cur.right;
                //            }进行找右子树了


            } else {
                //说明左子树未处理，迭代进入左子树进行新循环
                cur = cur.left;
            }
        }
    }
}