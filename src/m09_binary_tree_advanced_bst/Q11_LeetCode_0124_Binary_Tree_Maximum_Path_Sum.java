/*
 * ============================================================
 * [选做] 0124. Binary Tree Maximum Path Sum
 * 难度：Hard
 * 链接：https://leetcode.com/problems/binary-tree-maximum-path-sum/
 * 模块：09 二叉树进阶与BST
 * 题型标签：后序 · 最大路径和
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举任意两个节点作为路径端点，用 LCA 求路径和；O(n^2) 以上。
 * 2) 优化：后序递归。每个节点 dfs 返回「以该节点为端点向下延伸的最大贡献」，
 *    负数贡献直接丢弃（与 0 取 max）；路径可在当前节点「拐弯」，
 *    用 val + 左贡献 + 右贡献 更新全局最大值。
 * 3) 复杂度：时间 O(n) / 空间 O(h)（递归栈，最坏 O(n)）
 *
 * 不变量：dfs(node) 的返回值是「从 node 出发向下的单侧最大路径和」，可能为负；
 *         全局 best 初始化为 Integer.MIN_VALUE，兼容整棵树全为负、单节点为负的场景。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q11_LeetCode_0124_Binary_Tree_Maximum_Path_Sum {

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
        public int maxPathSum(TreeNode root) {
            // 关键：初始化为 Integer.MIN_VALUE，而不是 0，才能正确处理全负树
            int[] best = {Integer.MIN_VALUE};
            gain(root, best);
            return best[0];
        }

        // 返回以 node 为起点向下延伸的最大路径和（至少包含 node 自身）
        private int gain(TreeNode node, int[] best) {
            if (node == null) {
                return 0;
            }
            // 负贡献不如不选，剪枝成 0
            int left = Math.max(0, gain(node.left, best));
            int right = Math.max(0, gain(node.right, best));
            // 路径在 node 处拐弯：左贡献 + node + 右贡献
            best[0] = Math.max(best[0], node.val + left + right);
            // 向上只能选一侧（或都不选）
            return node.val + Math.max(left, right);
        }
    }

    private static TreeNode build(Integer[] vals) {
        if (vals == null || vals.length == 0 || vals[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(vals[0]);
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty() && i < vals.length) {
            TreeNode cur = queue.poll();
            if (i < vals.length && vals[i] != null) {
                cur.left = new TreeNode(vals[i]);
                queue.offer(cur.left);
            }
            i++;
            if (i < vals.length && vals[i] != null) {
                cur.right = new TreeNode(vals[i]);
                queue.offer(cur.right);
            }
            i++;
        }
        return root;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, Object actual, Object expected) {
        boolean ok = (actual == null) ? (expected == null) : actual.equals(expected);
        if (ok) {
            passed++;
            System.out.println("[PASS] " + name + " -> " + actual);
        } else {
            failed++;
            System.out.println("[FAIL] " + name + " -> actual=" + actual + ", expected=" + expected);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check("示例1 [1,2,3] -> 6", sol.maxPathSum(build(new Integer[]{1, 2, 3})), 6);
        check("示例2 [-10,9,20,null,null,15,7] -> 42",
                sol.maxPathSum(build(new Integer[]{-10, 9, 20, null, null, 15, 7})), 42);
        check("单负节点 [-3] -> -3", sol.maxPathSum(build(new Integer[]{-3})), -3);
        check("单节点 [0] -> 0", sol.maxPathSum(build(new Integer[]{0})), 0);
        check("两负节点 [-2,-1] -> -1", sol.maxPathSum(build(new Integer[]{-2, -1})), -1);
        check("三负节点 [-3,-2,-1] -> -1", sol.maxPathSum(build(new Integer[]{-3, -2, -1})), -1);
        check("全负树 [-10,-20,-30,-40] -> -10",
                sol.maxPathSum(build(new Integer[]{-10, -20, -30, -40})), -10);
        check("根负孩子正 [2,-1] -> 2", sol.maxPathSum(build(new Integer[]{2, -1})), 2);
        check("根负右孩子正 [1,-2,3] -> 4",
                sol.maxPathSum(build(new Integer[]{1, -2, 3})), 4);
        check("正根负孩子 [5,-2,-3] -> 5",
                sol.maxPathSum(build(new Integer[]{5, -2, -3})), 5);
        // 路径在内部拐弯：5 + 4 + 8 + 11 + 7? 构造链验证单支被丢弃
        check("两侧正贡献 [1,2,3,4] -> 10",
                sol.maxPathSum(build(new Integer[]{1, 2, 3, 4})), 10);
        check("null root（防御性）", sol.maxPathSum(null), Integer.MIN_VALUE);

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
    }
}
