/*
 * ============================================================
 * [必做] 0101. Symmetric Tree
 * 难度：Easy
 * 链接：https://leetcode.com/problems/symmetric-tree/
 * 模块：08 二叉树基础
 * 题型标签：递归 · 对称
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：收集每一层节点（含 null）判断是否回文；实现较重。
 * 2) 优化：两棵子树互为镜像 ⇔ 根值相等，且左.left 与右.right 镜像、左.right 与右.left 镜像。
 * 3) 复杂度：时间 O(n) / 空间 O(h)（递归栈，最坏 O(n)）
 *
 * 不变量：mirror(a, b) 判断以 a、b 为根的两棵子树是否互为镜像；
 *         任一侧为空时，必须两侧同时为空才对称。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m08_binary_tree_basics;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q05_LeetCode_0101_Symmetric_Tree {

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
        public boolean isSymmetric(TreeNode root) {
            if (root == null) {
                return true;
            }
            return mirror(root.left, root.right);
        }

        private boolean mirror(TreeNode a, TreeNode b) {
            if (a == null && b == null) {
                return true;
            }
            if (a == null || b == null) {
                return false;
            }
            // 值相等，且外侧对内侧、内侧对外侧都镜像
            return a.val == b.val
                    && mirror(a.left, b.right)
                    && mirror(a.right, b.left);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check("示例1 [1,2,2,3,4,4,3] 对称",
                sol.isSymmetric(build(new Integer[]{1, 2, 2, 3, 4, 4, 3})), true);
        check("示例2 [1,2,2,null,3,null,3] 不对称",
                sol.isSymmetric(build(new Integer[]{1, 2, 2, null, 3, null, 3})), false);
        check("空树 []", sol.isSymmetric(build(new Integer[]{})), true);
        check("null root", sol.isSymmetric(null), true);
        check("单节点 [1]", sol.isSymmetric(build(new Integer[]{1})), true);
        check("值同结构异 [1,2,2,2]", sol.isSymmetric(build(new Integer[]{1, 2, 2, 2})), false);
        check("负值 [1,-2,-2]", sol.isSymmetric(build(new Integer[]{1, -2, -2})), true);
        check("三节点相同 [1,1,1]", sol.isSymmetric(build(new Integer[]{1, 1, 1})), true);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [1,2,2,3,4,4,3] 对称",
                brute.isSymmetric(build(new Integer[]{1, 2, 2, 3, 4, 4, 3})), true);
        check("[暴力] 示例2 [1,2,2,null,3,null,3] 不对称",
                brute.isSymmetric(build(new Integer[]{1, 2, 2, null, 3, null, 3})), false);
        check("[暴力] 空树 []", brute.isSymmetric(build(new Integer[]{})), true);
        check("[暴力] null root", brute.isSymmetric(null), true);
        check("[暴力] 单节点 [1]", brute.isSymmetric(build(new Integer[]{1})), true);
        check("[暴力] 值同结构异 [1,2,2,2]",
                brute.isSymmetric(build(new Integer[]{1, 2, 2, 2})), false);
        check("[暴力] 负值 [1,-2,-2]", brute.isSymmetric(build(new Integer[]{1, -2, -2})), true);
        check("[暴力] 三节点相同 [1,1,1]", brute.isSymmetric(build(new Integer[]{1, 1, 1})), true);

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

    // 暴力解法：逐层 BFS 收集每层节点（含 null），检查每层是否回文；时间 O(n) / 空间 O(n)
    static class BruteForce {
        public boolean isSymmetric(TreeNode root) {
            if (root == null) {
                return true;
            }
            // LinkedList 允许 null，便于把空孩子也作为一层元素参与回文比较
            java.util.LinkedList<TreeNode> queue = new java.util.LinkedList<>();
            queue.offer(root);
            while (!queue.isEmpty()) {
                int size = queue.size();
                java.util.List<Integer> level = new java.util.ArrayList<>();
                for (int i = 0; i < size; i++) {
                    TreeNode cur = queue.poll();
                    if (cur == null) {
                        level.add(null);
                    } else {
                        level.add(cur.val);
                        queue.offer(cur.left);
                        queue.offer(cur.right);
                    }
                }
                for (int l = 0, r = level.size() - 1; l < r; l++, r--) {
                    Integer a = level.get(l);
                    Integer b = level.get(r);
                    if (a == null ? b != null : !a.equals(b)) {
                        return false;
                    }
                }
            }
            return true;
        }
    }
}
