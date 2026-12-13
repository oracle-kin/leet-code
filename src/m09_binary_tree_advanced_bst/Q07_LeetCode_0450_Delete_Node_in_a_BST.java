/*
 * ============================================================
 * [必做] 0450. Delete Node in a BST
 * 难度：Medium
 * 链接：https://leetcode.com/problems/delete-node-in-a-bst/
 * 模块：09 二叉树进阶与BST
 * 题型标签：BST · 删除 · 后继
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

public class Q07_LeetCode_0450_Delete_Node_in_a_BST {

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
        public TreeNode deleteNode(TreeNode root, int key) {
            // TODO 1：先分三种情况：叶子、只有一个孩子、两个孩子（用右子树最小节点/左子树最大节点替换）
            // TODO 2：补边界与复杂度；注意 BST 性质在删除后仍要成立
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；删除后用中序遍历验证仍是 BST
        System.out.println("TODO: add test cases");
    }
}
