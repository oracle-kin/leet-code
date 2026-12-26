/*
 * ============================================================
 * [选做] 0173. Binary Search Tree Iterator
 * 难度：Medium
 * 链接：https://leetcode.com/problems/binary-search-tree-iterator/
 * 模块：09 二叉树进阶与BST
 * 题型标签：设计 · BST 迭代器
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：构造时中序遍历把全部值存入数组，next/hasNext 用下标访问；空间 O(n)。
 * 2) 优化：用一个栈模拟中序遍历：构造时把根及一路左链压栈；
 *    next 弹出栈顶（当前最小），再把其右子树的一路左链压栈；hasNext 即栈非空。
 * 3) 复杂度：平均时间 O(1)（每个节点入栈/出栈各一次，均摊 O(1)，单次最坏 O(h)）；
 *            空间 O(h)（栈深度，最坏 O(n)）
 *
 * 不变量：栈中从底到顶按值递减；栈顶永远是「尚未访问的最小节点」。
 *         弹出节点后，它的左子树已全部访问过，只需展开其右子树即可。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.*;

public class Q10_LeetCode_0173_Binary_Search_Tree_Iterator {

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
    // 提交到 LeetCode 时，把 BSTIterator 类取出并去掉 static；本地调试保留外层包装。
    static class BSTIterator {
        private final Deque<TreeNode> stack = new ArrayDeque<>();

        public BSTIterator(TreeNode root) {
            // 初始把根及一路左链压栈，栈顶即最小节点
            pushLeft(root);
        }

        public int next() {
            // 弹出当前最小节点
            TreeNode node = stack.pop();
            // 展开其右子树的一路左链，为后续 next 做准备
            pushLeft(node.right);
            return node.val;
        }

        public boolean hasNext() {
            return !stack.isEmpty();
        }

        private void pushLeft(TreeNode node) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
        }
    }

    private static List<Integer> drainBrute(BruteForce it) {
        List<Integer> out = new ArrayList<>();
        while (it.hasNext()) {
            out.add(it.next());
        }
        return out;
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

    private static List<Integer> drain(BSTIterator it) {
        List<Integer> out = new ArrayList<>();
        while (it.hasNext()) {
            out.add(it.next());
        }
        return out;
    }

    public static void main(String[] args) {
        // 示例：[7,3,15,null,null,9,20]，依次 next 应输出 3,7,9,15,20
        Integer[] example = {7, 3, 15, null, null, 9, 20};
        BSTIterator it = new BSTIterator(build(example));
        check("示例 hasNext 初始", it.hasNext(), true);
        check("示例 next#1", it.next(), 3);
        check("示例 hasNext#2", it.hasNext(), true);
        check("示例 next#2", it.next(), 7);
        check("示例 hasNext#3", it.hasNext(), true);
        check("示例 next#3", it.next(), 9);
        check("示例 hasNext#4", it.hasNext(), true);
        check("示例 next#4", it.next(), 15);
        check("示例 hasNext#5", it.hasNext(), true);
        check("示例 next#5", it.next(), 20);
        check("示例 hasNext 耗尽", it.hasNext(), false);

        // 再次重复调用 hasNext 仍为 false
        check("耗尽后重复 hasNext", it.hasNext(), false);

        // 空树
        BSTIterator emptyIt = new BSTIterator(null);
        check("空树 hasNext", emptyIt.hasNext(), false);
        check("空树 drain", drain(emptyIt), Arrays.asList());

        // 单节点
        BSTIterator singleIt = new BSTIterator(build(new Integer[]{1}));
        check("单节点 hasNext", singleIt.hasNext(), true);
        check("单节点 next", singleIt.next(), 1);
        check("单节点耗尽", singleIt.hasNext(), false);

        // 左斜链 [5,3,null,2] -> 中序 2,3,5
        check("左斜链 中序", drain(new BSTIterator(build(new Integer[]{5, 3, null, 2}))),
                Arrays.asList(2, 3, 5));
        // 右斜链 [1,null,2,null,3] -> 中序 1,2,3
        check("右斜链 中序", drain(new BSTIterator(build(new Integer[]{1, null, 2, null, 3}))),
                Arrays.asList(1, 2, 3));
        // 负值
        check("负值 中序", drain(new BSTIterator(build(new Integer[]{-5, -10, -3}))),
                Arrays.asList(-10, -5, -3));

        // 暴力解法：在全新的 BruteForce 实例上重放完整操作序列
        BruteForce bruteIt = new BruteForce(build(example));
        check("[暴力] 示例 hasNext 初始", bruteIt.hasNext(), true);
        check("[暴力] 示例 next#1", bruteIt.next(), 3);
        check("[暴力] 示例 hasNext#2", bruteIt.hasNext(), true);
        check("[暴力] 示例 next#2", bruteIt.next(), 7);
        check("[暴力] 示例 hasNext#3", bruteIt.hasNext(), true);
        check("[暴力] 示例 next#3", bruteIt.next(), 9);
        check("[暴力] 示例 hasNext#4", bruteIt.hasNext(), true);
        check("[暴力] 示例 next#4", bruteIt.next(), 15);
        check("[暴力] 示例 hasNext#5", bruteIt.hasNext(), true);
        check("[暴力] 示例 next#5", bruteIt.next(), 20);
        check("[暴力] 示例 hasNext 耗尽", bruteIt.hasNext(), false);
        check("[暴力] 耗尽后重复 hasNext", bruteIt.hasNext(), false);

        BruteForce bruteEmptyIt = new BruteForce(null);
        check("[暴力] 空树 hasNext", bruteEmptyIt.hasNext(), false);
        check("[暴力] 空树 drain", drainBrute(bruteEmptyIt), Arrays.asList());

        BruteForce bruteSingleIt = new BruteForce(build(new Integer[]{1}));
        check("[暴力] 单节点 hasNext", bruteSingleIt.hasNext(), true);
        check("[暴力] 单节点 next", bruteSingleIt.next(), 1);
        check("[暴力] 单节点耗尽", bruteSingleIt.hasNext(), false);

        check("[暴力] 左斜链 中序", drainBrute(new BruteForce(build(new Integer[]{5, 3, null, 2}))),
                Arrays.asList(2, 3, 5));
        check("[暴力] 右斜链 中序",
                drainBrute(new BruteForce(build(new Integer[]{1, null, 2, null, 3}))),
                Arrays.asList(1, 2, 3));
        check("[暴力] 负值 中序",
                drainBrute(new BruteForce(build(new Integer[]{-5, -10, -3}))),
                Arrays.asList(-10, -5, -3));

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
    }

    // 暴力解法：构造时中序遍历把全部值存入列表，next/hasNext 用下标访问；时间 O(n) 构造 / O(1) 单次 / 空间 O(n)
    static class BruteForce {
        private final List<Integer> values = new ArrayList<>();
        private int idx;

        public BruteForce(TreeNode root) {
            collect(root);
        }

        private void collect(TreeNode node) {
            if (node == null) {
                return;
            }
            collect(node.left);
            values.add(node.val);
            collect(node.right);
        }

        public int next() {
            return values.get(idx++);
        }

        public boolean hasNext() {
            return idx < values.size();
        }
    }
}
