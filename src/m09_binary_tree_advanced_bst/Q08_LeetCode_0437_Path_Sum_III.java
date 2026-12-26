/*
 * ============================================================
 * [必做] 0437. Path Sum III
 * 难度：Medium
 * 链接：https://leetcode.com/problems/path-sum-iii/
 * 模块：09 二叉树进阶与BST
 * 题型标签：前缀和 · 路径 III
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：以每个节点为起点向下 DFS 累加，统计等于 target 的路径；O(n^2)（链状最坏）。
 * 2) 优化：DFS 时维护「根到当前节点的前缀和」哈希表。任意一段向下的路径和
 *    = curSum - 祖先前缀和，因此统计 map[curSum - target] 的个数即可；回溯时撤销当前前缀。
 * 3) 复杂度：时间 O(n) / 空间 O(h)（哈希表 + 递归栈，最坏 O(n)）
 *
 * 不变量：进入 dfs(node) 前，map 中恰好包含「从根到 node 父亲路径上」各前缀和出现次数；
 *         初始 map{0:1} 表示空前缀，使「从根开始」的路径也能被统计。
 * 坑：路径和可能超出 int 范围，前缀和与 target 比较统一用 long。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class Q08_LeetCode_0437_Path_Sum_III {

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
        public int pathSum(TreeNode root, int targetSum) {
            Map<Long, Integer> prefix = new HashMap<>();
            // 空前缀和为 0，出现 1 次
            prefix.put(0L, 1);
            return dfs(root, 0L, (long) targetSum, prefix);
        }

        private int dfs(TreeNode node, long curSum, long target, Map<Long, Integer> prefix) {
            if (node == null) {
                return 0;
            }
            curSum += node.val;
            // 以当前节点结尾、和为 target 的路径数 = 祖先前缀和为 curSum - target 的个数
            int count = prefix.getOrDefault(curSum - target, 0);
            // 记录当前前缀和，供子孙节点统计
            prefix.put(curSum, prefix.getOrDefault(curSum, 0) + 1);

            count += dfs(node.left, curSum, target, prefix);
            count += dfs(node.right, curSum, target, prefix);

            // 回溯：撤销当前节点的前缀和，保证兄弟子树互不影响
            prefix.put(curSum, prefix.getOrDefault(curSum, 0) - 1);
            return count;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check("示例1 target=8",
                sol.pathSum(build(new Integer[]{10, 5, -3, 3, 2, null, 11, 3, -2, null, 1}), 8), 3);
        check("示例2 target=22",
                sol.pathSum(build(new Integer[]{5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1}), 22), 3);
        check("空树 target=0", sol.pathSum(build(new Integer[]{}), 0), 0);
        check("null root", sol.pathSum(null, 0), 0);
        check("单节点匹配 [1] target=1", sol.pathSum(build(new Integer[]{1}), 1), 1);
        check("单节点不匹配 [1] target=2", sol.pathSum(build(new Integer[]{1}), 2), 0);
        // 向下的简单路径：root、left、right、root-left、root-right，共 5 条（不能左-根-右拐弯）
        check("全零 [0,0,0] target=0 -> 5", sol.pathSum(build(new Integer[]{0, 0, 0}), 0), 5);
        check("负值 [-1,-1] target=-1 -> 2",
                sol.pathSum(build(new Integer[]{-1, -1}), -1), 2);
        // 长路径前缀和超过 int 上限，验证 long 前缀和
        check("大数链 target=2000000000",
                sol.pathSum(build(new Integer[]{1000000000, 1000000000, null, 1000000000,
                        null, 1000000000}), 2000000000), 3);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 target=8",
                brute.pathSum(build(new Integer[]{10, 5, -3, 3, 2, null, 11, 3, -2, null, 1}), 8), 3);
        check("[暴力] 示例2 target=22",
                brute.pathSum(build(new Integer[]{5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1}), 22), 3);
        check("[暴力] 空树 target=0", brute.pathSum(build(new Integer[]{}), 0), 0);
        check("[暴力] null root", brute.pathSum(null, 0), 0);
        check("[暴力] 单节点匹配 [1] target=1", brute.pathSum(build(new Integer[]{1}), 1), 1);
        check("[暴力] 单节点不匹配 [1] target=2", brute.pathSum(build(new Integer[]{1}), 2), 0);
        check("[暴力] 全零 [0,0,0] target=0 -> 5", brute.pathSum(build(new Integer[]{0, 0, 0}), 0), 5);
        check("[暴力] 负值 [-1,-1] target=-1 -> 2",
                brute.pathSum(build(new Integer[]{-1, -1}), -1), 2);
        check("[暴力] 大数链 target=2000000000",
                brute.pathSum(build(new Integer[]{1000000000, 1000000000, null, 1000000000,
                        null, 1000000000}), 2000000000), 3);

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

    // 暴力解法：枚举每个节点作为路径起点，向下 DFS 累加统计和等于 target 的路径数；时间 O(n²) 最坏 / 空间 O(h)
    static class BruteForce {
        public int pathSum(TreeNode root, int targetSum) {
            if (root == null) {
                return 0;
            }
            Deque<TreeNode> queue = new ArrayDeque<>();
            queue.offer(root);
            int count = 0;
            while (!queue.isEmpty()) {
                TreeNode start = queue.poll();
                count += countFrom(start, 0L, targetSum);
                if (start.left != null) {
                    queue.offer(start.left);
                }
                if (start.right != null) {
                    queue.offer(start.right);
                }
            }
            return count;
        }

        private int countFrom(TreeNode node, long sum, long target) {
            if (node == null) {
                return 0;
            }
            sum += node.val;
            int count = (sum == target) ? 1 : 0;
            return count + countFrom(node.left, sum, target)
                    + countFrom(node.right, sum, target);
        }
    }
}
