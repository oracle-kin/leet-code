/*
 * ============================================================
 * [必做] 0104. Maximum Depth of Binary Tree
 * 难度：Easy
 * 链接：https://leetcode.com/problems/maximum-depth-of-binary-tree/
 * 模块：08 二叉树基础
 * 题型标签：递归 · 最大深度
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：DFS 遍历整棵树，维护当前深度并记录最大值。
 * 2) 优化：后序递归，当前子树深度 = 1 + max(左深度, 右深度)，一遍遍历直接返回。
 * 3) 复杂度：时间 O(n) / 空间 O(h)（递归栈，最坏 O(n)）
 *
 * 不变量：dfs(node) 返回以 node 为根的子树最大深度，空树深度为 0。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m08_binary_tree_basics;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q03_LeetCode_0104_Maximum_Depth_of_Binary_Tree {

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
        public int maxDepth(TreeNode root) {
            if (root == null) {
                return 0;
            }
            // 后序取左右子树较大深度，再加当前层
            return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check("示例1 [3,9,20,null,null,15,7]",
                sol.maxDepth(build(new Integer[]{3, 9, 20, null, null, 15, 7})), 3);
        check("空树 []", sol.maxDepth(build(new Integer[]{})), 0);
        check("null root", sol.maxDepth(null), 0);
        check("单节点 [1]", sol.maxDepth(build(new Integer[]{1})), 1);
        check("右斜树 [1,null,2,null,3]", sol.maxDepth(build(new Integer[]{1, null, 2, null, 3})), 3);
        check("左斜树 [1,2,null,3]", sol.maxDepth(build(new Integer[]{1, 2, null, 3})), 3);
        check("负值 [1,-2,-3,4]", sol.maxDepth(build(new Integer[]{1, -2, -3, 4})), 3);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [3,9,20,null,null,15,7]",
                brute.maxDepth(build(new Integer[]{3, 9, 20, null, null, 15, 7})), 3);
        check("[暴力] 空树 []", brute.maxDepth(build(new Integer[]{})), 0);
        check("[暴力] null root", brute.maxDepth(null), 0);
        check("[暴力] 单节点 [1]", brute.maxDepth(build(new Integer[]{1})), 1);
        check("[暴力] 右斜树 [1,null,2,null,3]",
                brute.maxDepth(build(new Integer[]{1, null, 2, null, 3})), 3);
        check("[暴力] 左斜树 [1,2,null,3]", brute.maxDepth(build(new Integer[]{1, 2, null, 3})), 3);
        check("[暴力] 负值 [1,-2,-3,4]", brute.maxDepth(build(new Integer[]{1, -2, -3, 4})), 3);

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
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

    // 暴力解法：DFS 遍历整棵树，维护当前深度并记录最大值；时间 O(n) / 空间 O(h)
    static class BruteForce {
        public int maxDepth(TreeNode root) {
            int[] max = {0};
            dfs(root, 1, max);
            return max[0];
        }

        private void dfs(TreeNode node, int depth, int[] max) {
            if (node == null) {
                return;
            }
            max[0] = Math.max(max[0], depth);
            dfs(node.left, depth + 1, max);
            dfs(node.right, depth + 1, max);
        }
    }
}
