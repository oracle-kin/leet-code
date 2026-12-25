package m10_heap_topk;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Template_Heap {

    // 第 K 大：小根堆，堆大小保持 k
    int kthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : nums) {
            pq.offer(x);
            if (pq.size() > k) pq.poll();
        }
        return pq.peek();
    }

    // 前 K 高频：小根堆按频率排序
    int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : nums) freq.merge(x, 1, Integer::sum);
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(freq.get(a), freq.get(b))
        );
        for (int key : freq.keySet()) {
            pq.offer(key);
            if (pq.size() > k) pq.poll();
        }
        int[] ans = new int[k];
        for (int i = k - 1; i >= 0; i--) ans[i] = pq.poll();
        return ans;
    }

    // 多路归并：小根堆按节点值合并 K 条有序链表
    ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );
        for (ListNode node : lists) {
            if (node != null) pq.offer(node);
        }
        ListNode dummy = new ListNode(0), tail = dummy;
        while (!pq.isEmpty()) {
            ListNode node = pq.poll();
            tail.next = node;
            tail = node;
            if (node.next != null) pq.offer(node.next);
        }
        return dummy.next;
    }

    // 双堆中位数：small 存较小一半（大根堆），large 存较大一半（小根堆）
    static class MedianFinder {
        private final PriorityQueue<Integer> small = new PriorityQueue<>(Collections.reverseOrder());
        private final PriorityQueue<Integer> large = new PriorityQueue<>();

        public void addNum(int num) {
            if (small.isEmpty() || num <= small.peek()) small.offer(num);
            else large.offer(num);
            // 保持 small.size() == large.size() 或 small.size() == large.size() + 1
            if (small.size() > large.size() + 1) large.offer(small.poll());
            else if (large.size() > small.size()) small.offer(large.poll());
        }

        public double findMedian() {
            if (small.size() == large.size()) return (small.peek() + large.peek()) / 2.0;
            return small.peek();
        }
    }

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
}
