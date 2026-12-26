/*
 * ============================================================
 * [选做] 0144. Binary Tree Preorder Traversal
 * 难度：Easy
 * 链接：https://leetcode.com/problems/binary-tree-preorder-traversal/
 * 模块：08 二叉树基础
 * 题型标签：前序 · 递归/迭代
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：递归按 根 → 左 → 右 访问并收集结果。
 * 2) 优化：用显式栈模拟：弹出节点即访问，先压右孩子再压左孩子，保证左子树先被处理。
 * 3) 复杂度：时间 O(n) / 空间 O(h)（显式栈，最坏 O(n)）
 *
 * 不变量：栈中保存「已发现但尚未访问」的节点；栈顶总是下一个应访问的节点，
 *         且因为右先左后入栈，左孩子会先于右孩子出栈。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m08_binary_tree_basics;

import java.util.*;

public class Q09_LeetCode_0144_Binary_Tree_Preorder_Traversal {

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
        public List<Integer> preorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            if (root == null) {
                return res;
            }
            Deque<TreeNode> stack = new ArrayDeque<>();
            stack.push(root);
            while (!stack.isEmpty()) {
                TreeNode cur = stack.pop();
                res.add(cur.val);
                // 右孩子先入栈，左孩子后入栈 → 左孩子先出栈，符合 根-左-右
                if (cur.right != null) {
                    stack.push(cur.right);
                }
                if (cur.left != null) {
                    stack.push(cur.left);
                }
            }
            return res;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check("示例1 [1,null,2,3]", sol.preorderTraversal(build(new Integer[]{1, null, 2, 3})),
                Arrays.asList(1, 2, 3));
        check("空树 []", sol.preorderTraversal(build(new Integer[]{})), Arrays.asList());
        check("null root", sol.preorderTraversal(null), Arrays.asList());
        check("单节点 [1]", sol.preorderTraversal(build(new Integer[]{1})), Arrays.asList(1));
        check("完全树 [1,2,3,4,5]", sol.preorderTraversal(build(new Integer[]{1, 2, 3, 4, 5})),
                Arrays.asList(1, 2, 4, 5, 3));
        check("负值 [2,-1,3]", sol.preorderTraversal(build(new Integer[]{2, -1, 3})),
                Arrays.asList(2, -1, 3));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [1,null,2,3]", brute.preorderTraversal(build(new Integer[]{1, null, 2, 3})),
                Arrays.asList(1, 2, 3));
        check("[暴力] 空树 []", brute.preorderTraversal(build(new Integer[]{})), Arrays.asList());
        check("[暴力] null root", brute.preorderTraversal(null), Arrays.asList());
        check("[暴力] 单节点 [1]", brute.preorderTraversal(build(new Integer[]{1})), Arrays.asList(1));
        check("[暴力] 完全树 [1,2,3,4,5]", brute.preorderTraversal(build(new Integer[]{1, 2, 3, 4, 5})),
                Arrays.asList(1, 2, 4, 5, 3));
        check("[暴力] 负值 [2,-1,3]", brute.preorderTraversal(build(new Integer[]{2, -1, 3})),
                Arrays.asList(2, -1, 3));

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

    // 暴力解法：递归按 根 → 左 → 右 访问并收集结果；时间 O(n) / 空间 O(h)
    static class BruteForce {
        public List<Integer> preorderTraversal(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            dfs(root, res);
            return res;
        }

        private void dfs(TreeNode node, List<Integer> res) {
            if (node == null) {
                return;
            }
            res.add(node.val);
            dfs(node.left, res);
            dfs(node.right, res);
        }
    }
}
