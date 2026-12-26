/*
 * ============================================================
 * [必做] 0025. Reverse Nodes in k-Group
 * 难度：Hard
 * 链接：https://leetcode.com/problems/reverse-nodes-in-k-group/
 * 模块：18 经典hard
 * 题型标签：链表 · K 个一组
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：把链表值拷进数组，按每 k 个一组反转值再写回；时间 O(n) / 空间 O(n)。
 * 2) 优化：原地分组反转：哨兵 dummy 指向 head；先向后走 k 步确认本组完整，
 *    记录组后第一个节点 groupNext，把 [groupPrev.next, kth] 原地反转并接回，
 *    不足 k 个的尾组保持原样。
 * 3) 复杂度：时间 O(n) / 空间 O(1)（迭代写法，无递归栈）
 *
 * 不变量：groupPrev 始终指向当前待处理组的"前一个节点"；反转后旧组头变成组尾，
 * 其 next 指向 groupNext，并成为下一组的 groupPrev。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m18_classic_hard;

import java.util.ArrayList;
import java.util.Arrays;

public class Q05_LeetCode_0025_Reverse_Nodes_in_k_Group {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode reverseKGroup(ListNode head, int k) {
            if (head == null || k <= 1) {
                return head;
            }
            ListNode dummy = new ListNode(0);
            dummy.next = head;
            ListNode groupPrev = dummy;
            while (true) {
                // 从 groupPrev 向后找本组第 k 个节点
                ListNode kth = groupPrev;
                for (int i = 0; i < k && kth != null; i++) {
                    kth = kth.next;
                }
                if (kth == null) {
                    break; // 剩余不足 k 个，保持原样
                }
                ListNode groupNext = kth.next;
                // 原地反转 [groupPrev.next, kth]：prev 从 groupNext 开始，使旧组头最终指向 groupNext
                ListNode prev = groupNext;
                ListNode cur = groupPrev.next;
                while (cur != groupNext) {
                    ListNode next = cur.next;
                    cur.next = prev;
                    prev = cur;
                    cur = next;
                }
                ListNode oldFirst = groupPrev.next;
                groupPrev.next = prev; // prev 此时是原来的 kth，成为新组头
                groupPrev = oldFirst;  // 旧组头变成新组尾，作为下一组的前驱
            }
            return dummy.next;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        BruteForce brute = new BruteForce();
        int passed = 0, failed = 0;

        // 题面示例
        if (check(solution.reverseKGroup(build(1, 2, 3, 4, 5), 2),
                new int[]{2, 1, 4, 3, 5}, "[1,2,3,4,5], k=2")) passed++; else failed++;
        if (check(solution.reverseKGroup(build(1, 2, 3, 4, 5), 3),
                new int[]{3, 2, 1, 4, 5}, "[1,2,3,4,5], k=3")) passed++; else failed++;

        // 边界：k=1、k=n、k>n、空链表、单节点、刚好两组、负数
        if (check(solution.reverseKGroup(build(1, 2, 3, 4, 5), 1),
                new int[]{1, 2, 3, 4, 5}, "k=1 不变")) passed++; else failed++;
        if (check(solution.reverseKGroup(build(1, 2, 3, 4, 5), 5),
                new int[]{5, 4, 3, 2, 1}, "k=n 全反转")) passed++; else failed++;
        if (check(solution.reverseKGroup(build(1, 2, 3, 4, 5), 6),
                new int[]{1, 2, 3, 4, 5}, "k>n 原样")) passed++; else failed++;
        if (check(solution.reverseKGroup(null, 3),
                new int[]{}, "null 空链表")) passed++; else failed++;
        if (check(solution.reverseKGroup(build(1), 2),
                new int[]{1}, "单节点 k=2")) passed++; else failed++;
        if (check(solution.reverseKGroup(build(), 2),
                new int[]{}, "空链表 k=2")) passed++; else failed++;
        if (check(solution.reverseKGroup(build(1, 2, 3, 4), 2),
                new int[]{2, 1, 4, 3}, "[1,2,3,4], k=2 刚好两组")) passed++; else failed++;
        if (check(solution.reverseKGroup(build(-1, -2, -3), 2),
                new int[]{-2, -1, -3}, "负数 [−1,−2,−3], k=2")) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍（每次重新构造链表）
        if (check(brute.reverseKGroup(build(1, 2, 3, 4, 5), 2),
                new int[]{2, 1, 4, 3, 5}, "[暴力] [1,2,3,4,5], k=2")) passed++;
        else failed++;
        if (check(brute.reverseKGroup(build(1, 2, 3, 4, 5), 3),
                new int[]{3, 2, 1, 4, 5}, "[暴力] [1,2,3,4,5], k=3")) passed++;
        else failed++;
        if (check(brute.reverseKGroup(build(1, 2, 3, 4, 5), 1),
                new int[]{1, 2, 3, 4, 5}, "[暴力] k=1 不变")) passed++;
        else failed++;
        if (check(brute.reverseKGroup(build(1, 2, 3, 4, 5), 5),
                new int[]{5, 4, 3, 2, 1}, "[暴力] k=n 全反转")) passed++;
        else failed++;
        if (check(brute.reverseKGroup(build(1, 2, 3, 4, 5), 6),
                new int[]{1, 2, 3, 4, 5}, "[暴力] k>n 原样")) passed++;
        else failed++;
        if (check(brute.reverseKGroup(null, 3),
                new int[]{}, "[暴力] null 空链表")) passed++;
        else failed++;
        if (check(brute.reverseKGroup(build(1), 2),
                new int[]{1}, "[暴力] 单节点 k=2")) passed++;
        else failed++;
        if (check(brute.reverseKGroup(build(), 2),
                new int[]{}, "[暴力] 空链表 k=2")) passed++;
        else failed++;
        if (check(brute.reverseKGroup(build(1, 2, 3, 4), 2),
                new int[]{2, 1, 4, 3}, "[暴力] [1,2,3,4], k=2 刚好两组")) passed++;
        else failed++;
        if (check(brute.reverseKGroup(build(-1, -2, -3), 2),
                new int[]{-2, -1, -3}, "[暴力] 负数 [−1,−2,−3], k=2")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 暴力解法：把链表值拷进 ArrayList，按每 k 个一组反转列表中的值，再写回原链表节点。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public ListNode reverseKGroup(ListNode head, int k) {
            if (head == null || k <= 1) {
                return head;
            }
            ArrayList<Integer> vals = new ArrayList<>();
            for (ListNode cur = head; cur != null; cur = cur.next) {
                vals.add(cur.val);
            }
            for (int start = 0; start + k <= vals.size(); start += k) {
                int l = start, r = start + k - 1;
                while (l < r) {
                    int tmp = vals.get(l);
                    vals.set(l, vals.get(r));
                    vals.set(r, tmp);
                    l++;
                    r--;
                }
            }
            int idx = 0;
            for (ListNode cur = head; cur != null; cur = cur.next) {
                cur.val = vals.get(idx++);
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

    private static int[] toArray(ListNode head) {
        int[] buf = new int[0];
        int size = 0;
        for (ListNode cur = head; cur != null; cur = cur.next) {
            if (size == buf.length) {
                buf = Arrays.copyOf(buf, Math.max(1, buf.length * 2));
            }
            buf[size++] = cur.val;
        }
        return Arrays.copyOf(buf, size);
    }

    private static boolean check(ListNode actual, int[] expected, String label) {
        int[] arr = toArray(actual);
        boolean ok = Arrays.equals(arr, expected);
        System.out.printf("%-32s actual=%s expected=%s %s%n",
                label, Arrays.toString(arr), Arrays.toString(expected), ok ? "PASS" : "FAIL");
        return ok;
    }
}
