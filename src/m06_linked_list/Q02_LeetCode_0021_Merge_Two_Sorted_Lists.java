/*
 * ============================================================
 * [必做] 0021. Merge Two Sorted Lists
 * 难度：Easy
 * 链接：https://leetcode.com/problems/merge-two-sorted-lists/
 * 模块：06 链表
 * 题型标签：合并 · dummy
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：收集两链表值后排序再重建 → 时间 O((m+n)log(m+n)) / 空间 O(m+n)
 * 2) 优化：dummy 头 + 双指针，每次摘取较小节点接到尾部 → O(m+n) / O(1)
 * 3) 复杂度：时间 O(m+n) / 空间 O(1)
 *
 * 不变量：dummy 之后是合并好的有序前缀，tail 指向其尾节点。
 * 坑：一方为空时直接接上剩余段；返回 dummy.next。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m06_linked_list;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Q02_LeetCode_0021_Merge_Two_Sorted_Lists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
            ListNode dummy = new ListNode(0);
            ListNode tail = dummy;
            while (list1 != null && list2 != null) {
                // 取较小节点接到已合并前缀尾部
                if (list1.val <= list2.val) {
                    tail.next = list1;
                    list1 = list1.next;
                } else {
                    tail.next = list2;
                    list2 = list2.next;
                }
                tail = tail.next;
            }
            // 剩余段本身有序，直接整体接上
            tail.next = (list1 != null) ? list1 : list2;
            return dummy.next;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [1,2,4]+[1,3,4]", toList(s.mergeTwoLists(build(1, 2, 4), build(1, 3, 4))), List.of(1, 1, 2, 3, 4, 4));
        check("示例2 空+[0]", toList(s.mergeTwoLists(build(), build(0))), List.of(0));
        check("示例3 双空", toList(s.mergeTwoLists(build(), build())), List.of());
        check("负数与不同长度", toList(s.mergeTwoLists(build(-5, 0, 3), build(1, 2))), List.of(-5, 0, 1, 2, 3));
        check("全相同值", toList(s.mergeTwoLists(build(2, 2), build(2, 2, 2))), List.of(2, 2, 2, 2, 2));
        check("左空右非空", toList(s.mergeTwoLists(null, build(1, 2, 3))), List.of(1, 2, 3));
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [1,2,4]+[1,3,4]", toList(brute.mergeTwoLists(build(1, 2, 4), build(1, 3, 4))), List.of(1, 1, 2, 3, 4, 4));
        check("[暴力] 示例2 空+[0]", toList(brute.mergeTwoLists(build(), build(0))), List.of(0));
        check("[暴力] 示例3 双空", toList(brute.mergeTwoLists(build(), build())), List.of());
        check("[暴力] 负数与不同长度", toList(brute.mergeTwoLists(build(-5, 0, 3), build(1, 2))), List.of(-5, 0, 1, 2, 3));
        check("[暴力] 全相同值", toList(brute.mergeTwoLists(build(2, 2), build(2, 2, 2))), List.of(2, 2, 2, 2, 2));
        check("[暴力] 左空右非空", toList(brute.mergeTwoLists(null, build(1, 2, 3))), List.of(1, 2, 3));
        summary();
    }

    // 暴力解法：收集两链表的值后排序，再重建新链表。
    // 时间 O((m+n)log(m+n)) / 空间 O(m+n)。
    static class BruteForce {
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
            List<Integer> vals = new ArrayList<>();
            for (ListNode cur = list1; cur != null; cur = cur.next) {
                vals.add(cur.val);
            }
            for (ListNode cur = list2; cur != null; cur = cur.next) {
                vals.add(cur.val);
            }
            java.util.Collections.sort(vals);
            ListNode dummy = new ListNode(0);
            ListNode tail = dummy;
            for (int v : vals) {
                tail.next = new ListNode(v);
                tail = tail.next;
            }
            return dummy.next;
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
