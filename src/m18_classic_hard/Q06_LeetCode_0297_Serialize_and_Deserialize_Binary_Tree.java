/*
 * ============================================================
 * [必做] 0297. Serialize and Deserialize Binary Tree
 * 难度：Hard
 * 链接：https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
 * 模块：18 经典hard
 * 题型标签：设计 · 序列化树
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：用层序带 null 标记序列化；反序列化按层重建队列；时间 O(n) / 空间 O(n)。
 * 2) 优化：前序遍历（根-左-右），空节点写 "#"，节点间用逗号分隔；反序列化按同样顺序
 *    递归消费 token（用下标数组作为指针），第一个 token 决定根，之后依次还原左右子树。
 * 3) 复杂度：时间 O(n) / 空间 O(n)（StringBuilder、token 数组与递归栈）
 *
 * 不变量：前序序列中每个非空节点后紧跟其左子树序列、再紧跟其右子树序列；
 * 遇到 "#" 即表示对应子树为空。n 个节点对应 2n+1 个 token。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m18_classic_hard;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q06_LeetCode_0297_Serialize_and_Deserialize_Binary_Tree {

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
    // 提交到 LeetCode 时，把 Codec 类取出并去掉 static；本地调试保留外层包装。
    static class Codec {
        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            StringBuilder sb = new StringBuilder();
            preorder(root, sb);
            return sb.toString();
        }

        private void preorder(TreeNode node, StringBuilder sb) {
            if (node == null) {
                sb.append("#,");
                return;
            }
            sb.append(node.val).append(',');
            preorder(node.left, sb);
            preorder(node.right, sb);
        }

        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            if (data == null || data.isEmpty()) {
                return null;
            }
            String[] tokens = data.split(",");
            int[] idx = {0}; // 用单元素数组当可变下标，随递归消费 token
            return build(tokens, idx);
        }

        private TreeNode build(String[] tokens, int[] idx) {
            if (idx[0] >= tokens.length) {
                return null;
            }
            String token = tokens[idx[0]++];
            if ("#".equals(token)) {
                return null;
            }
            TreeNode node = new TreeNode(Integer.parseInt(token));
            node.left = build(tokens, idx);
            node.right = build(tokens, idx);
            return node;
        }
    }

    public static void main(String[] args) {
        Codec codec = new Codec();
        BruteForce brute = new BruteForce();
        int passed = 0, failed = 0;

        // 题面示例：[1,2,3,null,null,4,5]
        TreeNode ex = new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3, new TreeNode(4), new TreeNode(5)));
        if (roundTrip(codec, ex, "题面示例 [1,2,3,null,null,4,5]")) passed++; else failed++;

        // 边界：空树、单节点、左斜、右斜、负数、int 极值
        if (roundTrip(codec, null, "空树 null")) passed++; else failed++;
        if (roundTrip(codec, new TreeNode(7), "单节点 7")) passed++; else failed++;
        if (roundTrip(codec, new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null),
                "左斜链 1-2-3")) passed++; else failed++;
        if (roundTrip(codec, new TreeNode(1, null, new TreeNode(2, null, new TreeNode(3))),
                "右斜链 1-2-3")) passed++; else failed++;
        if (roundTrip(codec, new TreeNode(-10,
                        new TreeNode(-20), new TreeNode(-30, new TreeNode(0), null)),
                "含 0 与负数")) passed++; else failed++;
        if (roundTrip(codec, new TreeNode(Integer.MIN_VALUE,
                        new TreeNode(Integer.MAX_VALUE), null),
                "int 极值节点")) passed++; else failed++;

        // 反序列化空串、空树编码
        boolean emptyOk = codec.deserialize("") == null;
        System.out.printf("%-36s %s%n", "deserialize(\"\") == null", emptyOk ? "PASS" : "FAIL");
        if (emptyOk) passed++; else failed++;

        String nullEncoded = codec.serialize(null);
        boolean nullOk = nullEncoded != null && !nullEncoded.isEmpty()
                && codec.deserialize(nullEncoded) == null;
        System.out.printf("%-36s encoded=%s %s%n", "null 序列化再反序列化",
                nullEncoded, nullOk ? "PASS" : "FAIL");
        if (nullOk) passed++; else failed++;

        // 反序列化独立验证：给定前序串还原后再次序列化应一致
        String literal = "1,2,#,#,3,4,#,#,5,#,#,";
        boolean literalOk = literal.equals(codec.serialize(codec.deserialize(literal)));
        System.out.printf("%-36s %s%n", "字面量反序列化后重序列化", literalOk ? "PASS" : "FAIL");
        if (literalOk) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍（每次使用全新树实例）
        if (roundTrip(brute, new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3, new TreeNode(4), new TreeNode(5))),
                "题面示例 [1,2,3,null,null,4,5]")) passed++;
        else failed++;
        if (roundTrip(brute, null, "空树 null")) passed++;
        else failed++;
        if (roundTrip(brute, new TreeNode(7), "单节点 7")) passed++;
        else failed++;
        if (roundTrip(brute, new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null),
                "左斜链 1-2-3")) passed++;
        else failed++;
        if (roundTrip(brute, new TreeNode(1, null, new TreeNode(2, null, new TreeNode(3))),
                "右斜链 1-2-3")) passed++;
        else failed++;
        if (roundTrip(brute, new TreeNode(-10,
                        new TreeNode(-20), new TreeNode(-30, new TreeNode(0), null)),
                "含 0 与负数")) passed++;
        else failed++;
        if (roundTrip(brute, new TreeNode(Integer.MIN_VALUE,
                        new TreeNode(Integer.MAX_VALUE), null),
                "int 极值节点")) passed++;
        else failed++;

        boolean bruteEmptyOk = brute.deserialize("") == null;
        System.out.printf("%-36s %s%n", "[暴力] deserialize(\"\") == null",
                bruteEmptyOk ? "PASS" : "FAIL");
        if (bruteEmptyOk) passed++;
        else failed++;

        String bruteNullEncoded = brute.serialize(null);
        boolean bruteNullOk = bruteNullEncoded != null && !bruteNullEncoded.isEmpty()
                && brute.deserialize(bruteNullEncoded) == null;
        System.out.printf("%-36s encoded=%s %s%n", "[暴力] null 序列化再反序列化",
                bruteNullEncoded, bruteNullOk ? "PASS" : "FAIL");
        if (bruteNullOk) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    private static boolean roundTrip(BruteForce brute, TreeNode root, String label) {
        String encoded = brute.serialize(root);
        TreeNode decoded = brute.deserialize(encoded);
        String reEncoded = brute.serialize(decoded);
        boolean ok = encoded != null && !encoded.isEmpty()
                && encoded.equals(reEncoded)
                && sameTree(root, decoded);
        System.out.printf("%-32s encoded=%-28s %s%n", "[暴力] " + label, encoded, ok ? "PASS" : "FAIL");
        return ok;
    }

    private static boolean roundTrip(Codec codec, TreeNode root, String label) {
        String encoded = codec.serialize(root);
        TreeNode decoded = codec.deserialize(encoded);
        String reEncoded = codec.serialize(decoded);
        boolean ok = encoded != null && encoded.equals(reEncoded);
        System.out.printf("%-32s encoded=%-28s %s%n", label, encoded, ok ? "PASS" : "FAIL");
        return ok;
    }

    private static boolean sameTree(TreeNode a, TreeNode b) {
        if (a == null || b == null) {
            return a == b;
        }
        return a.val == b.val && sameTree(a.left, b.left) && sameTree(a.right, b.right);
    }

    // 暴力解法：层序遍历序列化，空节点写 "#"；反序列化用队列按层重建左右孩子。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            if (root == null) {
                return "#,";
            }
            StringBuilder sb = new StringBuilder();
            Deque<TreeNode> queue = new ArrayDeque<>();
            sb.append(root.val).append(',');
            queue.offer(root);
            while (!queue.isEmpty()) {
                TreeNode node = queue.poll();
                if (node.left == null) {
                    sb.append("#,");
                } else {
                    sb.append(node.left.val).append(',');
                    queue.offer(node.left);
                }
                if (node.right == null) {
                    sb.append("#,");
                } else {
                    sb.append(node.right.val).append(',');
                    queue.offer(node.right);
                }
            }
            return sb.toString();
        }

        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            if (data == null || data.isEmpty()) {
                return null;
            }
            String[] tokens = data.split(",");
            if (tokens.length == 0 || "#".equals(tokens[0])) {
                return null;
            }
            TreeNode root = new TreeNode(Integer.parseInt(tokens[0]));
            Deque<TreeNode> queue = new ArrayDeque<>();
            queue.offer(root);
            int idx = 1;
            while (!queue.isEmpty() && idx < tokens.length) {
                TreeNode node = queue.poll();
                if (idx < tokens.length && !"#".equals(tokens[idx])) {
                    node.left = new TreeNode(Integer.parseInt(tokens[idx]));
                    queue.offer(node.left);
                }
                idx++;
                if (idx < tokens.length && !"#".equals(tokens[idx])) {
                    node.right = new TreeNode(Integer.parseInt(tokens[idx]));
                    queue.offer(node.right);
                }
                idx++;
            }
            return root;
        }
    }
}
