/*
 * ============================================================
 * [必做] 0295. Find Median from Data Stream
 * 难度：Hard
 * 链接：https://leetcode.com/problems/find-median-from-data-stream/
 * 模块：10 堆与TopK
 * 题型标签：设计 · 双堆中位数
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：每次 add 后用列表保存并排序，findMedian 取中间位置 → add O(n log n)、findMedian O(1)
 * 2) 优化：大根堆放较小一半，小根堆放较大一半；只调整堆顶，保持两堆大小差不超过 1
 * 3) 复杂度：时间 add O(log n)、findMedian O(1) / 空间 O(n)
 *
 * 不变量：left 中所有元素 <= right 中所有元素；left.size() == right.size() 或 left.size() == right.size() + 1。
 * 坑：两堆顶求和除 2.0，别用整数除法；偶数个取平均，奇数个取 left.peek()。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m10_heap_topk;

import java.util.Collections;
import java.util.PriorityQueue;

public class Q06_LeetCode_0295_Find_Median_from_Data_Stream {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 MedianFinder 类取出并去掉 static；本地调试保留外层包装。
    static class MedianFinder {
        private final PriorityQueue<Integer> left = new PriorityQueue<>(Collections.reverseOrder());
        private final PriorityQueue<Integer> right = new PriorityQueue<>();

        public MedianFinder() {
            // 大根堆 left 存左半（较小的一半），小根堆 right 存右半（较大的一半）
        }

        public void addNum(int num) {
            // 先按与左半最大值的关系入堆，保证左右有序
            if (left.isEmpty() || num <= left.peek()) {
                left.offer(num);
            } else {
                right.offer(num);
            }
            // 调整到 left 比 right 多 0 或 1 个
            if (left.size() > right.size() + 1) {
                right.offer(left.poll());
            } else if (right.size() > left.size()) {
                left.offer(right.poll());
            }
        }

        public double findMedian() {
            if (left.size() == right.size()) {
                return (left.peek() + right.peek()) / 2.0;
            }
            return left.peek();
        }
    }

    public static void main(String[] args) {
        MedianFinder mf = new MedianFinder();
        mf.addNum(1);
        mf.addNum(2);
        check("example median after 1,2", mf.findMedian(), 1.5);
        mf.addNum(3);
        check("example median after 1,2,3", mf.findMedian(), 2.0);

        MedianFinder mf2 = new MedianFinder();
        mf2.addNum(5);
        check("single 5", mf2.findMedian(), 5.0);
        mf2.addNum(15);
        check("add 15 -> 10.0", mf2.findMedian(), 10.0);
        mf2.addNum(1);
        check("add 1 -> 5.0", mf2.findMedian(), 5.0);
        mf2.addNum(3);
        check("add 3 -> 4.0", mf2.findMedian(), 4.0);

        MedianFinder neg = new MedianFinder();
        neg.addNum(-5);
        check("negative single", neg.findMedian(), -5.0);
        neg.addNum(-2);
        check("negative even", neg.findMedian(), -3.5);

        MedianFinder dup = new MedianFinder();
        dup.addNum(2);
        dup.addNum(2);
        dup.addNum(2);
        check("duplicates odd", dup.findMedian(), 2.0);
        dup.addNum(2);
        check("duplicates even", dup.findMedian(), 2.0);

        MedianFinder oddEven = new MedianFinder();
        oddEven.addNum(6);
        check("6 -> 6.0", oddEven.findMedian(), 6.0);
        oddEven.addNum(10);
        check("6,10 -> 8.0", oddEven.findMedian(), 8.0);
        oddEven.addNum(2);
        check("2,6,10 -> 6.0", oddEven.findMedian(), 6.0);
        oddEven.addNum(8);
        check("2,6,8,10 -> 7.0", oddEven.findMedian(), 7.0);

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    private static void check(String name, double actual, double expected) {
        boolean ok = Math.abs(actual - expected) < 1e-9;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + actual + " expected=" + expected);
    }
}
