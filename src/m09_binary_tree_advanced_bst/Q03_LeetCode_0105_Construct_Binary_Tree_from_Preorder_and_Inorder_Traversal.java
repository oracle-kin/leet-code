/*
 * ============================================================
 * [必做] 0105. Construct Binary Tree from Preorder and Inorder Traversal
 * 难度：Medium
 * 链接：https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
 * 模块：09 二叉树进阶与BST
 * 题型标签：构造 · 前序+中序
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：前序首元素为根，在中序中线性查找根的位置切分左右子树，递归构造；O(n^2)。
 * 2) 优化：先用 HashMap 预处理「值 → 中序下标」，每次 O(1) 定位根，结合前序指针全局递增，O(n)。
 * 3) 复杂度：时间 O(n) / 空间 O(n)（HashMap + 递归栈）
 *
 * 不变量：preIdx 始终指向当前子树根在前序中的位置；中序区间 [inL, inR] 恰好对应同一子树。
 * 坑：左右子树递归顺序必须是「先左后右」，否则 preIdx 会错位。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.*;

public class Q03_LeetCode_0105_Construct_Binary_Tree_from_Preorder_and_Inorder_Traversal {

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
        private Map<Integer, Integer> index;
        private int preIdx;

        public TreeNode buildTree(int[] preorder, int[] inorder) {
            if (preorder == null || inorder == null
                    || preorder.length == 0 || preorder.length != inorder.length) {
                return null;
            }
            index = new HashMap<>(inorder.length * 2);
            for (int i = 0; i < inorder.length; i++) {
                index.put(inorder[i], i);
            }
            preIdx = 0;
            return build(preorder, 0, inorder.length - 1);
        }

        private TreeNode build(int[] preorder, int inL, int inR) {
            if (inL > inR) {
                return null;
            }
            // 前序当前指针即子树根
            int rootVal = preorder[preIdx++];
            TreeNode root = new TreeNode(rootVal);
            int mid = index.get(rootVal);
            // 必须先左后右，保持 preIdx 与前序顺序一致
            root.left = build(preorder, inL, mid - 1);
            root.right = build(preorder, mid + 1, inR);
            return root;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] pre1 = {3, 9, 20, 15, 7};
        int[] in1 = {9, 3, 15, 20, 7};
        TreeNode t1 = sol.buildTree(pre1, in1);
        check("示例1 前序", serPre(t1), toList(pre1));
        check("示例1 中序", serIn(t1), toList(in1));
        check("示例1 根=3", t1.val, 3);
        check("示例1 左=9", t1.left.val, 9);
        check("示例1 右=20", t1.right.val, 20);

        int[] pre2 = {1, 2};
        int[] in2 = {2, 1};
        TreeNode t2 = sol.buildTree(pre2, in2);
        check("左链 前序", serPre(t2), toList(pre2));
        check("左链 中序", serIn(t2), toList(in2));
        check("左链 1.left=2", t2.left.val, 2);
        check("左链 1.right=null", t2.right, null);

        int[] pre3 = {-1, -2, -3};
        int[] in3 = {-3, -2, -1};
        TreeNode t3 = sol.buildTree(pre3, in3);
        check("负值 前序", serPre(t3), toList(pre3));
        check("负值 中序", serIn(t3), toList(in3));

        TreeNode t4 = sol.buildTree(new int[]{}, new int[]{});
        check("空数组 -> null", t4, null);
        check("空树 序列化", serPre(t4), Arrays.asList());

        // 单节点
        TreeNode t5 = sol.buildTree(new int[]{7}, new int[]{7});
        check("单节点 前序", serPre(t5), Arrays.asList(7));
        check("单节点 中序", serIn(t5), Arrays.asList(7));

        // 右斜树
        int[] pre6 = {1, 2, 3};
        int[] in6 = {1, 2, 3};
        TreeNode t6 = sol.buildTree(pre6, in6);
        check("右斜 前序", serPre(t6), toList(pre6));
        check("右斜 中序", serIn(t6), toList(in6));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        TreeNode bt1 = brute.buildTree(pre1, in1);
        check("[暴力] 示例1 前序", serPre(bt1), toList(pre1));
        check("[暴力] 示例1 中序", serIn(bt1), toList(in1));
        check("[暴力] 示例1 根=3", bt1.val, 3);
        check("[暴力] 示例1 左=9", bt1.left.val, 9);
        check("[暴力] 示例1 右=20", bt1.right.val, 20);

        TreeNode bt2 = brute.buildTree(pre2, in2);
        check("[暴力] 左链 前序", serPre(bt2), toList(pre2));
        check("[暴力] 左链 中序", serIn(bt2), toList(in2));
        check("[暴力] 左链 1.left=2", bt2.left.val, 2);
        check("[暴力] 左链 1.right=null", bt2.right, null);

        TreeNode bt3 = brute.buildTree(pre3, in3);
        check("[暴力] 负值 前序", serPre(bt3), toList(pre3));
        check("[暴力] 负值 中序", serIn(bt3), toList(in3));

        TreeNode bt4 = brute.buildTree(new int[]{}, new int[]{});
        check("[暴力] 空数组 -> null", bt4, null);
        check("[暴力] 空树 序列化", serPre(bt4), Arrays.asList());

        TreeNode bt5 = brute.buildTree(new int[]{7}, new int[]{7});
        check("[暴力] 单节点 前序", serPre(bt5), Arrays.asList(7));
        check("[暴力] 单节点 中序", serIn(bt5), Arrays.asList(7));

        TreeNode bt6 = brute.buildTree(pre6, in6);
        check("[暴力] 右斜 前序", serPre(bt6), toList(pre6));
        check("[暴力] 右斜 中序", serIn(bt6), toList(in6));

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
    }

    private static void preorder(TreeNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        out.add(node.val);
        preorder(node.left, out);
        preorder(node.right, out);
    }

    private static void inorder(TreeNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        inorder(node.left, out);
        out.add(node.val);
        inorder(node.right, out);
    }

    private static List<Integer> serPre(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        preorder(root, out);
        return out;
    }

    private static List<Integer> serIn(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        inorder(root, out);
        return out;
    }

    private static List<Integer> toList(int[] arr) {
        List<Integer> out = new ArrayList<>(arr.length);
        for (int v : arr) {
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

    // 暴力解法：前序首元素为根，在中序中线性查找根位置切分左右子树并递归构造；时间 O(n²) / 空间 O(n)
    static class BruteForce {
        public TreeNode buildTree(int[] preorder, int[] inorder) {
            if (preorder == null || inorder == null
                    || preorder.length == 0 || preorder.length != inorder.length) {
                return null;
            }
            return build(preorder, inorder, 0, preorder.length - 1, 0, inorder.length - 1);
        }

        private TreeNode build(int[] pre, int[] in, int preL, int preR, int inL, int inR) {
            if (preL > preR || inL > inR) {
                return null;
            }
            int rootVal = pre[preL];
            // 线性扫描中序区间定位根
            int mid = inL;
            while (mid <= inR && in[mid] != rootVal) {
                mid++;
            }
            int leftSize = mid - inL;
            TreeNode root = new TreeNode(rootVal);
            root.left = build(pre, in, preL + 1, preL + leftSize, inL, mid - 1);
            root.right = build(pre, in, preL + leftSize + 1, preR, mid + 1, inR);
            return root;
        }
    }
}
