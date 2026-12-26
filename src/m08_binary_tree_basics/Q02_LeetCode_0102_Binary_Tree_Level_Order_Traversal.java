/*
 * ============================================================
 * [必做] 0102. Binary Tree Level Order Traversal
 * 难度：Medium
 * 链接：https://leetcode.com/problems/binary-tree-level-order-traversal/
 * 模块：08 二叉树基础
 * 题型标签：层序 · BFS
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：用队列 BFS，每个节点直接加入结果，但无法区分层。
 * 2) 优化：BFS 每轮先记录当前队列大小 size，只弹出 size 个节点作为一层，天然分层。
 * 3) 复杂度：时间 O(n) / 空间 O(w)（w 为最大层节点数，最坏 O(n)）
 *
 * 不变量：进入每轮循环时，队列中恰好是当前层的全部节点，且不含下一层节点。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m08_binary_tree_basics;

import java.util.*;

public class Q02_LeetCode_0102_Binary_Tree_Level_Order_Traversal {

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
        check("示例1 [3,9,20,null,null,15,7]",
                sol.levelOrder(build(new Integer[]{3, 9, 20, null, null, 15, 7})),
                Arrays.asList(Arrays.asList(3), Arrays.asList(9, 20), Arrays.asList(15, 7)));
        check("空树 []", sol.levelOrder(build(new Integer[]{})), Arrays.asList());
        check("null root", sol.levelOrder(null), Arrays.asList());
        check("单节点 [1]", sol.levelOrder(build(new Integer[]{1})),
                Arrays.asList(Arrays.asList(1)));
        check("左斜树 [1,2,null,3]",
                sol.levelOrder(build(new Integer[]{1, 2, null, 3})),
                Arrays.asList(Arrays.asList(1), Arrays.asList(2), Arrays.asList(3)));
        check("负值 [0,-1,1]",
                sol.levelOrder(build(new Integer[]{0, -1, 1})),
                Arrays.asList(Arrays.asList(0), Arrays.asList(-1, 1)));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [3,9,20,null,null,15,7]",
                brute.levelOrder(build(new Integer[]{3, 9, 20, null, null, 15, 7})),
                Arrays.asList(Arrays.asList(3), Arrays.asList(9, 20), Arrays.asList(15, 7)));
        check("[暴力] 空树 []", brute.levelOrder(build(new Integer[]{})), Arrays.asList());
        check("[暴力] null root", brute.levelOrder(null), Arrays.asList());
        check("[暴力] 单节点 [1]", brute.levelOrder(build(new Integer[]{1})),
                Arrays.asList(Arrays.asList(1)));
        check("[暴力] 左斜树 [1,2,null,3]",
                brute.levelOrder(build(new Integer[]{1, 2, null, 3})),
                Arrays.asList(Arrays.asList(1), Arrays.asList(2), Arrays.asList(3)));
        check("[暴力] 负值 [0,-1,1]",
                brute.levelOrder(build(new Integer[]{0, -1, 1})),
                Arrays.asList(Arrays.asList(0), Arrays.asList(-1, 1)));

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<Integer>> levelOrder(TreeNode root) {
            List<List<Integer>> res = new ArrayList<>();
            if (root == null) {
                return res;
            }
            Deque<TreeNode> queue = new ArrayDeque<>();
            queue.offer(root);
            while (!queue.isEmpty()) {
                // 先固定当前层节点数，避免下一层节点混入本层
                int size = queue.size();
                List<Integer> level = new ArrayList<>(size);
                for (int i = 0; i < size; i++) {
                    TreeNode cur = queue.poll();
                    level.add(cur.val);
                    if (cur.left != null) {
                        queue.offer(cur.left);
                    }
                    if (cur.right != null) {
                        queue.offer(cur.right);
                    }
                }
                res.add(level);
            }
            return res;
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

    // 暴力解法：队列 BFS，并把每个节点与其所在层深度一并入队，按深度归入结果；时间 O(n) / 空间 O(n)
    static class BruteForce {
        public List<List<Integer>> levelOrder(TreeNode root) {
            List<List<Integer>> res = new ArrayList<>();
            if (root == null) {
                return res;
            }
            Deque<TreeNode> nodes = new ArrayDeque<>();
            Deque<Integer> depths = new ArrayDeque<>();
            nodes.offer(root);
            depths.offer(0);
            while (!nodes.isEmpty()) {
                TreeNode cur = nodes.poll();
                int depth = depths.poll();
                if (res.size() == depth) {
                    res.add(new ArrayList<>());
                }
                res.get(depth).add(cur.val);
                if (cur.left != null) {
                    nodes.offer(cur.left);
                    depths.offer(depth + 1);
                }
                if (cur.right != null) {
                    nodes.offer(cur.right);
                    depths.offer(depth + 1);
                }
            }
            return res;
        }
    }
}
