/*
 * ============================================================
 * [选做] 0108. Convert Sorted Array to Binary Search Tree
 * 难度：Easy
 * 链接：https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/
 * 模块：09 二叉树进阶与BST
 * 题型标签：有序数组 · 平衡 BST
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：取数组第一个元素做根，递归构造右链；虽然满足 BST，但退化成链表、不保证平衡。
 * 2) 优化：每次取区间中点作为根，左右区间递归构造左右子树，天然平衡且满足 BST。
 * 3) 复杂度：时间 O(n) / 空间 O(log n)（递归栈，树高；返回树本身占 O(n)）
 *
 * 不变量：build(lo, hi) 只使用升序区间 [lo, hi]；mid 左侧全部 < nums[mid]、
 *         右侧全部 > nums[mid]，因此递归构造出的子树必然满足 BST，且高度差不超过 1。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q09_LeetCode_0108_Convert_Sorted_Array_to_Binary_Search_Tree {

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
        public TreeNode sortedArrayToBST(int[] nums) {
            if (nums == null || nums.length == 0) {
                return null;
            }
            return build(nums, 0, nums.length - 1);
        }

        private TreeNode build(int[] nums, int lo, int hi) {
            if (lo > hi) {
                return null;
            }
            // 取中点作为根，保证左右高度尽量均衡
            int mid = lo + (hi - lo) / 2;
            TreeNode root = new TreeNode(nums[mid]);
            root.left = build(nums, lo, mid - 1);
            root.right = build(nums, mid + 1, hi);
            return root;
        }
    }

    private static void checkTreeBrute(String name, BruteForce brute, int[] nums) {
        TreeNode root = brute.sortedArrayToBST(nums);
        check("[暴力] " + name + " 中序还原", inorderList(root), toList(nums));
        check("[暴力] " + name + " BST 性质", isBst(root, Long.MIN_VALUE, Long.MAX_VALUE), true);
        check("[暴力] " + name + " 右链结构", isRightChain(root, nums.length), true);
    }

    private static void inorder(TreeNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        inorder(node.left, out);
        out.add(node.val);
        inorder(node.right, out);
    }

    private static List<Integer> inorderList(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        inorder(root, out);
        return out;
    }

    private static boolean isBst(TreeNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        if (node.val <= low || node.val >= high) {
            return false;
        }
        return isBst(node.left, low, node.val) && isBst(node.right, node.val, high);
    }

    // 返回高度；若不平衡返回 -1
    private static int balancedHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = balancedHeight(node.left);
        int right = balancedHeight(node.right);
        if (left < 0 || right < 0 || Math.abs(left - right) > 1) {
            return -1;
        }
        return 1 + Math.max(left, right);
    }

    private static boolean isBalanced(TreeNode root) {
        return balancedHeight(root) >= 0;
    }

    private static List<Integer> toList(int[] nums) {
        List<Integer> out = new ArrayList<>(nums.length);
        for (int v : nums) {
            out.add(v);
        }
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

    private static void checkTree(String name, Solution sol, int[] nums) {
        TreeNode root = sol.sortedArrayToBST(nums);
        check(name + " 中序还原", inorderList(root), toList(nums));
        check(name + " BST 性质", isBst(root, Long.MIN_VALUE, Long.MAX_VALUE), true);
        check(name + " 高度平衡", isBalanced(root), true);
    }

    private static boolean isRightChain(TreeNode node, int expectedCount) {
        int count = 0;
        while (node != null) {
            if (node.left != null) {
                return false;
            }
            count++;
            node = node.right;
        }
        return count == expectedCount;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        checkTree("示例 [-10,-3,0,5,9]", sol, new int[]{-10, -3, 0, 5, 9});
        checkTree("偶数长度 [-2,-1,0,1,2,3]", sol, new int[]{-2, -1, 0, 1, 2, 3});
        checkTree("单节点 [1]", sol, new int[]{1});
        checkTree("全负 [-5,-4,-3]", sol, new int[]{-5, -4, -3});
        checkTree("连续 7 个", sol, new int[]{1, 2, 3, 4, 5, 6, 7});
        checkTree("两节点 [1,2]", sol, new int[]{1, 2});

        TreeNode empty = sol.sortedArrayToBST(new int[]{});
        check("空数组 -> null", empty, null);
        check("空树中序", inorderList(empty), Arrays.asList());
        check("null 数组 -> null", sol.sortedArrayToBST(null), null);

        // 根应为中间值，保证平衡
        TreeNode node = sol.sortedArrayToBST(new int[]{-10, -3, 0, 5, 9});
        check("根值取中点 0", node.val, 0);
        check("左子根 -10 / 或 -3（取较低中点）", node.left != null && (node.left.val == -10), true);

        // 暴力解法：同一批用例再跑一遍（首元素做根，右链退化，不保证平衡）
        BruteForce brute = new BruteForce();
        checkTreeBrute("示例 [-10,-3,0,5,9]", brute, new int[]{-10, -3, 0, 5, 9});
        checkTreeBrute("偶数长度 [-2,-1,0,1,2,3]", brute, new int[]{-2, -1, 0, 1, 2, 3});
        checkTreeBrute("单节点 [1]", brute, new int[]{1});
        checkTreeBrute("全负 [-5,-4,-3]", brute, new int[]{-5, -4, -3});
        checkTreeBrute("连续 7 个", brute, new int[]{1, 2, 3, 4, 5, 6, 7});
        checkTreeBrute("两节点 [1,2]", brute, new int[]{1, 2});

        check("[暴力] 空数组 -> null", brute.sortedArrayToBST(new int[]{}), null);
        check("[暴力] 空树中序", inorderList(brute.sortedArrayToBST(new int[]{})), Arrays.asList());
        check("[暴力] null 数组 -> null", brute.sortedArrayToBST(null), null);

        TreeNode bruteNode = brute.sortedArrayToBST(new int[]{-10, -3, 0, 5, 9});
        check("[暴力] 根值取首元素 -10", bruteNode.val, -10);
        check("[暴力] 根无左孩子", bruteNode.left, null);

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
    }

    // 暴力解法：取数组第一个元素做根，剩余元素递归构造右链；满足 BST 但退化成链表、不保证平衡；
    // 时间 O(n) / 空间 O(n)
    static class BruteForce {
        public TreeNode sortedArrayToBST(int[] nums) {
            if (nums == null || nums.length == 0) {
                return null;
            }
            return buildRightChain(nums, 0);
        }

        private TreeNode buildRightChain(int[] nums, int idx) {
            if (idx >= nums.length) {
                return null;
            }
            TreeNode root = new TreeNode(nums[idx]);
            root.right = buildRightChain(nums, idx + 1);
            return root;
        }
    }
}
