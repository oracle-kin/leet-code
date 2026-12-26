/*
 * ============================================================
 * [必做] 0002. Add Two Numbers
 * 难度：Medium
 * 链接：https://leetcode.com/problems/add-two-numbers/
 * 模块：06 链表
 * 题型标签：链表 · 进位
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：把两链表转成整数相加再按位转回链表（链表很长时会溢出）→ 不稳健
 * 2) 优化：dummy + 同步遍历两链表，逐位计算 sum = x + y + carry，建新节点存 sum % 10，carry = sum / 10
 * 3) 复杂度：时间 O(max(m,n)) / 空间 O(1)（不计输出）
 *
 * 不变量：carry 只可能是 0 或 1（最大 9+9+1=19）；缺失位按 0 处理。
 * 坑：循环结束后若 carry == 1 还要补一个尾节点；所以循环条件要带 carry != 0。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m06_linked_list;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Q06_LeetCode_0002_Add_Two_Numbers {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
            ListNode dummy = new ListNode(0);
            ListNode tail = dummy;
            int carry = 0;
            // 只要还有数位或进位，就继续生成节点
            while (l1 != null || l2 != null || carry != 0) {
                int x = (l1 != null) ? l1.val : 0;
                int y = (l2 != null) ? l2.val : 0;
                int sum = x + y + carry;
                carry = sum / 10;
                tail.next = new ListNode(sum % 10);
                tail = tail.next;
                if (l1 != null) l1 = l1.next;
                if (l2 != null) l2 = l2.next;
            }
            return dummy.next;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [2,4,3]+[5,6,4]", toList(s.addTwoNumbers(build(2, 4, 3), build(5, 6, 4))), List.of(7, 0, 8));
        check("示例2 [0]+[0]", toList(s.addTwoNumbers(build(0), build(0))), List.of(0));
        check("连续进位 [9,9,9]+[1]", toList(s.addTwoNumbers(build(9, 9, 9), build(1))), List.of(0, 0, 0, 1));
        check("最高位进位 [5]+[5]", toList(s.addTwoNumbers(build(5), build(5))), List.of(0, 1));
        check("长链进位 [9,9,9,9,9,9,9]+[9,9,9,9]",
                toList(s.addTwoNumbers(build(9, 9, 9, 9, 9, 9, 9), build(9, 9, 9, 9))),
                List.of(8, 9, 9, 9, 0, 0, 0, 1));
        check("不同长度 [1]+[9,9]", toList(s.addTwoNumbers(build(1), build(9, 9))), List.of(0, 0, 1));
        check("无进位 [1,2,3]+[4,5,6]", toList(s.addTwoNumbers(build(1, 2, 3), build(4, 5, 6))), List.of(5, 7, 9));
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [2,4,3]+[5,6,4]", toList(brute.addTwoNumbers(build(2, 4, 3), build(5, 6, 4))), List.of(7, 0, 8));
        check("[暴力] 示例2 [0]+[0]", toList(brute.addTwoNumbers(build(0), build(0))), List.of(0));
        check("[暴力] 连续进位 [9,9,9]+[1]", toList(brute.addTwoNumbers(build(9, 9, 9), build(1))), List.of(0, 0, 0, 1));
        check("[暴力] 最高位进位 [5]+[5]", toList(brute.addTwoNumbers(build(5), build(5))), List.of(0, 1));
        check("[暴力] 长链进位 [9,9,9,9,9,9,9]+[9,9,9,9]",
                toList(brute.addTwoNumbers(build(9, 9, 9, 9, 9, 9, 9), build(9, 9, 9, 9))),
                List.of(8, 9, 9, 9, 0, 0, 0, 1));
        check("[暴力] 不同长度 [1]+[9,9]", toList(brute.addTwoNumbers(build(1), build(9, 9))), List.of(0, 0, 1));
        check("[暴力] 无进位 [1,2,3]+[4,5,6]", toList(brute.addTwoNumbers(build(1, 2, 3), build(4, 5, 6))), List.of(5, 7, 9));
        summary();
    }

    // 暴力解法：把两链表转成整数相加，再按位转回链表（链表很长时会溢出）。
    // 时间 O(m+n) / 空间 O(m+n)。
    static class BruteForce {
        public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
            long a = toNumber(l1);
            long b = toNumber(l2);
            long sum = a + b;
            ListNode dummy = new ListNode(0);
            ListNode tail = dummy;
            do {
                tail.next = new ListNode((int) (sum % 10));
                tail = tail.next;
                sum /= 10;
            } while (sum != 0);
            return dummy.next;
        }

        private long toNumber(ListNode head) {
            long value = 0;
            long place = 1;
            for (ListNode cur = head; cur != null; cur = cur.next) {
                value += cur.val * place;
                place *= 10;
            }
            return value;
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
