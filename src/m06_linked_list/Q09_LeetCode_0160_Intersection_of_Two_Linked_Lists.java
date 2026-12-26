/*
 * ============================================================
 * [选做] 0160. Intersection of Two Linked Lists
 * 难度：Easy
 * 链接：https://leetcode.com/problems/intersection-of-two-linked-lists/
 * 模块：06 链表
 * 题型标签：双指针 · 链表对齐
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：HashSet 存 A 的所有节点，遍历 B 找首个出现在集合中的节点 → O(m+n) / O(m)
 * 2) 优化：双指针同时走，走到 null 就切换到另一条链表的头；两指针走过总长度相同，
 *          有交点则会在交点相遇，无交点则同时变为 null → O(1) 空间
 * 3) 复杂度：时间 O(m+n) / 空间 O(1)
 *
 * 不变量：指针 a、b 每轮各走一步，走的路径长度差被「切换头节点」抵消。
 * 坑：按节点引用判断相交，不按值判断；差一节点也可能差很多步，必须用切换头处理长度差。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m06_linked_list;

public class Q09_LeetCode_0160_Intersection_of_Two_Linked_Lists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            if (headA == null || headB == null) {
                return null;
            }
            ListNode a = headA;
            ListNode b = headB;
            // 走到末尾后切到另一条链表头，最终两条路径长度相同
            while (a != b) {
                a = (a == null) ? headB : a.next;
                b = (b == null) ? headA : b.next;
            }
            return a;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        // 示例1: A=[4,1,8,4,5], B=[5,6,1,8,4,5]，从值 8 的节点开始相交
        ListNode shared1 = build(8, 4, 5);
        ListNode a1 = append(build(4, 1), shared1);
        ListNode b1 = append(build(5, 6, 1), shared1);
        checkNode("示例1 交点为 8", s.getIntersectionNode(a1, b1), shared1);

        // 示例2: A=[1,9,1,2,4], B=[3,2,4]，从值 2 的节点开始相交
        ListNode shared2 = build(2, 4);
        ListNode a2 = append(build(1, 9, 1), shared2);
        ListNode b2 = append(build(3), shared2);
        checkNode("示例2 交点为 2", s.getIntersectionNode(a2, b2), shared2);

        // 示例3: 不相交
        ListNode a3 = build(2, 6, 4);
        ListNode b3 = build(1, 5);
        checkNode("示例3 不相交", s.getIntersectionNode(a3, b3), null);

        // 一个为空
        checkNode("A 为空", s.getIntersectionNode(null, build(1, 2)), null);
        checkNode("B 为空", s.getIntersectionNode(build(1, 2), null), null);
        checkNode("双空", s.getIntersectionNode(null, null), null);

        // 两个链表完全共享（同一 head）
        ListNode same = build(1, 2, 3);
        checkNode("共享同一头节点", s.getIntersectionNode(same, same), same);

        // 只在尾节点相交
        ListNode sharedTail = new ListNode(7);
        ListNode a4 = append(build(1, 2), sharedTail);
        ListNode b4 = append(build(3, 4, 5, 6), sharedTail);
        checkNode("尾节点相交", s.getIntersectionNode(a4, b4), sharedTail);

        // 值相同但节点不同，不算相交
        ListNode a5 = build(1, 2, 3);
        ListNode b5 = build(1, 2, 3);
        checkNode("值相同但节点不同", s.getIntersectionNode(a5, b5), null);

        // 长度差较大
        ListNode sharedLong = build(9, 10);
        ListNode a6 = append(build(1, 2, 3, 4, 5, 6), sharedLong);
        ListNode b6 = append(build(7), sharedLong);
        checkNode("长度差较大", s.getIntersectionNode(a6, b6), sharedLong);

        // 暴力解法：同一批用例再跑一遍（每次构造全新节点，共享尾段按引用比较）
        BruteForce brute = new BruteForce();

        ListNode bShared1 = build(8, 4, 5);
        ListNode ba1 = append(build(4, 1), bShared1);
        ListNode bb1 = append(build(5, 6, 1), bShared1);
        checkNode("[暴力] 示例1 交点为 8", brute.getIntersectionNode(ba1, bb1), bShared1);

        ListNode bShared2 = build(2, 4);
        ListNode ba2 = append(build(1, 9, 1), bShared2);
        ListNode bb2 = append(build(3), bShared2);
        checkNode("[暴力] 示例2 交点为 2", brute.getIntersectionNode(ba2, bb2), bShared2);

        checkNode("[暴力] 示例3 不相交", brute.getIntersectionNode(build(2, 6, 4), build(1, 5)), null);
        checkNode("[暴力] A 为空", brute.getIntersectionNode(null, build(1, 2)), null);
        checkNode("[暴力] B 为空", brute.getIntersectionNode(build(1, 2), null), null);
        checkNode("[暴力] 双空", brute.getIntersectionNode(null, null), null);

        ListNode bSame = build(1, 2, 3);
        checkNode("[暴力] 共享同一头节点", brute.getIntersectionNode(bSame, bSame), bSame);

        ListNode bSharedTail = new ListNode(7);
        ListNode ba4 = append(build(1, 2), bSharedTail);
        ListNode bb4 = append(build(3, 4, 5, 6), bSharedTail);
        checkNode("[暴力] 尾节点相交", brute.getIntersectionNode(ba4, bb4), bSharedTail);

        checkNode("[暴力] 值相同但节点不同", brute.getIntersectionNode(build(1, 2, 3), build(1, 2, 3)), null);

        ListNode bSharedLong = build(9, 10);
        ListNode ba6 = append(build(1, 2, 3, 4, 5, 6), bSharedLong);
        ListNode bb6 = append(build(7), bSharedLong);
        checkNode("[暴力] 长度差较大", brute.getIntersectionNode(ba6, bb6), bSharedLong);

        summary();
    }

    // 暴力解法：HashSet 存 A 的所有节点，遍历 B 找首个出现在集合中的节点。
    // 时间 O(m+n) / 空间 O(m)。
    static class BruteForce {
        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            java.util.HashSet<ListNode> nodesA = new java.util.HashSet<>();
            for (ListNode cur = headA; cur != null; cur = cur.next) {
                nodesA.add(cur);
            }
            for (ListNode cur = headB; cur != null; cur = cur.next) {
                if (nodesA.contains(cur)) {
                    return cur;
                }
            }
            return null;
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

    // 把 b 接到 a 的尾部，返回合并后的头
    private static ListNode append(ListNode a, ListNode b) {
        if (a == null) {
            return b;
        }
        ListNode cur = a;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = b;
        return a;
    }

    private static int passed = 0, failed = 0;

    // 相交必须按节点引用比较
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
