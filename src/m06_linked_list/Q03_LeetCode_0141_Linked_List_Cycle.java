/*
 * ============================================================
 * [必做] 0141. Linked List Cycle
 * 难度：Easy
 * 链接：https://leetcode.com/problems/linked-list-cycle/
 * 模块：06 链表
 * 题型标签：快慢指针 · 环
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：HashSet 记录访问过的节点，再次遇到即说明有环 → O(n) / O(n)
 * 2) 优化：Floyd 快慢指针，慢走 1 步、快走 2 步，相遇则有环 → O(n) / O(1)
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：若有环，快指针必在环内追上慢指针；若无环，快指针先到达 null。
 * 坑：循环条件同时判 fast != null && fast.next != null，避免空指针。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m06_linked_list;

public class Q03_LeetCode_0141_Linked_List_Cycle {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [3,2,0,-4], pos=1", s.hasCycle(buildCycle(new int[]{3, 2, 0, -4}, 1)), true);
        check("示例2 [1,2], pos=0", s.hasCycle(buildCycle(new int[]{1, 2}, 0)), true);
        check("示例3 [1], pos=-1", s.hasCycle(buildCycle(new int[]{1}, -1)), false);
        check("无环 [1,2,3]", s.hasCycle(buildCycle(new int[]{1, 2, 3}, -1)), false);
        check("空链表", s.hasCycle(null), false);
        check("单节点自环 [1], pos=0", s.hasCycle(buildCycle(new int[]{1}, 0)), true);
        check("尾节点自环 [1,2,3], pos=2", s.hasCycle(buildCycle(new int[]{1, 2, 3}, 2)), true);
        check("双节点成环 [1,2], pos=1", s.hasCycle(buildCycle(new int[]{1, 2}, 1)), true);
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [3,2,0,-4], pos=1", brute.hasCycle(buildCycle(new int[]{3, 2, 0, -4}, 1)), true);
        check("[暴力] 示例2 [1,2], pos=0", brute.hasCycle(buildCycle(new int[]{1, 2}, 0)), true);
        check("[暴力] 示例3 [1], pos=-1", brute.hasCycle(buildCycle(new int[]{1}, -1)), false);
        check("[暴力] 无环 [1,2,3]", brute.hasCycle(buildCycle(new int[]{1, 2, 3}, -1)), false);
        check("[暴力] 空链表", brute.hasCycle(null), false);
        check("[暴力] 单节点自环 [1], pos=0", brute.hasCycle(buildCycle(new int[]{1}, 0)), true);
        check("[暴力] 尾节点自环 [1,2,3], pos=2", brute.hasCycle(buildCycle(new int[]{1, 2, 3}, 2)), true);
        check("[暴力] 双节点成环 [1,2], pos=1", brute.hasCycle(buildCycle(new int[]{1, 2}, 1)), true);
        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean hasCycle(ListNode head) {
            ListNode slow = head;
            ListNode fast = head;
            // 无环时 fast 先走到末尾，直接返回 false
            while (fast != null && fast.next != null) {
                slow = slow.next;       // 慢指针走 1 步
                fast = fast.next.next;  // 快指针走 2 步
                if (slow == fast) {
                    return true;
                }
            }
            return false;
        }
    }

    // 暴力解法：HashSet 记录访问过的节点，再次遇到即说明有环。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public boolean hasCycle(ListNode head) {
            java.util.HashSet<ListNode> seen = new java.util.HashSet<>();
            for (ListNode cur = head; cur != null; cur = cur.next) {
                if (!seen.add(cur)) {
                    return true;
                }
            }
            return false;
        }
    }

    // pos >= 0 时把尾节点接到下标为 pos 的节点；pos = -1 表示无环
    private static ListNode buildCycle(int[] vals, int pos) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : vals) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        ListNode head = dummy.next;
        if (pos >= 0) {
            ListNode entry = head;
            for (int i = 0; i < pos; i++) {
                entry = entry.next;
            }
            tail.next = entry;
        }
        return head;
    }

    private static int passed = 0, failed = 0;

    private static void check(String label, boolean actual, boolean expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " | " + label + " | actual=" + actual + " expected=" + expected);
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILURES: " + failed + ", passed: " + passed);
    }
}
