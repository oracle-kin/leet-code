/*
 * ============================================================
 * [选做] 0148. Sort List
 * 难度：Medium
 * 链接：https://leetcode.com/problems/sort-list/
 * 模块：06 链表
 * 题型标签：归并排序 · 链表
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：把节点值收集到数组，排序后写回链表 → 时间 O(n log n) / 空间 O(n)
 * 2) 优化：自底向上归并排序：按 step=1,2,4... 切分链表，每对相邻有序段归并，dummy 串起结果 → 空间 O(1)
 * 3) 复杂度：时间 O(n log n) / 空间 O(1)（额外空间，递归栈也为 O(1)）
 *
 * 不变量：每轮开始前，链表按长度 step 分段且每段内部有序；归并后得到长度 2*step 的有序段。
 * 坑：split 要切断左段尾部，否则会重复遍历；归并后要把 prev 移到合并段尾再接下一对。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m06_linked_list;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Q10_LeetCode_0148_Sort_List {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode sortList(ListNode head) {
            if (head == null || head.next == null) {
                return head;
            }
            // 统计长度
            int n = 0;
            for (ListNode p = head; p != null; p = p.next) {
                n++;
            }

            ListNode dummy = new ListNode(0);
            dummy.next = head;

            // 自底向上：step 为每段长度，1 -> 2 -> 4 -> ...
            for (int step = 1; step < n; step *= 2) {
                ListNode prev = dummy;
                ListNode cur = dummy.next;
                while (cur != null) {
                    ListNode left = cur;
                    ListNode right = split(left, step); // 切出长度 step 的左段
                    cur = split(right, step);           // 切出长度 step 的右段，cur 指向剩余部分
                    prev = merge(left, right, prev);    // 归并并接到 prev
                }
            }
            return dummy.next;
        }

        // 从 head 起保留前 step 个节点，返回剩余部分（并在第 step 个节点后断开）
        private ListNode split(ListNode head, int step) {
            if (head == null) {
                return null;
            }
            ListNode cur = head;
            for (int i = 1; i < step && cur.next != null; i++) {
                cur = cur.next;
            }
            ListNode rest = cur.next;
            cur.next = null;
            return rest;
        }

        // 归并 left、right，接到 prev 之后，返回合并段的尾节点
        private ListNode merge(ListNode left, ListNode right, ListNode prev) {
            while (left != null && right != null) {
                if (left.val <= right.val) {
                    prev.next = left;
                    left = left.next;
                } else {
                    prev.next = right;
                    right = right.next;
                }
                prev = prev.next;
            }
            prev.next = (left != null) ? left : right;
            // 移到合并段末尾，供下一对拼接
            while (prev.next != null) {
                prev = prev.next;
            }
            return prev;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        ListNode a = build(4, 2, 1, 3);
        check("示例1 [4,2,1,3]", toList(s.sortList(a)), List.of(1, 2, 3, 4));

        ListNode b = build(-1, 5, 3, 4, 0);
        check("示例2 [-1,5,3,4,0]", toList(s.sortList(b)), List.of(-1, 0, 3, 4, 5));

        check("空链表", toList(s.sortList(null)), List.of());

        ListNode single = build(1);
        check("单节点 [1]", toList(s.sortList(single)), List.of(1));

        ListNode pair = build(2, 1);
        check("逆序双节点 [2,1]", toList(s.sortList(pair)), List.of(1, 2));

        ListNode sorted = build(1, 2, 3, 4);
        check("已有序 [1,2,3,4]", toList(s.sortList(sorted)), List.of(1, 2, 3, 4));

        ListNode reversed = build(5, 4, 3, 2, 1);
        check("完全逆序 [5,4,3,2,1]", toList(s.sortList(reversed)), List.of(1, 2, 3, 4, 5));

        ListNode dup = build(3, 3, 3);
        check("全相同 [3,3,3]", toList(s.sortList(dup)), List.of(3, 3, 3));

        ListNode odd = build(7, 3, 9, 1, 5);
        check("奇数长度 [7,3,9,1,5]", toList(s.sortList(odd)), List.of(1, 3, 5, 7, 9));

        ListNode ten = build(7, 3, 9, 1, 5, 10, 2, 8, 4, 6);
        check("长度10 [7,3,9,1,5,10,2,8,4,6]", toList(s.sortList(ten)), List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        // 暴力解法：同一批用例再跑一遍（每次构造全新链表）
        BruteForce brute = new BruteForce();

        ListNode ba = build(4, 2, 1, 3);
        check("[暴力] 示例1 [4,2,1,3]", toList(brute.sortList(ba)), List.of(1, 2, 3, 4));

        ListNode bb = build(-1, 5, 3, 4, 0);
        check("[暴力] 示例2 [-1,5,3,4,0]", toList(brute.sortList(bb)), List.of(-1, 0, 3, 4, 5));

        check("[暴力] 空链表", toList(brute.sortList(null)), List.of());

        ListNode bSingle = build(1);
        check("[暴力] 单节点 [1]", toList(brute.sortList(bSingle)), List.of(1));

        ListNode bPair = build(2, 1);
        check("[暴力] 逆序双节点 [2,1]", toList(brute.sortList(bPair)), List.of(1, 2));

        ListNode bSorted = build(1, 2, 3, 4);
        check("[暴力] 已有序 [1,2,3,4]", toList(brute.sortList(bSorted)), List.of(1, 2, 3, 4));

        ListNode bReversed = build(5, 4, 3, 2, 1);
        check("[暴力] 完全逆序 [5,4,3,2,1]", toList(brute.sortList(bReversed)), List.of(1, 2, 3, 4, 5));

        ListNode bDup = build(3, 3, 3);
        check("[暴力] 全相同 [3,3,3]", toList(brute.sortList(bDup)), List.of(3, 3, 3));

        ListNode bOdd = build(7, 3, 9, 1, 5);
        check("[暴力] 奇数长度 [7,3,9,1,5]", toList(brute.sortList(bOdd)), List.of(1, 3, 5, 7, 9));

        ListNode bTen = build(7, 3, 9, 1, 5, 10, 2, 8, 4, 6);
        check("[暴力] 长度10 [7,3,9,1,5,10,2,8,4,6]", toList(brute.sortList(bTen)), List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        summary();
    }

    // 暴力解法：把节点值收集到数组，排序后写回链表。
    // 时间 O(n log n) / 空间 O(n)。
    static class BruteForce {
        public ListNode sortList(ListNode head) {
            List<Integer> vals = new ArrayList<>();
            for (ListNode cur = head; cur != null; cur = cur.next) {
                vals.add(cur.val);
            }
            java.util.Collections.sort(vals);
            int i = 0;
            for (ListNode cur = head; cur != null; cur = cur.next) {
                cur.val = vals.get(i++);
            }
            return head;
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
