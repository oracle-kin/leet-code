/*
 * ============================================================
 * [必做] 0199. Binary Tree Right Side View
 * 难度：Medium
 * 链接：https://leetcode.com/problems/binary-tree-right-side-view/
 * 模块：09 二叉树进阶与BST
 * 题型标签：层序 · 右视图
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：层序遍历每一层，记录每层所有节点，最后取每层最右节点。
 * 2) 优化：BFS 分层时，每层只保留最后弹出的那个节点即可（无需存整层）；右视图即每层最右节点。
 * 3) 复杂度：时间 O(n) / 空间 O(w)（队列宽度，最坏 O(n)）
 *
 * 不变量：每轮 BFS 开始时队列恰为当前层全部节点；循环里第 size 次弹出的节点就是该层最右节点。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.*;

public class Q01_LeetCode_0199_Binary_Tree_Right_Side_View {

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
        check("示例1 [1,2,3,null,5,null,4]",
                sol.rightSideView(build(new Integer[]{1, 2, 3, null, 5, null, 4})),
                Arrays.asList(1, 3, 4));
        check("示例2 [1,null,3]",
                sol.rightSideView(build(new Integer[]{1, null, 3})), Arrays.asList(1, 3));
        check("空树 []", sol.rightSideView(build(new Integer[]{})), Arrays.asList());
        check("null root", sol.rightSideView(null), Arrays.asList());
        check("单节点 [1]", sol.rightSideView(build(new Integer[]{1})), Arrays.asList(1));
        check("左偏 [1,2,3,4]",
                sol.rightSideView(build(new Integer[]{1, 2, 3, 4})), Arrays.asList(1, 3, 4));
        check("右子树补位 [1,2,3,null,5,6]",
                sol.rightSideView(build(new Integer[]{1, 2, 3, null, 5, 6})),
                Arrays.asList(1, 3, 6));
        check("负值 [-1,-2,-3]",
                sol.rightSideView(build(new Integer[]{-1, -2, -3})), Arrays.asList(-1, -3));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [1,2,3,null,5,null,4]",
                brute.rightSideView(build(new Integer[]{1, 2, 3, null, 5, null, 4})),
                Arrays.asList(1, 3, 4));
        check("[暴力] 示例2 [1,null,3]",
                brute.rightSideView(build(new Integer[]{1, null, 3})), Arrays.asList(1, 3));
        check("[暴力] 空树 []", brute.rightSideView(build(new Integer[]{})), Arrays.asList());
        check("[暴力] null root", brute.rightSideView(null), Arrays.asList());
        check("[暴力] 单节点 [1]", brute.rightSideView(build(new Integer[]{1})), Arrays.asList(1));
        check("[暴力] 左偏 [1,2,3,4]",
                brute.rightSideView(build(new Integer[]{1, 2, 3, 4})), Arrays.asList(1, 3, 4));
        check("[暴力] 右子树补位 [1,2,3,null,5,6]",
                brute.rightSideView(build(new Integer[]{1, 2, 3, null, 5, 6})),
                Arrays.asList(1, 3, 6));
        check("[暴力] 负值 [-1,-2,-3]",
                brute.rightSideView(build(new Integer[]{-1, -2, -3})), Arrays.asList(-1, -3));

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<Integer> rightSideView(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            if (root == null) {
                return res;
            }
            Deque<TreeNode> queue = new ArrayDeque<>();
            queue.offer(root);
            while (!queue.isEmpty()) {
                int size = queue.size();
                int rightmost = 0;
                for (int i = 0; i < size; i++) {
                    TreeNode cur = queue.poll();
                    // 每层最后一个弹出的节点即为该层最右节点
                    rightmost = cur.val;
                    if (cur.left != null) {
                        queue.offer(cur.left);
                    }
                    if (cur.right != null) {
                        queue.offer(cur.right);
                    }
                }
                res.add(rightmost);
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

    // 暴力解法：层序遍历每层并保存整层节点列表，最后取每层最右节点；时间 O(n) / 空间 O(n)
    static class BruteForce {
        public List<Integer> rightSideView(TreeNode root) {
            List<Integer> res = new ArrayList<>();
            if (root == null) {
                return res;
            }
            Deque<TreeNode> queue = new ArrayDeque<>();
            queue.offer(root);
            while (!queue.isEmpty()) {
                int size = queue.size();
                List<TreeNode> level = new ArrayList<>();
                for (int i = 0; i < size; i++) {
                    TreeNode cur = queue.poll();
                    level.add(cur);
                    if (cur.left != null) {
                        queue.offer(cur.left);
                    }
                    if (cur.right != null) {
                        queue.offer(cur.right);
                    }
                }
                res.add(level.get(level.size() - 1).val);
            }
            return res;
        }
    }
}
