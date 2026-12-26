/*
 * ============================================================
 * [必做] 0023. Merge k Sorted Lists
 * 难度：Hard
 * 链接：https://leetcode.com/problems/merge-k-sorted-lists/
 * 模块：10 堆与TopK
 * 题型标签：多路归并 · 堆
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：收集所有节点值，排序后重新建链表 → O(N log N)
 * 2) 优化：小根堆存每条非空链表的当前头节点，每次弹出最小节点并推进该链表 → O(N log k)
 * 3) 复杂度：时间 O(N log k) / 空间 O(k) 堆空间（输出链表额外 O(N)）
 *
 * 不变量：堆中是每条链表尚未合并的第一个节点；堆顶即所有剩余节点中的最小值。
 * 坑：lists 可能为空数组或包含 null；dummy 哨兵简化头节点处理，最后 tail.next 置空。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m10_heap_topk;

import java.util.*;

public class Q05_LeetCode_0023_Merge_k_Sorted_Lists {

    private static int passed = 0;
    private static int failed = 0;

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode mergeKLists(ListNode[] lists) {
            if (lists == null || lists.length == 0) {
                return null;
            }
            PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
            for (ListNode head : lists) {
                if (head != null) {
                    minHeap.offer(head);
                }
            }
            ListNode dummy = new ListNode(0);
            ListNode tail = dummy;
            while (!minHeap.isEmpty()) {
                ListNode cur = minHeap.poll();
                tail.next = cur;
                tail = cur;
                // 当前链表的下一个节点继续参与多路归并
                if (cur.next != null) {
                    minHeap.offer(cur.next);
                }
            }
            tail.next = null;
            return dummy.next;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example",
                s.mergeKLists(new ListNode[]{
                        build(new int[]{1, 4, 5}),
                        build(new int[]{1, 3, 4}),
                        build(new int[]{2, 6})
                }),
                new int[]{1, 1, 2, 3, 4, 4, 5, 6});
        check("empty array", s.mergeKLists(new ListNode[]{}), new int[]{});
        check("only empty list", s.mergeKLists(new ListNode[]{null}), new int[]{});
        check("mixed null lists",
                s.mergeKLists(new ListNode[]{null, build(new int[]{1}), null, build(new int[]{0, 2})}),
                new int[]{0, 1, 2});
        check("single list", s.mergeKLists(new ListNode[]{build(new int[]{-10, -5, 0})}),
                new int[]{-10, -5, 0});
        check("equal values",
                s.mergeKLists(new ListNode[]{
                        build(new int[]{1, 1}),
                        build(new int[]{1}),
                        build(new int[]{1, 1})
                }),
                new int[]{1, 1, 1, 1, 1});

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example",
                brute.mergeKLists(new ListNode[]{
                        build(new int[]{1, 4, 5}),
                        build(new int[]{1, 3, 4}),
                        build(new int[]{2, 6})
                }),
                new int[]{1, 1, 2, 3, 4, 4, 5, 6});
        check("[暴力] empty array", brute.mergeKLists(new ListNode[]{}), new int[]{});
        check("[暴力] only empty list", brute.mergeKLists(new ListNode[]{null}), new int[]{});
        check("[暴力] mixed null lists",
                brute.mergeKLists(new ListNode[]{null, build(new int[]{1}), null, build(new int[]{0, 2})}),
                new int[]{0, 1, 2});
        check("[暴力] single list", brute.mergeKLists(new ListNode[]{build(new int[]{-10, -5, 0})}),
                new int[]{-10, -5, 0});
        check("[暴力] equal values",
                brute.mergeKLists(new ListNode[]{
                        build(new int[]{1, 1}),
                        build(new int[]{1}),
                        build(new int[]{1, 1})
                }),
                new int[]{1, 1, 1, 1, 1});

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：收集所有节点值，排序后重新建链表；时间 O(N log N) / 空间 O(N)
    static class BruteForce {
        public ListNode mergeKLists(ListNode[] lists) {
            List<Integer> vals = new ArrayList<>();
            if (lists != null) {
                for (ListNode head : lists) {
                    for (ListNode cur = head; cur != null; cur = cur.next) {
                        vals.add(cur.val);
                    }
                }
            }
            Collections.sort(vals);
            ListNode dummy = new ListNode(0);
            ListNode tail = dummy;
            for (int v : vals) {
                tail.next = new ListNode(v);
                tail = tail.next;
            }
            return dummy.next;
        }
    }

    private static ListNode build(int[] vals) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : vals) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static void check(String name, ListNode actual, int[] expected) {
        List<Integer> got = toList(actual);
        boolean ok = got.size() == expected.length;
        if (ok) {
            for (int i = 0; i < expected.length; i++) {
                if (got.get(i) != expected[i]) {
                    ok = false;
                    break;
                }
            }
        }
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name
                + " actual=" + got + " expected=" + Arrays.toString(expected));
    }

    private static List<Integer> toList(ListNode head) {
        List<Integer> res = new ArrayList<>();
        ListNode cur = head;
        while (cur != null) {
            res.add(cur.val);
            cur = cur.next;
        }
        return res;
    }
}
