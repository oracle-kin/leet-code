/*
 * ============================================================
 * [必做] 0297. Serialize and Deserialize Binary Tree
 * 难度：Hard
 * 链接：https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
 * 模块：18 经典hard
 * 题型标签：设计 · 序列化树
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
package m18_classic_hard;

import java.util.*;

public class Q06_LeetCode_0297_Serialize_and_Deserialize_Binary_Tree {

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
    // 提交到 LeetCode 时，把 Codec 类取出并去掉 static；本地调试保留外层包装。
    static class Codec {
        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            throw new UnsupportedOperationException("TODO");
        }

        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；先跑暴力，再换优化
        // 本地调试示例：按题面构造对象/调用方法
        System.out.println("TODO: add test cases");
    }
}
