/*
 * ============================================================
 * [必做] 0230. Kth Smallest Element in a BST
 * 难度：Medium
 * 链接：https://leetcode.com/problems/kth-smallest-element-in-a-bst/
 * 模块：09 二叉树进阶与BST
 * 题型标签：BST · 中序第 K
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：中序遍历把所有值放进数组，取第 k 个；时间 O(n)、额外空间 O(n)。
 * 2) 优化：栈模拟中序遍历，数到第 k 个立即返回，无需遍历完整棵树，也不存整个数组。
 * 3) 复杂度：时间 O(h + k) / 空间 O(h)（栈深度）
 *
 * 不变量：BST 中序遍历严格递增；每次从栈弹出一个节点，计数器减 1，减到 0 即答案。
 * 坑：k 从 1 开始计数；提前 return 可避免无谓遍历右子树。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q05_LeetCode_0230_Kth_Smallest_Element_in_a_BST {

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
        public int kthSmallest(TreeNode root, int k) {
            Deque<TreeNode> stack = new ArrayDeque<>();
            TreeNode cur = root;
            while (cur != null || !stack.isEmpty()) {
                while (cur != null) {
                    stack.push(cur);
                    cur = cur.left;
                }
                cur = stack.pop();
                // 中序第 k 个即答案（k 从 1 开始）
                if (--k == 0) {
                    return cur.val;
                }
                cur = cur.right;
            }
            // 题目保证 k 合法；走到这里说明 k 超出节点数
            return -1;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        Integer[] t1 = {3, 1, 4, null, 2};
        check("示例1 k=1", sol.kthSmallest(build(t1), 1), 1);
        check("示例1 k=2", sol.kthSmallest(build(t1), 2), 2);
        check("示例1 k=3", sol.kthSmallest(build(t1), 3), 3);
        check("示例1 k=4", sol.kthSmallest(build(t1), 4), 4);

        Integer[] t2 = {5, 3, 6, 2, 4, null, null, 1};
        check("示例2 k=3 -> 3", sol.kthSmallest(build(t2), 3), 3);
        check("示例2 k=1 -> 1", sol.kthSmallest(build(t2), 1), 1);
        check("示例2 k=6 -> 6", sol.kthSmallest(build(t2), 6), 6);

        check("单节点 k=1", sol.kthSmallest(build(new Integer[]{1}), 1), 1);

        Integer[] neg = {-5, -10, -3};
        check("负值 k=1 -> -10", sol.kthSmallest(build(neg), 1), -10);
        check("负值 k=2 -> -5", sol.kthSmallest(build(neg), 2), -5);
        check("负值 k=3 -> -3", sol.kthSmallest(build(neg), 3), -3);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 k=1", brute.kthSmallest(build(t1), 1), 1);
        check("[暴力] 示例1 k=2", brute.kthSmallest(build(t1), 2), 2);
        check("[暴力] 示例1 k=3", brute.kthSmallest(build(t1), 3), 3);
        check("[暴力] 示例1 k=4", brute.kthSmallest(build(t1), 4), 4);

        check("[暴力] 示例2 k=3 -> 3", brute.kthSmallest(build(t2), 3), 3);
        check("[暴力] 示例2 k=1 -> 1", brute.kthSmallest(build(t2), 1), 1);
        check("[暴力] 示例2 k=6 -> 6", brute.kthSmallest(build(t2), 6), 6);

        check("[暴力] 单节点 k=1", brute.kthSmallest(build(new Integer[]{1}), 1), 1);

        check("[暴力] 负值 k=1 -> -10", brute.kthSmallest(build(neg), 1), -10);
        check("[暴力] 负值 k=2 -> -5", brute.kthSmallest(build(neg), 2), -5);
        check("[暴力] 负值 k=3 -> -3", brute.kthSmallest(build(neg), 3), -3);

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

    // 暴力解法：收集所有节点值后整体排序，取第 k 个（k 从 1 开始）；时间 O(n log n) / 空间 O(n)
    static class BruteForce {
        public int kthSmallest(TreeNode root, int k) {
            java.util.List<Integer> vals = new java.util.ArrayList<>();
            collect(root, vals);
            java.util.Collections.sort(vals);
            return vals.get(k - 1);
        }

        private void collect(TreeNode node, java.util.List<Integer> vals) {
            if (node == null) {
                return;
            }
            vals.add(node.val);
            collect(node.left, vals);
            collect(node.right, vals);
        }
    }
}
