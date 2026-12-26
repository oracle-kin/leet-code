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
 * 1) 暴力：枚举 root 的每个节点作为子树起点，逐一与 subRoot 做同构比较；O(m*n)。
 * 2) 优化：同构比较本身剪枝（根值不等立即返回）；用 DFS 在 root 中寻找与 subRoot 相同的子树。
 *    （如需最坏 O(m+n) 可做序列化 + KMP，但面试常考递归写法，最坏 O(m*n)、多数场景近似 O(m+n)。）
 * 3) 复杂度：时间最坏 O(m*n) / 空间 O(max(h_root, h_sub))
 *
 * 不变量：isSameTree(a, b) 要求结构与值完全一致（不能只比较值）；
 *         isSubtree 对 root 的每个节点尝试匹配 subRoot。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m08_binary_tree_basics;

import java.util.ArrayDeque;
import java.util.Deque;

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

    public static void main(String[] args) {
        Solution sol = new Solution();
        check("示例1 是子树",
                sol.isSubtree(build(new Integer[]{3, 4, 5, 1, 2}), build(new Integer[]{4, 1, 2})), true);
        check("示例2 多出节点不是子树",
                sol.isSubtree(build(new Integer[]{3, 4, 5, 1, 2, null, null, null, null, 2}),
                        build(new Integer[]{4, 1, 2})), false);
        check("值同结构异 [1,2,3] vs [1,2,null]",
                sol.isSubtree(build(new Integer[]{1, 2, 3}), build(new Integer[]{1, 2, null})), false);
        check("单节点相同 [1] vs [1]",
                sol.isSubtree(build(new Integer[]{1}), build(new Integer[]{1})), true);
        check("空 root vs [1]", sol.isSubtree(null, build(new Integer[]{1})), false);
        check("root vs null subRoot", sol.isSubtree(build(new Integer[]{1}), null), true);
        check("相同整棵树 [1,2,3] vs [1,2,3]",
                sol.isSubtree(build(new Integer[]{1, 2, 3}), build(new Integer[]{1, 2, 3})), true);
        check("负值 [1,-2,3] vs [-2]",
                sol.isSubtree(build(new Integer[]{1, -2, 3}), build(new Integer[]{-2})), true);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 是子树",
                brute.isSubtree(build(new Integer[]{3, 4, 5, 1, 2}), build(new Integer[]{4, 1, 2})), true);
        check("[暴力] 示例2 多出节点不是子树",
                brute.isSubtree(build(new Integer[]{3, 4, 5, 1, 2, null, null, null, null, 2}),
                        build(new Integer[]{4, 1, 2})), false);
        check("[暴力] 值同结构异 [1,2,3] vs [1,2,null]",
                brute.isSubtree(build(new Integer[]{1, 2, 3}), build(new Integer[]{1, 2, null})), false);
        check("[暴力] 单节点相同 [1] vs [1]",
                brute.isSubtree(build(new Integer[]{1}), build(new Integer[]{1})), true);
        check("[暴力] 空 root vs [1]", brute.isSubtree(null, build(new Integer[]{1})), false);
        check("[暴力] root vs null subRoot", brute.isSubtree(build(new Integer[]{1}), null), true);
        check("[暴力] 相同整棵树 [1,2,3] vs [1,2,3]",
                brute.isSubtree(build(new Integer[]{1, 2, 3}), build(new Integer[]{1, 2, 3})), true);
        check("[暴力] 负值 [1,-2,3] vs [-2]",
                brute.isSubtree(build(new Integer[]{1, -2, 3}), build(new Integer[]{-2})), true);

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean isSubtree(TreeNode root, TreeNode subRoot) {
            // 约定空子树是任意树的子树
            if (subRoot == null) {
                return true;
            }
            if (root == null) {
                return false;
            }
            // 当前节点为根的子树能匹配，或答案在左右子树中
            if (isSameTree(root, subRoot)) {
                return true;
            }
            return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
        }

        private boolean isSameTree(TreeNode a, TreeNode b) {
            if (a == null && b == null) {
                return true;
            }
            if (a == null || b == null) {
                return false;
            }
            // 值相等且左右子树分别同构（结构/值都要一致）
            return a.val == b.val
                    && isSameTree(a.left, b.left)
                    && isSameTree(a.right, b.right);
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

    // 暴力解法：BFS 枚举 root 的每个节点作为子树起点，逐一与 subRoot 做同构比较；时间最坏 O(m*n) / 空间 O(m)
    static class BruteForce {
        public boolean isSubtree(TreeNode root, TreeNode subRoot) {
            if (subRoot == null) {
                return true;
            }
            if (root == null) {
                return false;
            }
            Deque<TreeNode> queue = new ArrayDeque<>();
            queue.offer(root);
            while (!queue.isEmpty()) {
                TreeNode start = queue.poll();
                if (isSameTree(start, subRoot)) {
                    return true;
                }
                if (start.left != null) {
                    queue.offer(start.left);
                }
                if (start.right != null) {
                    queue.offer(start.right);
                }
            }
            return false;
        }

        private boolean isSameTree(TreeNode a, TreeNode b) {
            if (a == null && b == null) {
                return true;
            }
            if (a == null || b == null) {
                return false;
            }
            return a.val == b.val
                    && isSameTree(a.left, b.left)
                    && isSameTree(a.right, b.right);
        }
    }
}
