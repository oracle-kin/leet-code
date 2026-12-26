/*
 * ============================================================
 * [必做] 0703. Kth Largest Element in a Stream
 * 难度：Easy
 * 链接：https://leetcode.com/problems/kth-largest-element-in-a-stream/
 * 模块：10 堆与TopK
 * 题型标签：设计 · 小根堆 K 大
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：把所有数存进列表，每次 add 后排序，取第 k 大 → 每次 O(n log n) 或 O(n)
 * 2) 优化：维护大小为 k 的小根堆，只保留最大的 k 个数，堆顶就是当前第 k 大
 * 3) 复杂度：时间 构造 O(n log k)、add O(log k) / 空间 O(k)
 *
 * 不变量：小根堆中始终保存已加入数据里最大的 k 个数，堆顶 = 第 k 大。
 * 坑：初始 nums 长度可能只有 k-1；超过 k 就弹堆顶，保证堆顶是第 k 大而不是最小。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m10_heap_topk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class Q01_LeetCode_0703_Kth_Largest_Element_in_a_Stream {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 KthLargest 类取出并去掉 static；本地调试保留外层包装。
    static class KthLargest {
        private final int k;
        private final PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        public KthLargest(int k, int[] nums) {
            this.k = k;
            for (int x : nums) {
                minHeap.offer(x);
                // 只保留最大的 k 个数，多出的最小值淘汰
                if (minHeap.size() > k) {
                    minHeap.poll();
                }
            }
        }

        public int add(int val) {
            minHeap.offer(val);
            // 加入后若超过 k 个，弹出当前最小，堆顶仍是第 k 大
            if (minHeap.size() > k) {
                minHeap.poll();
            }
            return minHeap.peek();
        }
    }

    public static void main(String[] args) {
        KthLargest k3 = new KthLargest(3, new int[]{4, 5, 8, 2});
        check("example add(3)", k3.add(3), 4);
        check("example add(5)", k3.add(5), 5);
        check("example add(10)", k3.add(10), 5);
        check("example add(9)", k3.add(9), 8);
        check("example add(4)", k3.add(4), 8);

        // 边界：k=1 且初始为空
        KthLargest k1 = new KthLargest(1, new int[]{});
        check("k=1 empty add(-5)", k1.add(-5), -5);
        check("k=1 empty add(3)", k1.add(3), 3);

        // 负数与重复值
        KthLargest k2 = new KthLargest(2, new int[]{0, -1});
        check("k=2 negative add(-2)", k2.add(-2), -1);
        check("k=2 negative add(5)", k2.add(5), 0);

        KthLargest k3Dup = new KthLargest(3, new int[]{5, 5, 5});
        check("duplicates add(5)", k3Dup.add(5), 5);
        check("duplicates add(100)", k3Dup.add(100), 5);
        check("duplicates add(200)", k3Dup.add(200), 5);

        // 暴力解法：同一批用例再跑一遍
        BruteForce b3 = new BruteForce(3, new int[]{4, 5, 8, 2});
        check("[暴力] example add(3)", b3.add(3), 4);
        check("[暴力] example add(5)", b3.add(5), 5);
        check("[暴力] example add(10)", b3.add(10), 5);
        check("[暴力] example add(9)", b3.add(9), 8);
        check("[暴力] example add(4)", b3.add(4), 8);

        BruteForce b1 = new BruteForce(1, new int[]{});
        check("[暴力] k=1 empty add(-5)", b1.add(-5), -5);
        check("[暴力] k=1 empty add(3)", b1.add(3), 3);

        BruteForce b2 = new BruteForce(2, new int[]{0, -1});
        check("[暴力] k=2 negative add(-2)", b2.add(-2), -1);
        check("[暴力] k=2 negative add(5)", b2.add(5), 0);

        BruteForce b3Dup = new BruteForce(3, new int[]{5, 5, 5});
        check("[暴力] duplicates add(5)", b3Dup.add(5), 5);
        check("[暴力] duplicates add(100)", b3Dup.add(100), 5);
        check("[暴力] duplicates add(200)", b3Dup.add(200), 5);

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：列表保存所有数，每次 add 后排序并取第 k 大；add O(n log n) / 空间 O(n)
    static class BruteForce {
        private final int k;
        private final List<Integer> nums = new ArrayList<>();

        public BruteForce(int k, int[] nums) {
            this.k = k;
            for (int x : nums) {
                this.nums.add(x);
            }
        }

        public int add(int val) {
            nums.add(val);
            Collections.sort(nums);
            return nums.get(nums.size() - k);
        }
    }

    private static void check(String name, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + actual + " expected=" + expected);
    }
}
