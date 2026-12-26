/*
 * ============================================================
 * [必做] 0019. Remove Nth Node From End of List
 * 难度：Medium
 * 链接：https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 * 模块：06 链表
 * 题型标签：dummy · 快慢 · 倒数第 N
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：先遍历求长度 L，再删除正数第 L-n+1 个节点（两次遍历）→ O(n) / O(1)
 * 2) 优化：dummy + 快慢指针，fast 先走 n 步，再与 slow 同步走；fast 到尾时 slow 恰在待删节点前驱 → O(n) / O(1)
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：fast 与 slow 始终相距 n 步；slow 最终指向倒数第 n+1 个节点（待删节点的前驱）。
 * 坑：一定要用 dummy，才能统一删除头节点的情况；n 合法范围为 1..len。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m06_linked_list;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Q05_LeetCode_0019_Remove_Nth_Node_From_End_of_List {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode removeNthFromEnd(ListNode head, int n) {
            // dummy 让删除头节点与删除中间节点走同一套逻辑
            ListNode dummy = new ListNode(0, head);
            ListNode slow = dummy;
            ListNode fast = dummy;
            // fast 先走 n 步，此时 fast 与 slow 相距 n
            for (int i = 0; i < n; i++) {
                fast = fast.next;
            }
            // 同步走到链尾：fast 停在最后一个节点，slow 停在待删节点前驱
            while (fast.next != null) {
                fast = fast.next;
                slow = slow.next;
            }
            slow.next = slow.next.next;
            return dummy.next;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [1,2,3,4,5], n=2", toList(s.removeNthFromEnd(build(1, 2, 3, 4, 5), 2)), List.of(1, 2, 3, 5));
        check("示例2 [1], n=1", toList(s.removeNthFromEnd(build(1), 1)), List.of());
        check("示例3 [1,2], n=1", toList(s.removeNthFromEnd(build(1, 2), 1)), List.of(1));
        check("删除头节点 [1,2,3,4,5], n=5", toList(s.removeNthFromEnd(build(1, 2, 3, 4, 5), 5)), List.of(2, 3, 4, 5));
        check("删除中间 [1,2,3], n=2", toList(s.removeNthFromEnd(build(1, 2, 3), 2)), List.of(1, 3));
        check("删除尾节点 [1,2], n=1", toList(s.removeNthFromEnd(build(1, 2), 1)), List.of(1));
        check("删除头 [1,2], n=2", toList(s.removeNthFromEnd(build(1, 2), 2)), List.of(2));
        check("负数 [ -1,0,1 ], n=2", toList(s.removeNthFromEnd(build(-1, 0, 1), 2)), List.of(-1, 1));
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [1,2,3,4,5], n=2", toList(brute.removeNthFromEnd(build(1, 2, 3, 4, 5), 2)), List.of(1, 2, 3, 5));
        check("[暴力] 示例2 [1], n=1", toList(brute.removeNthFromEnd(build(1), 1)), List.of());
        check("[暴力] 示例3 [1,2], n=1", toList(brute.removeNthFromEnd(build(1, 2), 1)), List.of(1));
        check("[暴力] 删除头节点 [1,2,3,4,5], n=5", toList(brute.removeNthFromEnd(build(1, 2, 3, 4, 5), 5)), List.of(2, 3, 4, 5));
        check("[暴力] 删除中间 [1,2,3], n=2", toList(brute.removeNthFromEnd(build(1, 2, 3), 2)), List.of(1, 3));
        check("[暴力] 删除尾节点 [1,2], n=1", toList(brute.removeNthFromEnd(build(1, 2), 1)), List.of(1));
        check("[暴力] 删除头 [1,2], n=2", toList(brute.removeNthFromEnd(build(1, 2), 2)), List.of(2));
        check("[暴力] 负数 [ -1,0,1 ], n=2", toList(brute.removeNthFromEnd(build(-1, 0, 1), 2)), List.of(-1, 1));
        summary();
    }

    // 暴力解法：先遍历求长度 L，再删除正数第 L-n+1 个节点（两次遍历）。
    // 时间 O(n) / 空间 O(1)。
    static class BruteForce {
        public ListNode removeNthFromEnd(ListNode head, int n) {
            int len = 0;
            for (ListNode cur = head; cur != null; cur = cur.next) {
                len++;
            }
            ListNode dummy = new ListNode(0, head);
            ListNode prev = dummy;
            for (int i = 1; i < len - n + 1; i++) {
                prev = prev.next;
            }
            prev.next = prev.next.next;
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
