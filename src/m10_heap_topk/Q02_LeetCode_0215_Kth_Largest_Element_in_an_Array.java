/*
 * ============================================================
 * [必做] 0215. Kth Largest Element in an Array
 * 难度：Medium
 * 链接：https://leetcode.com/problems/kth-largest-element-in-an-array/
 * 模块：10 堆与TopK
 * 题型标签：Top-K · 小根堆/快选
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：数组排序后取 nums[n-k] → O(n log n)
 * 2) 优化：三路划分快速选择（随机 pivot），把第 k 大转成升序下标 n-k；重复元素一次全归位
 * 3) 复杂度：时间 平均 O(n)、最坏 O(n²)（随机 pivot 极难触发） / 空间 O(1) 迭代实现
 *
 * 不变量：每轮三路划分后，[lo, lt-1] < pivot，[lt, gt] == pivot，[gt+1, hi] > pivot。
 * 坑：全相等数组用普通两路快选会退化成 O(n²)，三路划分可处理；k 是第 k 大，别忘转下标 n-k。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m10_heap_topk;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Q02_LeetCode_0215_Kth_Largest_Element_in_an_Array {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int findKthLargest(int[] nums, int k) {
            // 升序第 n-k 个即第 k 大
            int target = nums.length - k;
            int lo = 0, hi = nums.length - 1;
            while (lo <= hi) {
                int pivot = nums[ThreadLocalRandom.current().nextInt(lo, hi + 1)];
                int[] range = partition3(nums, lo, hi, pivot);
                if (target < range[0]) {
                    hi = range[0] - 1;
                } else if (target > range[1]) {
                    lo = range[1] + 1;
                } else {
                    // target 落在等于 pivot 的区间，直接就是答案
                    return nums[target];
                }
            }
            return nums[target];
        }

        // 荷兰国旗三路划分：< pivot | == pivot | > pivot
        private int[] partition3(int[] a, int lo, int hi, int pivot) {
            int lt = lo, i = lo, gt = hi;
            while (i <= gt) {
                if (a[i] < pivot) {
                    swap(a, lt++, i++);
                } else if (a[i] > pivot) {
                    swap(a, i, gt--);
                } else {
                    i++;
                }
            }
            return new int[]{lt, gt};
        }

        private void swap(int[] a, int i, int j) {
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example1 k=2", s.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2), 5);
        check("example2 k=4", s.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4), 4);
        check("single k=1", s.findKthLargest(new int[]{1}, 1), 1);
        check("all equal k=3", s.findKthLargest(new int[]{7, 7, 7, 7}, 3), 7);
        check("negative k=2", s.findKthLargest(new int[]{-1, -5, -3, -2}, 2), -2);
        check("k=n returns min", s.findKthLargest(new int[]{2, 1}, 2), 1);
        check("k=1 returns max", s.findKthLargest(new int[]{2, 1, 9, 4}, 1), 9);
        check("duplicates boundary", s.findKthLargest(new int[]{5, 5, 5, 1, 9}, 2), 5);

        // 随机大数组与排序结果对照
        Random random = new Random(42);
        int n = 2000;
        int[] large = new int[n];
        for (int i = 0; i < n; i++) {
            large[i] = random.nextInt(2001) - 1000;
        }
        int k = 777;
        int[] sorted = large.clone();
        Arrays.sort(sorted);
        check("random n=2000 k=777", s.findKthLargest(large.clone(), k), sorted[n - k]);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example1 k=2", brute.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2), 5);
        check("[暴力] example2 k=4", brute.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4), 4);
        check("[暴力] single k=1", brute.findKthLargest(new int[]{1}, 1), 1);
        check("[暴力] all equal k=3", brute.findKthLargest(new int[]{7, 7, 7, 7}, 3), 7);
        check("[暴力] negative k=2", brute.findKthLargest(new int[]{-1, -5, -3, -2}, 2), -2);
        check("[暴力] k=n returns min", brute.findKthLargest(new int[]{2, 1}, 2), 1);
        check("[暴力] k=1 returns max", brute.findKthLargest(new int[]{2, 1, 9, 4}, 1), 9);
        check("[暴力] duplicates boundary", brute.findKthLargest(new int[]{5, 5, 5, 1, 9}, 2), 5);

        Random random2 = new Random(42);
        int[] large2 = new int[n];
        for (int i = 0; i < n; i++) {
            large2[i] = random2.nextInt(2001) - 1000;
        }
        int[] sorted2 = large2.clone();
        Arrays.sort(sorted2);
        check("[暴力] random n=2000 k=777", brute.findKthLargest(large2, k), sorted2[n - k]);

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：数组升序排序后取 nums[n-k]；时间 O(n log n) / 空间 O(log n)
    static class BruteForce {
        public int findKthLargest(int[] nums, int k) {
            Arrays.sort(nums);
            return nums[nums.length - k];
        }
    }

    private static void check(String name, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + actual + " expected=" + expected);
    }
}
