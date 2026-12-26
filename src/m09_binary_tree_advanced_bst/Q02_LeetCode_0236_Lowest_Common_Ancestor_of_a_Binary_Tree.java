/*
 * ============================================================
 * [必做] 0236. Lowest Common Ancestor of a Binary Tree
 * 难度：Medium
 * 链接：https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
 * 模块：09 二叉树进阶与BST
 * 题型标签：LCA · 后序
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：分别记录 root 到 p、q 的路径，再比较路径找最后一个公共节点；需额外空间。
 * 2) 优化：后序递归：若当前节点是 p/q 或为 null 直接返回；否则在左右子树找，
 *    左右都非空说明 p、q 分居两侧，当前节点即 LCA；只有一侧非空则返回那一侧结果。
 * 3) 复杂度：时间 O(n) / 空间 O(h)（递归栈，最坏 O(n)）
 *
 * 不变量：返回值非空表示「该子树中至少含有 p 或 q」；若 p、q 都在同一子树，返回该子树的递归结果。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q02_LeetCode_0236_Lowest_Common_Ancestor_of_a_Binary_Tree {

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
        public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            if (root == null || root == p || root == q) {
                return root;
            }
            TreeNode left = lowestCommonAncestor(root.left, p, q);
            TreeNode right = lowestCommonAncestor(root.right, p, q);
            // p、q 分居左右两侧 → 当前节点就是最近公共祖先
            if (left != null && right != null) {
                return root;
            }
            // 否则只可能在一侧，返回非空的那个结果
            return left != null ? left : right;
        }
    }

    private static Integer lcaValBrute(TreeNode root, int pv, int qv) {
        TreeNode res = new BruteForce().lowestCommonAncestor(root, find(root, pv), find(root, qv));
        return res == null ? null : res.val;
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

    private static TreeNode find(TreeNode root, int val) {
        if (root == null) {
            return null;
        }
        if (root.val == val) {
            return root;
        }
        TreeNode left = find(root.left, val);
        return left != null ? left : find(root.right, val);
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

    private static Integer lcaVal(TreeNode root, int pv, int qv) {
        TreeNode res = new Solution().lowestCommonAncestor(root, find(root, pv), find(root, qv));
        return res == null ? null : res.val;
    }

    public static void main(String[] args) {
        // 示例树 [3,5,1,6,2,0,8,null,null,7,4]
        Integer[] example = {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4};
        check("示例1 p=5,q=1 -> 3", lcaVal(build(example), 5, 1), 3);
        check("示例2 p=5,q=4 -> 5", lcaVal(build(example), 5, 4), 5);
        check("p=6,q=4 -> 5", lcaVal(build(example), 6, 4), 5);
        check("p=1,q=8 -> 1", lcaVal(build(example), 1, 8), 1);
        check("p=3,q=4 -> 3（根为 p）", lcaVal(build(example), 3, 4), 3);
        check("p=7,q=8 -> 3", lcaVal(build(example), 7, 8), 3);
        check("p=q=4 -> 4", lcaVal(build(example), 4, 4), 4);
        check("单节点", lcaVal(build(new Integer[]{1}), 1, 1), 1);
        // null 边界
        Solution sol = new Solution();
        check("null root", sol.lowestCommonAncestor(null, null, null), null);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 p=5,q=1 -> 3", lcaValBrute(build(example), 5, 1), 3);
        check("[暴力] 示例2 p=5,q=4 -> 5", lcaValBrute(build(example), 5, 4), 5);
        check("[暴力] p=6,q=4 -> 5", lcaValBrute(build(example), 6, 4), 5);
        check("[暴力] p=1,q=8 -> 1", lcaValBrute(build(example), 1, 8), 1);
        check("[暴力] p=3,q=4 -> 3（根为 p）", lcaValBrute(build(example), 3, 4), 3);
        check("[暴力] p=7,q=8 -> 3", lcaValBrute(build(example), 7, 8), 3);
        check("[暴力] p=q=4 -> 4", lcaValBrute(build(example), 4, 4), 4);
        check("[暴力] 单节点", lcaValBrute(build(new Integer[]{1}), 1, 1), 1);
        check("[暴力] null root", brute.lowestCommonAncestor(null, null, null), null);

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
    }

    // 暴力解法：分别记录 root 到 p、q 的路径，比较路径找到最后一个公共节点；时间 O(n) / 空间 O(n)
    static class BruteForce {
        public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            java.util.List<TreeNode> pathP = new java.util.ArrayList<>();
            java.util.List<TreeNode> pathQ = new java.util.ArrayList<>();
            findPath(root, p, pathP);
            findPath(root, q, pathQ);
            TreeNode ans = null;
            int n = Math.min(pathP.size(), pathQ.size());
            for (int i = 0; i < n && pathP.get(i) == pathQ.get(i); i++) {
                ans = pathP.get(i);
            }
            return ans;
        }

        private boolean findPath(TreeNode node, TreeNode target, java.util.List<TreeNode> path) {
            if (node == null) {
                return false;
            }
            path.add(node);
            if (node == target) {
                return true;
            }
            if (findPath(node.left, target, path) || findPath(node.right, target, path)) {
                return true;
            }
            path.remove(path.size() - 1);
            return false;
        }
    }
}
