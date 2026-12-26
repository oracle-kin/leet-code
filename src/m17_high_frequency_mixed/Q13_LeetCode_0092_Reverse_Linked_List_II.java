/*
 * ============================================================
 * [选做] 0092. Reverse Linked List II
 * 难度：Medium
 * 链接：https://leetcode.com/problems/reverse-linked-list-ii/
 * 模块：17 高频混合
 * 题型标签：链表 · 区间反转
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：把区间节点值取出到数组，反转后写回（或拆链重建）→ O(n) 时间 / O(k) 空间，做法不优雅。
 * 2) 优化：加哑节点 dummy，找到 left 的前驱 pre；从 pre.next 开始，用「头插法」把 right-left 个节点
 *          依次移到 pre 之后，一次遍历完成区间反转（不需要单独找区间尾部）。
 * 3) 复杂度：时间 O(n) / 空间 O(1)。
 *
 * 不变量：pre 始终是反转区间的前驱；cur 是当前尚未处理的第一个节点；
 *        每轮把 cur.next 摘下并插到 pre.next（即反转后区间的头部），已处理部分形成逆序。
 * 坑：left == 1 时用 dummy 避免特判头节点；循环次数是 right-left 次；
 *     left == right 时循环 0 次直接返回原链表；right 可能等于链表长度。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q13_LeetCode_0092_Reverse_Linked_List_II {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode reverseBetween(ListNode head, int left, int right) {
            // 哑节点统一处理 left == 1 的情况
            ListNode dummy = new ListNode(0, head);
            // 找 left 的前驱
            ListNode pre = dummy;
            for (int i = 1; i < left; i++) {
                pre = pre.next;
            }

            // 头插法：每轮把 cur 的后继插到 pre 后面
            ListNode cur = pre.next;
            for (int i = 0; i < right - left; i++) {
                ListNode next = cur.next;
                cur.next = next.next;
                next.next = pre.next;
                pre.next = next;
            }
            return dummy.next;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution, new int[]{1, 2, 3, 4, 5}, 2, 4, new int[]{1, 4, 3, 2, 5}, "示例 [2,4]");
        check(solution, new int[]{5}, 1, 1, new int[]{5}, "单节点 [1,1]");

        // 边界：整个链表、头区间、尾区间、单点区间、两节点
        check(solution, new int[]{1, 2}, 1, 2, new int[]{2, 1}, "两节点全反转");
        check(solution, new int[]{1, 2, 3, 4, 5}, 1, 5, new int[]{5, 4, 3, 2, 1}, "全反转 [1,5]");
        check(solution, new int[]{1, 2, 3, 4, 5}, 3, 5, new int[]{1, 2, 5, 4, 3}, "尾区间 [3,5]");
        check(solution, new int[]{1, 2, 3, 4, 5}, 1, 1, new int[]{1, 2, 3, 4, 5}, "头单点 [1,1]");
        check(solution, new int[]{1, 2, 3, 4}, 2, 2, new int[]{1, 2, 3, 4}, "中间单点 [2,2]");
        check(solution, new int[]{1, 2, 3}, 2, 3, new int[]{1, 3, 2}, "尾两点 [2,3]");
        check(solution, new int[]{1, 2, 3, 4}, 1, 3, new int[]{3, 2, 1, 4}, "头区间 [1,3]");
        check(solution, new int[]{1, 2, 3, 4, 5, 6}, 2, 5, new int[]{1, 5, 4, 3, 2, 6}, "中间长区间 [2,5]");

        // 暴力解法：同一批用例再跑一遍（每次构造全新链表）
        BruteForce brute = new BruteForce();
        check(brute, new int[]{1, 2, 3, 4, 5}, 2, 4, new int[]{1, 4, 3, 2, 5}, "[暴力] 示例 [2,4]");
        check(brute, new int[]{5}, 1, 1, new int[]{5}, "[暴力] 单节点 [1,1]");
        check(brute, new int[]{1, 2}, 1, 2, new int[]{2, 1}, "[暴力] 两节点全反转");
        check(brute, new int[]{1, 2, 3, 4, 5}, 1, 5, new int[]{5, 4, 3, 2, 1}, "[暴力] 全反转 [1,5]");
        check(brute, new int[]{1, 2, 3, 4, 5}, 3, 5, new int[]{1, 2, 5, 4, 3}, "[暴力] 尾区间 [3,5]");
        check(brute, new int[]{1, 2, 3, 4, 5}, 1, 1, new int[]{1, 2, 3, 4, 5}, "[暴力] 头单点 [1,1]");
        check(brute, new int[]{1, 2, 3, 4}, 2, 2, new int[]{1, 2, 3, 4}, "[暴力] 中间单点 [2,2]");
        check(brute, new int[]{1, 2, 3}, 2, 3, new int[]{1, 3, 2}, "[暴力] 尾两点 [2,3]");
        check(brute, new int[]{1, 2, 3, 4}, 1, 3, new int[]{3, 2, 1, 4}, "[暴力] 头区间 [1,3]");
        check(brute, new int[]{1, 2, 3, 4, 5, 6}, 2, 5, new int[]{1, 5, 4, 3, 2, 6}, "[暴力] 中间长区间 [2,5]");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(BruteForce brute, int[] input, int left, int right,
                              int[] expected, String label) {
        ListNode head = build(input);
        ListNode actualHead = brute.reverseBetween(head, left, right);
        int[] actual = toArray(actualHead);
        boolean ok = Arrays.equals(actual, expected);
        if (ok) passed++;
        else failed++;
        System.out.printf("%-24s left=%-2d right=%-2d actual=%-18s expected=%-18s %s%n",
                label, left, right, Arrays.toString(actual), Arrays.toString(expected),
                ok ? "PASS" : "FAIL");
    }

    private static void check(Solution solution, int[] input, int left, int right,
                              int[] expected, String label) {
        ListNode head = build(input);
        ListNode actualHead = solution.reverseBetween(head, left, right);
        int[] actual = toArray(actualHead);
        boolean ok = Arrays.equals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.printf("%-24s left=%-2d right=%-2d actual=%-18s expected=%-18s %s%n",
                label, left, right, Arrays.toString(actual), Arrays.toString(expected),
                ok ? "PASS" : "FAIL");
    }

    // 暴力解法：把 [left, right] 区间的节点值收集到数组，反转后写回原节点。
    // 时间 O(n) / 空间 O(k)。
    static class BruteForce {
        public ListNode reverseBetween(ListNode head, int left, int right) {
            List<ListNode> range = new ArrayList<>();
            ListNode cur = head;
            int pos = 1;
            while (cur != null) {
                if (pos >= left && pos <= right) {
                    range.add(cur);
                }
                cur = cur.next;
                pos++;
            }
            int l = 0;
            int r = range.size() - 1;
            while (l < r) {
                int tmp = range.get(l).val;
                range.get(l).val = range.get(r).val;
                range.get(r).val = tmp;
                l++;
                r--;
            }
            return head;
        }
    }

    private static ListNode build(int[] nums) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int num : nums) {
            cur.next = new ListNode(num);
            cur = cur.next;
        }
        return dummy.next;
    }

    private static int[] toArray(ListNode head) {
        int len = 0;
        for (ListNode cur = head; cur != null; cur = cur.next) {
            len++;
        }
        int[] res = new int[len];
        int i = 0;
        for (ListNode cur = head; cur != null; cur = cur.next) {
            res[i++] = cur.val;
        }
        return res;
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
