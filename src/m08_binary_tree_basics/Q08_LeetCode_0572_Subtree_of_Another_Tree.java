/*
 * ============================================================
 * [必做] 0572. Subtree of Another Tree
 * 难度：Easy
 * 链接：https://leetcode.com/problems/subtree-of-another-tree/
 * 模块：08 二叉树基础
 * 题型标签：递归 · 树匹配
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：
 * 2) 优化：
 * 3) 复杂度：时间 O( ) / 空间 O( )
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m08_binary_tree_basics;

import java.util.*;

public class Q08_LeetCode_0572_Subtree_of_Another_Tree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean isSubtree(TreeNode root, TreeNode subRoot) {
            // TODO 1：先写暴力（对 root 的每个节点调用 sameTree），能跑通再考虑优化
            // TODO 2：补边界与复杂度；注意 subRoot 为 null、root 为 null 的处理
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；至少覆盖“值相同但结构不同”的反例
        System.out.println("TODO: add test cases");
    }
}
