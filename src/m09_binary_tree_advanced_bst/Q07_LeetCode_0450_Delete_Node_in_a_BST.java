/*
 * ============================================================
 * [必做] 0450. Delete Node in a BST
 * 难度：Medium
 * 链接：https://leetcode.com/problems/delete-node-in-a-bst/
 * 模块：09 二叉树进阶与BST
 * 题型标签：BST · 删除 · 后继
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：找到目标节点后，重建整棵 BST；实现复杂且没必要。
 * 2) 优化：按 BST 性质向下查找。找到后分三种情况：
 *    - 无左孩子：返回右孩子；无右孩子：返回左孩子；
 *    - 两个孩子：用右子树最小节点（中序后继）替换当前值，再递归删除后继。
 * 3) 复杂度：时间 O(h) / 空间 O(h)（递归栈，最坏 O(n)）
 *
 * 不变量：函数返回「删除 key 后的子树根」；用后继替换后，后继节点最多只有右孩子，
 *         递归删除后继退化为简单情况，BST 性质保持不变。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m09_binary_tree_advanced_bst;

import java.util.*;

public class Q07_LeetCode_0450_Delete_Node_in_a_BST {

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
        public TreeNode deleteNode(TreeNode root, int key) {
            if (root == null) {
                return null;
            }
            if (key < root.val) {
                root.left = deleteNode(root.left, key);
            } else if (key > root.val) {
                root.right = deleteNode(root.right, key);
            } else {
                // 找到目标节点，按孩子数量分情况处理
                if (root.left == null) {
                    return root.right;
                }
                if (root.right == null) {
                    return root.left;
                }
                // 有两个孩子：用右子树最小节点（中序后继）替换
                TreeNode succ = root.right;
                while (succ.left != null) {
                    succ = succ.left;
                }
                root.val = succ.val;
                // 后继至多只有右孩子，递归删除它
                root.right = deleteNode(root.right, succ.val);
            }
            return root;
        }
    }

    private static void checkDeleteBrute(String name, TreeNode root, int key, List<Integer> expected) {
        BruteForce brute = new BruteForce();
        TreeNode res = brute.deleteNode(root, key);
        List<Integer> actual = inorderList(res);
        check("[暴力] " + name + " 中序", actual, expected);
        check("[暴力] " + name + " BST 且 key 不存在", isValidAfterDelete(res, key), true);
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

    // 验证：中序严格递增（即仍为 BST）且 key 已不存在
    private static boolean isValidAfterDelete(TreeNode root, int key) {
        List<Integer> vals = inorderList(root);
        for (int i = 0; i < vals.size(); i++) {
            if (vals.get(i) == key) {
                return false;
            }
            if (i > 0 && vals.get(i) <= vals.get(i - 1)) {
                return false;
            }
        }
        return true;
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

    private static void checkDelete(String name, TreeNode root, int key, List<Integer> expected) {
        Solution sol = new Solution();
        TreeNode res = sol.deleteNode(root, key);
        List<Integer> actual = inorderList(res);
        check(name + " 中序", actual, expected);
        check(name + " BST 且 key 不存在", isValidAfterDelete(res, key), true);
    }

    public static void main(String[] args) {
        Integer[] example = {5, 3, 6, 2, 4, null, 7};
        checkDelete("示例1 删除 3（两孩子）", build(example), 3,
                Arrays.asList(2, 4, 5, 6, 7));
        checkDelete("删除根 5（两孩子）", build(example), 5,
                Arrays.asList(2, 3, 4, 6, 7));
        checkDelete("删除叶子 2", build(example), 2,
                Arrays.asList(3, 4, 5, 6, 7));
        checkDelete("删除叶子 7", build(example), 7,
                Arrays.asList(2, 3, 4, 5, 6));
        checkDelete("key 不存在 0", build(example), 0,
                Arrays.asList(2, 3, 4, 5, 6, 7));
        checkDelete("root 只有左孩子 [5,3]", build(new Integer[]{5, 3}), 5,
                Arrays.asList(3));
        checkDelete("root 只有右孩子 [5,null,3]", build(new Integer[]{5, null, 3}), 5,
                Arrays.asList(3));
        checkDelete("单节点删除", build(new Integer[]{1}), 1, Arrays.asList());
        checkDelete("空树删除", build(new Integer[]{}), 1, Arrays.asList());
        checkDelete("右链删中间 [3,2,null,1] 删 2", build(new Integer[]{3, 2, null, 1}), 2,
                Arrays.asList(1, 3));
        checkDelete("删有右孩子的节点 [5,3,6,null,null,null,7] 删 6",
                build(new Integer[]{5, 3, 6, null, null, null, 7}), 6,
                Arrays.asList(3, 5, 7));

        // 暴力解法：同一批用例再跑一遍（每次重新建树）
        checkDeleteBrute("示例1 删除 3（两孩子）", build(example), 3,
                Arrays.asList(2, 4, 5, 6, 7));
        checkDeleteBrute("删除根 5（两孩子）", build(example), 5,
                Arrays.asList(2, 3, 4, 6, 7));
        checkDeleteBrute("删除叶子 2", build(example), 2,
                Arrays.asList(3, 4, 5, 6, 7));
        checkDeleteBrute("删除叶子 7", build(example), 7,
                Arrays.asList(2, 3, 4, 5, 6));
        checkDeleteBrute("key 不存在 0", build(example), 0,
                Arrays.asList(2, 3, 4, 5, 6, 7));
        checkDeleteBrute("root 只有左孩子 [5,3]", build(new Integer[]{5, 3}), 5,
                Arrays.asList(3));
        checkDeleteBrute("root 只有右孩子 [5,null,3]", build(new Integer[]{5, null, 3}), 5,
                Arrays.asList(3));
        checkDeleteBrute("单节点删除", build(new Integer[]{1}), 1, Arrays.asList());
        checkDeleteBrute("空树删除", build(new Integer[]{}), 1, Arrays.asList());
        checkDeleteBrute("右链删中间 [3,2,null,1] 删 2", build(new Integer[]{3, 2, null, 1}), 2,
                Arrays.asList(1, 3));
        checkDeleteBrute("删有右孩子的节点 [5,3,6,null,null,null,7] 删 6",
                build(new Integer[]{5, 3, 6, null, null, null, 7}), 6,
                Arrays.asList(3, 5, 7));

        System.out.println("===== " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ") =====");
    }

    // 暴力解法：中序收集除 key 外的全部值，再逐个重新插入重建整棵 BST；时间 O(n²) 最坏 / 空间 O(n)
    static class BruteForce {
        public TreeNode deleteNode(TreeNode root, int key) {
            List<Integer> vals = new ArrayList<>();
            collect(root, key, vals);
            TreeNode rebuilt = null;
            for (int val : vals) {
                rebuilt = insert(rebuilt, val);
            }
            return rebuilt;
        }

        private void collect(TreeNode node, int key, List<Integer> vals) {
            if (node == null) {
                return;
            }
            collect(node.left, key, vals);
            if (node.val != key) {
                vals.add(node.val);
            }
            collect(node.right, key, vals);
        }

        private TreeNode insert(TreeNode node, int val) {
            if (node == null) {
                return new TreeNode(val);
            }
            if (val < node.val) {
                node.left = insert(node.left, val);
            } else if (val > node.val) {
                node.right = insert(node.right, val);
            }
            return node;
        }
    }
}
