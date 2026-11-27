/*
 * ============================================================
 * [选做] 0173. Binary Search Tree Iterator
 * 难度：Medium
 * 链接：https://leetcode.com/problems/binary-search-tree-iterator/
 * 模块：09 二叉树进阶与BST
 * 题型标签：设计 · BST 迭代器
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
package m09_binary_tree_advanced_bst;

import java.util.*;

public class Q10_LeetCode_0173_Binary_Search_Tree_Iterator {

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
    // 提交到 LeetCode 时，把 BSTIterator 类取出并去掉 static；本地调试保留外层包装。
    static class BSTIterator {
        public BSTIterator(TreeNode root) {
            // TODO: 中序展开或用栈模拟
        }

        public int next() {
            throw new UnsupportedOperationException("TODO");
        }

        public boolean hasNext() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；先跑暴力，再换优化
        // 本地调试示例：按题面构造对象/调用方法
        System.out.println("TODO: add test cases");
    }
}
