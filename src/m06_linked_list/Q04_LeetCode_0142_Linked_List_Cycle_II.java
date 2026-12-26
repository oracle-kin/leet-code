/*
 * ============================================================
 * [必做] 0142. Linked List Cycle II
 * 难度：Medium
 * 链接：https://leetcode.com/problems/linked-list-cycle-ii/
 * 模块：06 链表
 * 题型标签：快慢指针 · 入环点
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：HashSet 记录访问节点，首次重复的节点即入环点 → O(n) / O(n)
 * 2) 优化：Floyd 先判相遇；相遇后一个指针回 head，两者每次走 1 步，再次相遇处即入环点 → O(1) 空间
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：设 head 到入口距离 a，入口到相遇点距离 b，环长 c；
 *        慢走 a+b、快走 a+b+kc 且快=2慢 ⇒ a = kc-b，故 head 与相遇点同步走会在入口相遇。
 * 坑：无环返回 null；第二段必须两个指针都每次只走 1 步。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m06_linked_list;

public class Q04_LeetCode_0142_Linked_List_Cycle_II {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public static void main(String[] args) {
        Solution s = new Solution();

        // 示例1: [3,2,0,-4], pos=1，入环点为值 2 的节点
        ListNode h1 = buildCycle(new int[]{3, 2, 0, -4}, 1);
        checkNode("示例1 入环点为下标1(value=2)", s.detectCycle(h1), h1.next);

        // 示例2: [1,2], pos=0，入环点为 head
        ListNode h2 = buildCycle(new int[]{1, 2}, 0);
        checkNode("示例2 入环点为 head(value=1)", s.detectCycle(h2), h2);

        // 示例3: [1], pos=-1，无环
        checkNode("示例3 无环返回 null", s.detectCycle(buildCycle(new int[]{1}, -1)), null);

        checkNode("空链表", s.detectCycle(null), null);

        // 单节点自环，入环点是自身
        ListNode self = buildCycle(new int[]{1}, 0);
        checkNode("单节点自环", s.detectCycle(self), self);

        // 尾节点自环，入环点是尾节点
        ListNode tailLoop = buildCycle(new int[]{1, 2, 3}, 2);
        checkNode("尾节点自环", s.detectCycle(tailLoop), tailLoop.next.next);

        // 多节点环，入环点在中部
        ListNode midLoop = buildCycle(new int[]{10, 20, 30, 40, 50}, 2);
        checkNode("入环点在下标2(value=30)", s.detectCycle(midLoop), midLoop.next.next);

        checkNode("长链无环", s.detectCycle(buildCycle(new int[]{1, 2, 3, 4, 5, 6}, -1)), null);
        // 暴力解法：同一批用例再跑一遍（每次构造全新链表）
        BruteForce brute = new BruteForce();
        ListNode bh1 = buildCycle(new int[]{3, 2, 0, -4}, 1);
        checkNode("[暴力] 示例1 入环点为下标1(value=2)", brute.detectCycle(bh1), bh1.next);

        ListNode bh2 = buildCycle(new int[]{1, 2}, 0);
        checkNode("[暴力] 示例2 入环点为 head(value=1)", brute.detectCycle(bh2), bh2);

        checkNode("[暴力] 示例3 无环返回 null", brute.detectCycle(buildCycle(new int[]{1}, -1)), null);
        checkNode("[暴力] 空链表", brute.detectCycle(null), null);

        ListNode bSelf = buildCycle(new int[]{1}, 0);
        checkNode("[暴力] 单节点自环", brute.detectCycle(bSelf), bSelf);

        ListNode bTailLoop = buildCycle(new int[]{1, 2, 3}, 2);
        checkNode("[暴力] 尾节点自环", brute.detectCycle(bTailLoop), bTailLoop.next.next);

        ListNode bMidLoop = buildCycle(new int[]{10, 20, 30, 40, 50}, 2);
        checkNode("[暴力] 入环点在下标2(value=30)", brute.detectCycle(bMidLoop), bMidLoop.next.next);

        checkNode("[暴力] 长链无环", brute.detectCycle(buildCycle(new int[]{1, 2, 3, 4, 5, 6}, -1)), null);
        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode detectCycle(ListNode head) {
            ListNode slow = head;
            ListNode fast = head;
            // 第一阶段：Floyd 判环并找到相遇点
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (slow == fast) {
                    // 第二阶段：head 与相遇点同步单步走，再次相遇即入环点
                    ListNode p = head;
                    ListNode q = slow;
                    while (p != q) {
                        p = p.next;
                        q = q.next;
                    }
                    return p;
                }
            }
            return null;
        }
    }

    // 暴力解法：HashSet 记录访问节点，首次重复的节点即入环点。
    // 时间 O(n) / 空间 O(n)。
    static class BruteForce {
        public ListNode detectCycle(ListNode head) {
            java.util.HashSet<ListNode> seen = new java.util.HashSet<>();
            for (ListNode cur = head; cur != null; cur = cur.next) {
                if (!seen.add(cur)) {
                    return cur;
                }
            }
            return null;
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

    // 按节点引用比较，不按值比较
    private static void checkNode(String label, ListNode actual, ListNode expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        String a = (actual == null) ? "null" : ("node(val=" + actual.val + ")");
        String e = (expected == null) ? "null" : ("node(val=" + expected.val + ")");
        System.out.println((ok ? "PASS" : "FAIL") + " | " + label + " | actual=" + a + " expected=" + e);
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILURES: " + failed + ", passed: " + passed);
    }
}
