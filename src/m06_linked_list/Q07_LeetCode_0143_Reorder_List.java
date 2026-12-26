/*
 * ============================================================
 * [必做] 0143. Reorder List
 * 难度：Medium
 * 链接：https://leetcode.com/problems/reorder-list/
 * 模块：06 链表
 * 题型标签：找中点 + 反转 + 合并
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：把节点值存入数组，再按 L0, Ln-1, L1, Ln-2... 顺序重建链表 → O(n) / O(n)
 * 2) 优化：快慢指针找中点 → 反转后半段 → 前半段与反转后的后半段交替合并 → O(1) 空间
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：合并时 second 先接入 first 之后，再接回 first 原来的后继；second 为空即合并完成。
 * 坑：先断开中点（middle.next = null）；偶数个节点时 slow 正好停在前半段末尾。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m06_linked_list;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Q07_LeetCode_0143_Reorder_List {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public void reorderList(ListNode head) {
            // 空或单节点无需重排
            if (head == null || head.next == null) {
                return;
            }

            // 1) 快慢指针找中点：偶数时 slow 停在前半段末尾
            ListNode slow = head;
            ListNode fast = head;
            while (fast.next != null && fast.next.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }

            // 2) 断开并反转后半段
            ListNode second = slow.next;
            slow.next = null;
            second = reverse(second);

            // 3) 交替合并：first 取一个、second 取一个
            ListNode first = head;
            while (second != null) {
                ListNode nextFirst = first.next;
                ListNode nextSecond = second.next;
                first.next = second;
                second.next = nextFirst;
                first = nextFirst;
                second = nextSecond;
            }
        }

        private ListNode reverse(ListNode head) {
            ListNode prev = null;
            ListNode cur = head;
            while (cur != null) {
                ListNode next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }
            return prev;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        ListNode a = build(1, 2, 3, 4);
        s.reorderList(a);
        check("示例1 [1,2,3,4]", toList(a), List.of(1, 4, 2, 3));

        ListNode b = build(1, 2, 3, 4, 5);
        s.reorderList(b);
        check("示例2 [1,2,3,4,5]", toList(b), List.of(1, 5, 2, 4, 3));

        ListNode c = build(1, 2);
        s.reorderList(c);
        check("双节点 [1,2]", toList(c), List.of(1, 2));

        ListNode d = build(1);
        s.reorderList(d);
        check("单节点 [1]", toList(d), List.of(1));

        ListNode e = null;
        s.reorderList(e);
        check("空链表", toList(e), List.of());

        ListNode f = build(1, 1, 2, 2);
        s.reorderList(f);
        check("重复值 [1,1,2,2]", toList(f), List.of(1, 2, 1, 2));

        ListNode g = build(1, 2, 3, 4, 5, 6);
        s.reorderList(g);
        check("偶数长 [1..6]", toList(g), List.of(1, 6, 2, 5, 3, 4));

        ListNode h = build(-3, -2, -1, 0, 1);
        s.reorderList(h);
        check("负数 [ -3,-2,-1,0,1 ]", toList(h), List.of(-3, 1, -2, 0, -1));

        // 暴力解法：同一批用例再跑一遍（每次构造全新链表）
        BruteForce brute = new BruteForce();

        ListNode ba = build(1, 2, 3, 4);
        brute.reorderList(ba);
        check("[暴力] 示例1 [1,2,3,4]", toList(ba), List.of(1, 4, 2, 3));

        ListNode bb = build(1, 2, 3, 4, 5);
        brute.reorderList(bb);
        check("[暴力] 示例2 [1,2,3,4,5]", toList(bb), List.of(1, 5, 2, 4, 3));

        ListNode bc = build(1, 2);
        brute.reorderList(bc);
        check("[暴力] 双节点 [1,2]", toList(bc), List.of(1, 2));

        ListNode bd = build(1);
        brute.reorderList(bd);
        check("[暴力] 单节点 [1]", toList(bd), List.of(1));

        ListNode be = null;
        brute.reorderList(be);
        check("[暴力] 空链表", toList(be), List.of());

        ListNode bf = build(1, 1, 2, 2);
        brute.reorderList(bf);
        check("[暴力] 重复值 [1,1,2,2]", toList(bf), List.of(1, 2, 1, 2));

        ListNode bg = build(1, 2, 3, 4, 5, 6);
        brute.reorderList(bg);
        check("[暴力] 偶数长 [1..6]", toList(bg), List.of(1, 6, 2, 5, 3, 4));

        ListNode bh = build(-3, -2, -1, 0, 1);
        brute.reorderList(bh);
        check("[暴力] 负数 [ -3,-2,-1,0,1 ]", toList(bh), List.of(-3, 1, -2, 0, -1));

        summary();
    }

    // 暴力解法：把节点值存入数组，再按 L0, Ln-1, L1, Ln-2... 顺序写回链表。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public void reorderList(ListNode head) {
            List<Integer> vals = new ArrayList<>();
            for (ListNode cur = head; cur != null; cur = cur.next) {
                vals.add(cur.val);
            }
            int n = vals.size();
            int i = 0;
            for (ListNode cur = head; cur != null; cur = cur.next, i++) {
                cur.val = (i % 2 == 0) ? vals.get(i / 2) : vals.get(n - 1 - i / 2);
            }
        }
    }

    private static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : vals) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static List<Integer> toList(ListNode head) {
        List<Integer> vals = new ArrayList<>();
        ListNode cur = head;
        int limit = 10000; // 防止实现有环时死循环
        while (cur != null && limit-- > 0) {
            vals.add(cur.val);
            cur = cur.next;
        }
        return vals;
    }

    private static int passed = 0, failed = 0;

    private static void check(String label, Object actual, Object expected) {
        boolean ok = Objects.equals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " | " + label + " | actual=" + actual + " expected=" + expected);
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILURES: " + failed + ", passed: " + passed);
    }
}
