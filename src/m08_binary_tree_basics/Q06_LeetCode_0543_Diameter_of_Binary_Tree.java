/*
 * ============================================================
 * [必做] 0543. Diameter of Binary Tree
 * 难度：Easy
 * 链接：https://leetcode.com/problems/diameter-of-binary-tree/
 * 模块：08 二叉树基础
 * 题型标签：后序 · 直径
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：对每个节点求左右子树最大深度，直径 = max(左深 + 右深)，每次重新遍历子树 O(n^2)。
 * 2) 优化：后序遍历一次返回子树深度，同时用「左深 + 右深」更新全局最大直径，避免重复计算。
 * 3) 复杂度：时间 O(n) / 空间 O(h)（递归栈，最坏 O(n)）
 *
 * 不变量：depth(node) 返回以 node 为根的子树高度（边数/节点层数均可，此处按层数）；
 *         全局 best 记录所有节点的 左深 + 右深 最大值。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m08_binary_tree_basics;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q06_LeetCode_0543_Diameter_of_Binary_Tree {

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
        public int diameterOfBinaryTree(TreeNode root) {
            int[] best = {0};
            depth(root, best);
            return best[0];
        }

        // 返回子树高度（节点数），空树为 0
        private int depth(TreeNode node, int[] best) {
            if (node == null) {
                return 0;
            }
            int left = depth(node.left, best);
            int right = depth(node.right, best);
            // 经过当前节点的最长路径（边数）= 左深度 + 右深度
            best[0] = Math.max(best[0], left + right);
            return 1 + Math.max(left, right);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check("示例1 [1,2,3,4,5]", sol.diameterOfBinaryTree(build(new Integer[]{1, 2, 3, 4, 5})), 3);
        check("空树 []", sol.diameterOfBinaryTree(build(new Integer[]{})), 0);
        check("null root", sol.diameterOfBinaryTree(null), 0);
        check("单节点 [1]", sol.diameterOfBinaryTree(build(new Integer[]{1})), 0);
        check("两节点 [1,2]", sol.diameterOfBinaryTree(build(new Integer[]{1, 2})), 1);
        check("左斜树 [1,2,null,3,null,4]", sol.diameterOfBinaryTree(
                build(new Integer[]{1, 2, null, 3, null, 4})), 3);
        // 直径不一定经过根：根 1 只有左子树 2，2 的两个分支分别向下延伸
        // 最长路径 5-3-2-4-7（4 条边）不经过根 1，根到最深叶子仅 3 条边
        check("直径不经过根", sol.diameterOfBinaryTree(
                build(new Integer[]{1, 2, null, 3, 4, 5, 6, 7, 8})), 4);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [1,2,3,4,5]",
                brute.diameterOfBinaryTree(build(new Integer[]{1, 2, 3, 4, 5})), 3);
        check("[暴力] 空树 []", brute.diameterOfBinaryTree(build(new Integer[]{})), 0);
        check("[暴力] null root", brute.diameterOfBinaryTree(null), 0);
        check("[暴力] 单节点 [1]", brute.diameterOfBinaryTree(build(new Integer[]{1})), 0);
        check("[暴力] 两节点 [1,2]", brute.diameterOfBinaryTree(build(new Integer[]{1, 2})), 1);
        check("[暴力] 左斜树 [1,2,null,3,null,4]", brute.diameterOfBinaryTree(
                build(new Integer[]{1, 2, null, 3, null, 4})), 3);
        check("[暴力] 直径不经过根", brute.diameterOfBinaryTree(
                build(new Integer[]{1, 2, null, 3, 4, 5, 6, 7, 8})), 4);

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

    // 暴力解法：枚举每个节点，分别重新求左右子树最大深度，取「左深 + 右深」最大值；时间 O(n²) / 空间 O(h)
    static class BruteForce {
        public int diameterOfBinaryTree(TreeNode root) {
            if (root == null) {
                return 0;
            }
            int through = height(root.left) + height(root.right);
            return Math.max(through,
                    Math.max(diameterOfBinaryTree(root.left), diameterOfBinaryTree(root.right)));
        }

        private int height(TreeNode node) {
            if (node == null) {
                return 0;
            }
            return 1 + Math.max(height(node.left), height(node.right));
        }
    }
}
