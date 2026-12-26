/*
 * ============================================================
 * [必做] 0206. Reverse Linked List
 * 难度：Easy
 * 链接：https://leetcode.com/problems/reverse-linked-list/
 * 模块：06 链表
 * 题型标签：反转 · 三指针
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：把节点依次压栈，再弹出重建链表 → 时间 O(n) / 空间 O(n)
 * 2) 优化：迭代三指针 prev/cur/next，逐个把 cur.next 指回 prev → 空间 O(1)
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：prev 是已反转部分的头，cur 是待反转部分的头。
 * 坑：先保存 cur.next 再改指针；返回 prev（结束时 cur 为 null）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m06_linked_list;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Q01_LeetCode_0206_Reverse_Linked_List {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode reverseList(ListNode head) {
            ListNode prev = null; // 已反转部分的头
            ListNode cur = head;  // 待反转部分的头
            while (cur != null) {
                // 先保存后继，再断开并指回 prev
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
        check("示例1 [1,2,3,4,5]", toList(s.reverseList(build(1, 2, 3, 4, 5))), List.of(5, 4, 3, 2, 1));
        check("示例2 [1,2]", toList(s.reverseList(build(1, 2))), List.of(2, 1));
        check("单节点 [1]", toList(s.reverseList(build(1))), List.of(1));
        check("空链表", toList(s.reverseList(null)), List.of());
        check("重复值 [1,1,2]", toList(s.reverseList(build(1, 1, 2))), List.of(2, 1, 1));
        check("负数 [-3,-1,-2]", toList(s.reverseList(build(-3, -1, -2))), List.of(-2, -1, -3));
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [1,2,3,4,5]", toList(brute.reverseList(build(1, 2, 3, 4, 5))), List.of(5, 4, 3, 2, 1));
        check("[暴力] 示例2 [1,2]", toList(brute.reverseList(build(1, 2))), List.of(2, 1));
        check("[暴力] 单节点 [1]", toList(brute.reverseList(build(1))), List.of(1));
        check("[暴力] 空链表", toList(brute.reverseList(null)), List.of());
        check("[暴力] 重复值 [1,1,2]", toList(brute.reverseList(build(1, 1, 2))), List.of(2, 1, 1));
        check("[暴力] 负数 [-3,-1,-2]", toList(brute.reverseList(build(-3, -1, -2))), List.of(-2, -1, -3));
        summary();
    }

    // 暴力解法：把节点依次压栈，再弹出重建链表。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public ListNode reverseList(ListNode head) {
            java.util.ArrayDeque<ListNode> stack = new java.util.ArrayDeque<>();
            for (ListNode cur = head; cur != null; cur = cur.next) {
                stack.push(cur);
            }
            ListNode newHead = null;
            ListNode tail = null;
            while (!stack.isEmpty()) {
                ListNode node = stack.pop();
                node.next = null;
                if (newHead == null) {
                    newHead = node;
                } else {
                    tail.next = node;
                }
                tail = node;
            }
            return newHead;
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
        int limit = 10000; // 防止实现成环时死循环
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
