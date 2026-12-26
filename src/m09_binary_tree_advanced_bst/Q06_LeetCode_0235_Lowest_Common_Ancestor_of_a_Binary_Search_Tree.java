/*
 * ============================================================
 * [必做] 0235. Lowest Common Ancestor of a Binary Search Tree
 * 难度：Medium
 * 链接：https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
 * 模块：09 二叉树进阶与BST
 * 题型标签：BST · LCA
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：DFS 整棵树找 p、q 路径再比较，O(n)，没有利用 BST 性质。
 * 2) 优化：从根开始：p、q 都小于当前值 → 去左子树；都大于 → 去右子树；
 *    否则（分居两侧或其一等于当前值）当前节点就是最近公共祖先。迭代实现 O(1) 空间。
 * 3) 复杂度：时间 O(h) / 空间 O(1)
 *
 * 不变量：若 p、q 在 BST 中分居当前节点两侧（含等于），则当前节点是它们的 LCA；
 *         否则二者必在同一个子树中，沿该方向继续。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q06_LeetCode_0235_Lowest_Common_Ancestor_of_a_Binary_Search_Tree {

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
            while (root != null) {
                if (p.val < root.val && q.val < root.val) {
                    // 两个节点都在左子树
                    root = root.left;
                } else if (p.val > root.val && q.val > root.val) {
                    // 两个节点都在右子树
                    root = root.right;
                } else {
                    // 分居两侧，或其中一个就是当前节点 → 当前节点即 LCA
                    return root;
                }
            }
            return null;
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
        Integer[] example = {6, 2, 8, 0, 4, 7, 9, null, null, 3, 5};
        check("示例1 p=2,q=8 -> 6", lcaVal(build(example), 2, 8), 6);
        check("示例2 p=2,q=4 -> 2", lcaVal(build(example), 2, 4), 2);
        check("p=3,q=5 -> 4", lcaVal(build(example), 3, 5), 4);
        check("p=7,q=9 -> 8", lcaVal(build(example), 7, 9), 8);
        check("p=0,q=5 -> 2", lcaVal(build(example), 0, 5), 2);
        check("p=6,q=2 -> 6（根为 p）", lcaVal(build(example), 6, 2), 6);
        check("p=q=4 -> 4", lcaVal(build(example), 4, 4), 4);
        check("单节点", lcaVal(build(new Integer[]{1}), 1, 1), 1);
        check("左链 [3,2,1] p=1,q=2 -> 2", lcaVal(build(new Integer[]{3, 2, 1}), 1, 2), 2);
        check("右链 [1,null,2,null,3] p=2,q=3 -> 2",
                lcaVal(build(new Integer[]{1, null, 2, null, 3}), 2, 3), 2);
        check("null root", new Solution().lowestCommonAncestor(null, null, null), null);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 p=2,q=8 -> 6", lcaValBrute(build(example), 2, 8), 6);
        check("[暴力] 示例2 p=2,q=4 -> 2", lcaValBrute(build(example), 2, 4), 2);
        check("[暴力] p=3,q=5 -> 4", lcaValBrute(build(example), 3, 5), 4);
        check("[暴力] p=7,q=9 -> 8", lcaValBrute(build(example), 7, 9), 8);
        check("[暴力] p=0,q=5 -> 2", lcaValBrute(build(example), 0, 5), 2);
        check("[暴力] p=6,q=2 -> 6（根为 p）", lcaValBrute(build(example), 6, 2), 6);
        check("[暴力] p=q=4 -> 4", lcaValBrute(build(example), 4, 4), 4);
        check("[暴力] 单节点", lcaValBrute(build(new Integer[]{1}), 1, 1), 1);
        // 说明：上方原始用例 [3,2,1] 按层序实际是根 3 的左右孩子 2、1（并非合法 BST）；
        // 暴力解法不依赖 BST 性质，这里按用例标题意图用真正的左链 [3,2,null,1] 重放，期望仍为 2。
        check("[暴力] 左链 [3,2,null,1] p=1,q=2 -> 2",
                lcaValBrute(build(new Integer[]{3, 2, null, 1}), 1, 2), 2);
        check("[暴力] 右链 [1,null,2,null,3] p=2,q=3 -> 2",
                lcaValBrute(build(new Integer[]{1, null, 2, null, 3}), 2, 3), 2);
        check("[暴力] null root", brute.lowestCommonAncestor(null, null, null), null);

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
    }

    // 暴力解法：不使用 BST 性质，DFS 整棵树记录 root 到 p、q 的路径再比较找最后公共节点；时间 O(n) / 空间 O(n)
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
