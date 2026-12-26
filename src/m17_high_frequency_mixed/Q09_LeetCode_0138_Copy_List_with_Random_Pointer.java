/*
 * ============================================================
 * [必做] 0138. Copy List with Random Pointer
 * 难度：Medium
 * 链接：https://leetcode.com/problems/copy-list-with-random-pointer/
 * 模块：17 高频混合
 * 题型标签：链表 · 随机指针
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：HashMap<Node, Node> 记录原节点 -> 新节点，两趟遍历分别建 next 和 random → O(n) / O(n) 空间。
 * 2) 优化：原地穿插：把新节点插到对应原节点之后（原1 -> 新1 -> 原2 -> 新2 ...）；
 *          此时 cur.next 就是新节点，cur.random.next 就是 random 对应的新节点；最后拆成两条链。
 * 3) 复杂度：时间 O(n) / 空间 O(1)（不额外开哈希表）。
 *
 * 不变量：穿插阶段结束后，对任意原节点 p：p.next 是它的拷贝，p.next.next 是下一个原节点；
 *        因此 p.random.next 恰好是 p.random 的拷贝。
 * 坑：p.random == null 时不能访问 .next；拆链时注意保存下一个原节点；
 *     空链表直接返回 null；random 可以指向自身或任意节点，穿插后都成立。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public class Q09_LeetCode_0138_Copy_List_with_Random_Pointer {

    static class Node {
        int val;
        Node next;
        Node random;
        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }
    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public Node copyRandomList(Node head) {
            if (head == null) {
                return null;
            }

            // 1. 在每个原节点后插入它的拷贝：A -> A' -> B -> B' -> ...
            for (Node cur = head; cur != null; cur = cur.next.next) {
                Node copy = new Node(cur.val);
                copy.next = cur.next;
                cur.next = copy;
            }

            // 2. 设置 random：原节点的 random 指向 r，则其拷贝的 random 应指向 r 的拷贝 r.next
            for (Node cur = head; cur != null; cur = cur.next.next) {
                if (cur.random != null) {
                    cur.next.random = cur.random.next;
                }
            }

            // 3. 拆成原链表与拷贝链表，恢复原链表 next
            Node newHead = head.next;
            for (Node cur = head; cur != null; ) {
                Node copy = cur.next;
                Node nextOrig = copy.next;
                cur.next = nextOrig;
                copy.next = (nextOrig == null) ? null : nextOrig.next;
                cur = nextOrig;
            }
            return newHead;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例：[[7,null],[13,0],[11,4],[10,2],[1,0]]
        checkCopy(solution, new int[]{7, 13, 11, 10, 1}, new int[]{-1, 0, 4, 2, 0},
                "示例 5 节点");
        checkCopy(solution, null, null, "空链表");
        checkCopy(solution, new int[]{1}, new int[]{0}, "单节点 random 指向自身");
        checkCopy(solution, new int[]{5}, new int[]{-1}, "单节点 random=null");
        checkCopy(solution, new int[]{1, 2}, new int[]{1, 0}, "两节点交叉 random");
        checkCopy(solution, new int[]{1, 2}, new int[]{-1, 0}, "两节点单 random");
        checkCopy(solution, new int[]{1, 1, 2}, new int[]{-1, 0, 1}, "重复值 + 共享 random");
        checkCopy(solution, new int[]{3, 3, 3}, new int[]{2, 2, 2}, "全相同值全指向末尾");

        // 暴力解法：同一批用例再跑一遍（每次重新构造原链表）
        BruteForce brute = new BruteForce();
        checkCopy(brute, new int[]{7, 13, 11, 10, 1}, new int[]{-1, 0, 4, 2, 0},
                "[暴力] 示例 5 节点");
        checkCopy(brute, null, null, "[暴力] 空链表");
        checkCopy(brute, new int[]{1}, new int[]{0}, "[暴力] 单节点 random 指向自身");
        checkCopy(brute, new int[]{5}, new int[]{-1}, "[暴力] 单节点 random=null");
        checkCopy(brute, new int[]{1, 2}, new int[]{1, 0}, "[暴力] 两节点交叉 random");
        checkCopy(brute, new int[]{1, 2}, new int[]{-1, 0}, "[暴力] 两节点单 random");
        checkCopy(brute, new int[]{1, 1, 2}, new int[]{-1, 0, 1}, "[暴力] 重复值 + 共享 random");
        checkCopy(brute, new int[]{3, 3, 3}, new int[]{2, 2, 2}, "[暴力] 全相同值全指向末尾");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    /** 按 expectedVals / expectedRandom（-1 表示 null）构造原链表，校验原链表未变且拷贝是深拷贝。 */
    private static void checkCopy(Solution solution, int[] expectedVals, int[] expectedRandom, String label) {
        Node head = build(expectedVals, expectedRandom);
        Node copy = solution.copyRandomList(head);
        boolean ok = true;
        StringBuilder detail = new StringBuilder();

        if (expectedVals == null) {
            ok = (copy == null);
        } else {
            List<Node> orig = collect(head);
            List<Node> cp = collect(copy);
            if (orig.size() != expectedVals.length || cp.size() != expectedVals.length) {
                ok = false;
                detail.append("size mismatch; ");
            } else {
                Map<Node, Integer> origIndex = new IdentityHashMap<>();
                Map<Node, Integer> copyIndex = new IdentityHashMap<>();
                for (int i = 0; i < expectedVals.length; i++) {
                    origIndex.put(orig.get(i), i);
                    copyIndex.put(cp.get(i), i);
                }
                // 拷贝节点必须是全新对象且互不相同
                for (Node node : cp) {
                    if (origIndex.containsKey(node) || cp.indexOf(node) != copyIndex.get(node)) {
                        ok = false;
                        detail.append("shared identity; ");
                        break;
                    }
                }
                for (int i = 0; i < expectedVals.length && ok; i++) {
                    if (cp.get(i).val != expectedVals[i]) {
                        ok = false;
                        detail.append("val@").append(i).append("; ");
                    }
                    // 拷贝 next 链条
                    Node expectedNext = (i + 1 < expectedVals.length) ? cp.get(i + 1) : null;
                    if (cp.get(i).next != expectedNext) {
                        ok = false;
                        detail.append("next@").append(i).append("; ");
                    }
                    // 原链表未被破坏：值、next、random 映射均保持
                    if (orig.get(i).val != expectedVals[i]) {
                        ok = false;
                        detail.append("origVal@").append(i).append("; ");
                    }
                    Node expectedOrigNext = (i + 1 < expectedVals.length) ? orig.get(i + 1) : null;
                    if (orig.get(i).next != expectedOrigNext) {
                        ok = false;
                        detail.append("origNext@").append(i).append("; ");
                    }
                    int r = expectedRandom[i];
                    Node expectedOrigRandom = (r == -1) ? null : orig.get(r);
                    Node expectedCopyRandom = (r == -1) ? null : cp.get(r);
                    if (orig.get(i).random != expectedOrigRandom) {
                        ok = false;
                        detail.append("origRandom@").append(i).append("; ");
                    }
                    if (cp.get(i).random != expectedCopyRandom) {
                        ok = false;
                        detail.append("copyRandom@").append(i).append("; ");
                    }
                }
            }
        }

        if (ok) passed++;
        else failed++;
        System.out.printf("%-32s %s%n", label, ok ? "PASS" : "FAIL");
        if (!ok) {
            System.out.println("  " + detail);
        }
    }

    /**
     * 暴力解法校验：与 Solution 版本相同的检查逻辑。
     */
    private static void checkCopy(BruteForce brute, int[] expectedVals, int[] expectedRandom, String label) {
        Node head = build(expectedVals, expectedRandom);
        Node copy = brute.copyRandomList(head);
        boolean ok = true;
        StringBuilder detail = new StringBuilder();

        if (expectedVals == null) {
            ok = (copy == null);
        } else {
            List<Node> orig = collect(head);
            List<Node> cp = collect(copy);
            if (orig.size() != expectedVals.length || cp.size() != expectedVals.length) {
                ok = false;
                detail.append("size mismatch; ");
            } else {
                Map<Node, Integer> origIndex = new IdentityHashMap<>();
                Map<Node, Integer> copyIndex = new IdentityHashMap<>();
                for (int i = 0; i < expectedVals.length; i++) {
                    origIndex.put(orig.get(i), i);
                    copyIndex.put(cp.get(i), i);
                }
                for (Node node : cp) {
                    if (origIndex.containsKey(node) || cp.indexOf(node) != copyIndex.get(node)) {
                        ok = false;
                        detail.append("shared identity; ");
                        break;
                    }
                }
                for (int i = 0; i < expectedVals.length && ok; i++) {
                    if (cp.get(i).val != expectedVals[i]) {
                        ok = false;
                        detail.append("val@").append(i).append("; ");
                    }
                    Node expectedNext = (i + 1 < expectedVals.length) ? cp.get(i + 1) : null;
                    if (cp.get(i).next != expectedNext) {
                        ok = false;
                        detail.append("next@").append(i).append("; ");
                    }
                    if (orig.get(i).val != expectedVals[i]) {
                        ok = false;
                        detail.append("origVal@").append(i).append("; ");
                    }
                    Node expectedOrigNext = (i + 1 < expectedVals.length) ? orig.get(i + 1) : null;
                    if (orig.get(i).next != expectedOrigNext) {
                        ok = false;
                        detail.append("origNext@").append(i).append("; ");
                    }
                    int r = expectedRandom[i];
                    Node expectedOrigRandom = (r == -1) ? null : orig.get(r);
                    Node expectedCopyRandom = (r == -1) ? null : cp.get(r);
                    if (orig.get(i).random != expectedOrigRandom) {
                        ok = false;
                        detail.append("origRandom@").append(i).append("; ");
                    }
                    if (cp.get(i).random != expectedCopyRandom) {
                        ok = false;
                        detail.append("copyRandom@").append(i).append("; ");
                    }
                }
            }
        }

        if (ok) passed++; else failed++;
        System.out.printf("%-32s %s%n", label, ok ? "PASS" : "FAIL");
        if (!ok) {
            System.out.println("  " + detail);
        }
    }

    // 暴力解法：HashMap 记录「原节点 -> 新节点」，第二趟遍历填写各新节点的 next 与 random。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public Node copyRandomList(Node head) {
            if (head == null) {
                return null;
            }
            Map<Node, Node> map = new IdentityHashMap<>();
            for (Node cur = head; cur != null; cur = cur.next) {
                map.put(cur, new Node(cur.val));
            }
            for (Node cur = head; cur != null; cur = cur.next) {
                Node copy = map.get(cur);
                copy.next = (cur.next == null) ? null : map.get(cur.next);
                copy.random = (cur.random == null) ? null : map.get(cur.random);
            }
            return map.get(head);
        }
    }

    private static Node build(int[] vals, int[] random) {
        if (vals == null) {
            return null;
        }
        List<Node> nodes = new ArrayList<>();
        for (int v : vals) {
            nodes.add(new Node(v));
        }
        for (int i = 0; i < vals.length; i++) {
            if (i + 1 < vals.length) {
                nodes.get(i).next = nodes.get(i + 1);
            }
            nodes.get(i).random = (random[i] == -1) ? null : nodes.get(random[i]);
        }
        return nodes.get(0);
    }

    private static List<Node> collect(Node head) {
        List<Node> list = new ArrayList<>();
        for (Node cur = head; cur != null; cur = cur.next) {
            list.add(cur);
        }
        return list;
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
