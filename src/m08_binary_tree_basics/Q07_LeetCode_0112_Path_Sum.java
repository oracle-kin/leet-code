/*
 * ============================================================
 * [必做] 0112. Path Sum
 * 难度：Easy
 * 链接：https://leetcode.com/problems/path-sum/
 * 模块：08 二叉树基础
 * 题型标签：递归 · 路径和
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：DFS 枚举根到每个叶子的路径并求和。
 * 2) 优化：递归时把 targetSum 减去当前节点值；只剩「根到叶子」的路径，必须走到叶子才判断。
 * 3) 复杂度：时间 O(n) / 空间 O(h)（递归栈，最坏 O(n)）
 *
 * 不变量：进入 hasPathSum(node, target) 时，target 表示从 node 到某个叶子的路径还需凑出的和。
 * 坑：不能把「中途和等于 target」当作答案；且 target 与节点值都可能为负数，不能提前剪枝。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m08_binary_tree_basics;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q07_LeetCode_0112_Path_Sum {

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
        public boolean hasPathSum(TreeNode root, int targetSum) {
            if (root == null) {
                return false;
            }
            // 到达叶子：判断剩余目标是否恰好等于叶子值
            if (root.left == null && root.right == null) {
                return root.val == targetSum;
            }
            // 非叶子：把当前值从目标中扣除，继续尝试左右子树
            int remain = targetSum - root.val;
            return hasPathSum(root.left, remain) || hasPathSum(root.right, remain);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        Integer[] example = {5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1};
        check("示例1 target=22", sol.hasPathSum(build(example), 22), true);
        check("示例2 target=5 中途相等但非叶子", sol.hasPathSum(build(example), 5), false);
        check("空树 target=0", sol.hasPathSum(build(new Integer[]{}), 0), false);
        check("null root", sol.hasPathSum(null, 0), false);
        check("单节点 [1] target=1", sol.hasPathSum(build(new Integer[]{1}), 1), true);
        check("单节点 [1] target=0", sol.hasPathSum(build(new Integer[]{1}), 0), false);
        check("负值 [-2,null,-3] target=-5", sol.hasPathSum(build(new Integer[]{-2, null, -3}), -5), true);
        check("非叶子终点 [1,2] target=1", sol.hasPathSum(build(new Integer[]{1, 2}), 1), false);
        check("非叶子终点 [1,2] target=3", sol.hasPathSum(build(new Integer[]{1, 2}), 3), true);
        check("和为 0 的路径 [1,-1] target=0", sol.hasPathSum(build(new Integer[]{1, -1}), 0), true);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        Integer[] bruteExample = {5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1};
        check("[暴力] 示例1 target=22", brute.hasPathSum(build(bruteExample), 22), true);
        check("[暴力] 示例2 target=5 中途相等但非叶子", brute.hasPathSum(build(bruteExample), 5), false);
        check("[暴力] 空树 target=0", brute.hasPathSum(build(new Integer[]{}), 0), false);
        check("[暴力] null root", brute.hasPathSum(null, 0), false);
        check("[暴力] 单节点 [1] target=1", brute.hasPathSum(build(new Integer[]{1}), 1), true);
        check("[暴力] 单节点 [1] target=0", brute.hasPathSum(build(new Integer[]{1}), 0), false);
        check("[暴力] 负值 [-2,null,-3] target=-5",
                brute.hasPathSum(build(new Integer[]{-2, null, -3}), -5), true);
        check("[暴力] 非叶子终点 [1,2] target=1", brute.hasPathSum(build(new Integer[]{1, 2}), 1), false);
        check("[暴力] 非叶子终点 [1,2] target=3", brute.hasPathSum(build(new Integer[]{1, 2}), 3), true);
        check("[暴力] 和为 0 的路径 [1,-1] target=0",
                brute.hasPathSum(build(new Integer[]{1, -1}), 0), true);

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

    // 暴力解法：DFS 枚举每条根到叶子的路径，沿途累加路径和，到叶子时与目标和比较；时间 O(n) / 空间 O(h)
    static class BruteForce {
        public boolean hasPathSum(TreeNode root, int targetSum) {
            return dfs(root, 0L, targetSum);
        }

        private boolean dfs(TreeNode node, long sum, long target) {
            if (node == null) {
                return false;
            }
            sum += node.val;
            if (node.left == null && node.right == null) {
                return sum == target;
            }
            return dfs(node.left, sum, target) || dfs(node.right, sum, target);
        }
    }
}
