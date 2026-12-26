/*
 * ============================================================
 * [必做] 0226. Invert Binary Tree
 * 难度：Easy
 * 链接：https://leetcode.com/problems/invert-binary-tree/
 * 模块：08 二叉树基础
 * 题型标签：递归 · 翻转
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：对每个节点递归交换左右孩子。
 * 2) 优化：递归本身就是最优：交换左右指针后，分别对左右子树翻转（前序/后序均可）。
 * 3) 复杂度：时间 O(n) / 空间 O(h)（递归栈，最坏 O(n)）
 *
 * 不变量：invertTree(node) 返回以 node 为根的已翻转子树；交换左右后两棵子树互不干扰。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m08_binary_tree_basics;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Q04_LeetCode_0226_Invert_Binary_Tree {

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
        public TreeNode invertTree(TreeNode root) {
            if (root == null) {
                return null;
            }
            // 先交换左右孩子
            TreeNode tmp = root.left;
            root.left = root.right;
            root.right = tmp;
            // 再递归翻转两棵子树
            invertTree(root.left);
            invertTree(root.right);
            return root;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check("示例1 [4,2,7,1,3,6,9]",
                ser(sol.invertTree(build(new Integer[]{4, 2, 7, 1, 3, 6, 9}))),
                ser(build(new Integer[]{4, 7, 2, 9, 6, 3, 1})));
        check("空树 []", ser(sol.invertTree(build(new Integer[]{}))), ser(build(new Integer[]{})));
        check("null root", ser(sol.invertTree(null)), ser(null));
        check("单节点 [1]", ser(sol.invertTree(build(new Integer[]{1}))), ser(build(new Integer[]{1})));
        check("左孩子 [1,2,null]", ser(sol.invertTree(build(new Integer[]{1, 2, null}))),
                ser(build(new Integer[]{1, null, 2})));
        check("右孩子 [1,null,2]", ser(sol.invertTree(build(new Integer[]{1, null, 2}))),
                ser(build(new Integer[]{1, 2, null})));
        // 翻转两次应还原
        TreeNode twice = build(new Integer[]{4, 2, 7, 1, 3, 6, 9});
        sol.invertTree(sol.invertTree(twice));
        check("翻转两次还原", ser(twice), ser(build(new Integer[]{4, 2, 7, 1, 3, 6, 9})));

        // 暴力解法：同一批用例再跑一遍（每次重新建树）
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [4,2,7,1,3,6,9]",
                ser(brute.invertTree(build(new Integer[]{4, 2, 7, 1, 3, 6, 9}))),
                ser(build(new Integer[]{4, 7, 2, 9, 6, 3, 1})));
        check("[暴力] 空树 []", ser(brute.invertTree(build(new Integer[]{}))),
                ser(build(new Integer[]{})));
        check("[暴力] null root", ser(brute.invertTree(null)), ser(null));
        check("[暴力] 单节点 [1]", ser(brute.invertTree(build(new Integer[]{1}))),
                ser(build(new Integer[]{1})));
        check("[暴力] 左孩子 [1,2,null]",
                ser(brute.invertTree(build(new Integer[]{1, 2, null}))),
                ser(build(new Integer[]{1, null, 2})));
        check("[暴力] 右孩子 [1,null,2]",
                ser(brute.invertTree(build(new Integer[]{1, null, 2}))),
                ser(build(new Integer[]{1, 2, null})));
        TreeNode bruteTwice = build(new Integer[]{4, 2, 7, 1, 3, 6, 9});
        brute.invertTree(brute.invertTree(bruteTwice));
        check("[暴力] 翻转两次还原", ser(bruteTwice), ser(build(new Integer[]{4, 2, 7, 1, 3, 6, 9})));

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

    // 前序序列化（含 null 标记），用于验证翻转后的结构
    private static void preorder(TreeNode node, List<Integer> out) {
        if (node == null) {
            out.add(null);
            return;
        }
        out.add(node.val);
        preorder(node.left, out);
        preorder(node.right, out);
    }

    private static List<Integer> ser(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        preorder(root, out);
        return out;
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

    // 暴力解法：对每个节点递归翻转左右孩子（后序：先翻子树再交换）；时间 O(n) / 空间 O(h)
    static class BruteForce {
        public TreeNode invertTree(TreeNode root) {
            if (root == null) {
                return null;
            }
            TreeNode left = invertTree(root.left);
            TreeNode right = invertTree(root.right);
            root.left = right;
            root.right = left;
            return root;
        }
    }
}
