/*
 * ============================================================
 * [必做] 0098. Validate Binary Search Tree
 * 难度：Medium
 * 链接：https://leetcode.com/problems/validate-binary-search-tree/
 * 模块：09 二叉树进阶与BST
 * 题型标签：BST · 上下界
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：中序遍历收集所有值，检查是否严格递增；O(n) 但需 O(n) 额外空间。
 * 2) 优化：迭代中序遍历，只维护前一个值 prev，每访问一个节点判断 val > prev 并更新；
 *    额外空间只需栈 O(h)。（也可递归传上下界，但 int 边界需用 long。）
 * 3) 复杂度：时间 O(n) / 空间 O(h)（显式栈，最坏 O(n)）
 *
 * 不变量：中序序列严格递增 ⇔ 二叉搜索树；prev 初始为 Long.MIN_VALUE，
 *         保证 Integer.MIN_VALUE 节点也能通过；重复值（val <= prev）直接判 false。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q04_LeetCode_0098_Validate_Binary_Search_Tree {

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
        public boolean isValidBST(TreeNode root) {
            Deque<TreeNode> stack = new ArrayDeque<>();
            TreeNode cur = root;
            // 用 long 避免节点值为 Integer.MIN_VALUE 时无法比较
            long prev = Long.MIN_VALUE;
            while (cur != null || !stack.isEmpty()) {
                while (cur != null) {
                    stack.push(cur);
                    cur = cur.left;
                }
                cur = stack.pop();
                // 中序必须严格递增
                if (cur.val <= prev) {
                    return false;
                }
                prev = cur.val;
                cur = cur.right;
            }
            return true;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check("示例1 [2,1,3] true",
                sol.isValidBST(build(new Integer[]{2, 1, 3})), true);
        check("示例2 [5,1,4,null,null,3,6] false",
                sol.isValidBST(build(new Integer[]{5, 1, 4, null, null, 3, 6})), false);
        check("跨层违规 [5,4,6,null,null,3,7] false",
                sol.isValidBST(build(new Integer[]{5, 4, 6, null, null, 3, 7})), false);
        check("空树 [] true", sol.isValidBST(build(new Integer[]{})), true);
        check("null root", sol.isValidBST(null), true);
        check("单节点 [1] true", sol.isValidBST(build(new Integer[]{1})), true);
        check("重复值 [1,1] false", sol.isValidBST(build(new Integer[]{1, 1})), false);
        check("重复值 [2,2,2] false", sol.isValidBST(build(new Integer[]{2, 2, 2})), false);
        check("左小右大相同值 [2,1,2] false",
                sol.isValidBST(build(new Integer[]{2, 1, 2})), false);
        check("Integer.MAX_VALUE true",
                sol.isValidBST(build(new Integer[]{Integer.MAX_VALUE})), true);
        check("Integer.MIN_VALUE true",
                sol.isValidBST(build(new Integer[]{Integer.MIN_VALUE})), true);
        check("MIN_VALUE -> MAX_VALUE true",
                sol.isValidBST(build(new Integer[]{Integer.MIN_VALUE, null, Integer.MAX_VALUE})), true);
        check("MAX_VALUE 右孩子同值 false",
                sol.isValidBST(build(new Integer[]{Integer.MAX_VALUE, null, Integer.MAX_VALUE})), false);
        check("负值合法 [-5,-10,-3] true",
                sol.isValidBST(build(new Integer[]{-5, -10, -3})), true);
        check("负值非法 [-5,-3,-10] false",
                sol.isValidBST(build(new Integer[]{-5, -3, -10})), false);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [2,1,3] true",
                brute.isValidBST(build(new Integer[]{2, 1, 3})), true);
        check("[暴力] 示例2 [5,1,4,null,null,3,6] false",
                brute.isValidBST(build(new Integer[]{5, 1, 4, null, null, 3, 6})), false);
        check("[暴力] 跨层违规 [5,4,6,null,null,3,7] false",
                brute.isValidBST(build(new Integer[]{5, 4, 6, null, null, 3, 7})), false);
        check("[暴力] 空树 [] true", brute.isValidBST(build(new Integer[]{})), true);
        check("[暴力] null root", brute.isValidBST(null), true);
        check("[暴力] 单节点 [1] true", brute.isValidBST(build(new Integer[]{1})), true);
        check("[暴力] 重复值 [1,1] false", brute.isValidBST(build(new Integer[]{1, 1})), false);
        check("[暴力] 重复值 [2,2,2] false", brute.isValidBST(build(new Integer[]{2, 2, 2})), false);
        check("[暴力] 左小右大相同值 [2,1,2] false",
                brute.isValidBST(build(new Integer[]{2, 1, 2})), false);
        check("[暴力] Integer.MAX_VALUE true",
                brute.isValidBST(build(new Integer[]{Integer.MAX_VALUE})), true);
        check("[暴力] Integer.MIN_VALUE true",
                brute.isValidBST(build(new Integer[]{Integer.MIN_VALUE})), true);
        check("[暴力] MIN_VALUE -> MAX_VALUE true",
                brute.isValidBST(build(new Integer[]{Integer.MIN_VALUE, null, Integer.MAX_VALUE})), true);
        check("[暴力] MAX_VALUE 右孩子同值 false",
                brute.isValidBST(build(new Integer[]{Integer.MAX_VALUE, null, Integer.MAX_VALUE})), false);
        check("[暴力] 负值合法 [-5,-10,-3] true",
                brute.isValidBST(build(new Integer[]{-5, -10, -3})), true);
        check("[暴力] 负值非法 [-5,-3,-10] false",
                brute.isValidBST(build(new Integer[]{-5, -3, -10})), false);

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

    // 暴力解法：中序遍历把全部值收集到列表，再完整检查是否严格递增（不提前终止）；时间 O(n) / 空间 O(n)
    static class BruteForce {
        public boolean isValidBST(TreeNode root) {
            java.util.List<Integer> vals = new java.util.ArrayList<>();
            collect(root, vals);
            for (int i = 1; i < vals.size(); i++) {
                if (vals.get(i) <= vals.get(i - 1)) {
                    return false;
                }
            }
            return true;
        }

        private void collect(TreeNode node, java.util.List<Integer> vals) {
            if (node == null) {
                return;
            }
            collect(node.left, vals);
            vals.add(node.val);
            collect(node.right, vals);
        }
    }
}
