/*
 * ============================================================
 * [选做] 0004. Median of Two Sorted Arrays
 * 难度：Hard
 * 链接：https://leetcode.com/problems/median-of-two-sorted-arrays/
 * 模块：18 经典hard
 * 题型标签：二分 · 两个有序数组中位数
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：合并两个有序数组取中位数；时间 O(m+n) / 空间 O(m+n) 或 O(1)。
 * 2) 优化：在较短数组上二分划分点 i，另一数组划分点 j = (m+n+1)/2 - i；
 *    满足 maxLeft1 <= minRight2 且 maxLeft2 <= minRight1 时划分合法：
 *    奇数取左半最大，偶数取左半最大与右半最小的平均。越界用 ±∞ 哨兵。
 * 3) 复杂度：时间 O(log(min(m, n))) / 空间 O(1)
 *
 * 不变量：二分区间 [left, right] 内总存在合法划分；合法划分使得左半元素个数恰好为
 * (m+n+1)/2，且左边全部 <= 右边全部。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m18_classic_hard;

public class Q07_LeetCode_0004_Median_of_Two_Sorted_Arrays {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public double findMedianSortedArrays(int[] nums1, int[] nums2) {
            // 保证在更短的数组上二分，使 j 的越界风险更小、复杂度为 log(min)
            if (nums1.length > nums2.length) {
                return findMedianSortedArrays(nums2, nums1);
            }
            int m = nums1.length, n = nums2.length;
            int left = 0, right = m;
            int half = (m + n + 1) / 2; // 左半部分应有的元素个数（偶数时偏大 1 个不影响）
            while (left <= right) {
                int i = left + (right - left) / 2; // nums1 取 i 个到左半
                int j = half - i;                  // nums2 取 j 个到左半
                int maxLeft1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
                int minRight1 = (i == m) ? Integer.MAX_VALUE : nums1[i];
                int maxLeft2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
                int minRight2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

                if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {
                    // 划分合法：左半全部 <= 右半
                    if (((m + n) & 1) == 1) {
                        return Math.max(maxLeft1, maxLeft2);
                    }
                    // 用 long 求和避免 int 极值相加溢出
                    long sum = (long) Math.max(maxLeft1, maxLeft2) + Math.min(minRight1, minRight2);
                    return sum / 2.0;
                } else if (maxLeft1 > minRight2) {
                    // nums1 左半取得太多，i 左移
                    right = i - 1;
                } else {
                    // nums1 左半取得太少，i 右移
                    left = i + 1;
                }
            }
            throw new IllegalArgumentException("Input arrays are not sorted");
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        BruteForce brute = new BruteForce();
        int passed = 0, failed = 0;

        // 题面示例
        if (check(solution.findMedianSortedArrays(new int[]{1, 3}, new int[]{2}),
                2.0, "[1,3], [2]")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}),
                2.5, "[1,2], [3,4]")) passed++; else failed++;

        // 边界：一个数组为空、全相同、负数、极值、长度悬殊
        if (check(solution.findMedianSortedArrays(new int[]{}, new int[]{1}),
                1.0, "[], [1]")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{2}, new int[]{}),
                2.0, "[2], []")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{1, 2, 3, 4, 5}, new int[]{}),
                3.0, "[1..5], []")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{0, 0}, new int[]{0, 0}),
                0.0, "[0,0], [0,0]")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{1, 1, 1}, new int[]{1, 1, 1}),
                1.0, "全 1")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{1, 3}, new int[]{2, 4, 5}),
                3.0, "[1,3], [2,4,5]")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{-5, -3, -1}, new int[]{2, 4}),
                -1.0, "[-5,-3,-1], [2,4]")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{-5, -3}, new int[]{2, 4}),
                -0.5, "[-5,-3], [2,4] 偶数长度负数")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4, 5, 6}),
                3.5, "[1,2], [3,4,5,6] 长度悬殊")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, new int[]{0}),
                0.0, "int 极值 + [0]")) passed++; else failed++;
        if (check(solution.findMedianSortedArrays(new int[]{1, 2, 3}, new int[]{4, 5, 6}),
                3.5, "[1,2,3], [4,5,6]")) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍
        if (check(brute.findMedianSortedArrays(new int[]{1, 3}, new int[]{2}),
                2.0, "[暴力] [1,3], [2]")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}),
                2.5, "[暴力] [1,2], [3,4]")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{}, new int[]{1}),
                1.0, "[暴力] [], [1]")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{2}, new int[]{}),
                2.0, "[暴力] [2], []")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{1, 2, 3, 4, 5}, new int[]{}),
                3.0, "[暴力] [1..5], []")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{0, 0}, new int[]{0, 0}),
                0.0, "[暴力] [0,0], [0,0]")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{1, 1, 1}, new int[]{1, 1, 1}),
                1.0, "[暴力] 全 1")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{1, 3}, new int[]{2, 4, 5}),
                3.0, "[暴力] [1,3], [2,4,5]")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{-5, -3, -1}, new int[]{2, 4}),
                -1.0, "[暴力] [-5,-3,-1], [2,4]")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{-5, -3}, new int[]{2, 4}),
                -0.5, "[暴力] [-5,-3], [2,4] 偶数长度负数")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4, 5, 6}),
                3.5, "[暴力] [1,2], [3,4,5,6] 长度悬殊")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, new int[]{0}),
                0.0, "[暴力] int 极值 + [0]")) passed++;
        else failed++;
        if (check(brute.findMedianSortedArrays(new int[]{1, 2, 3}, new int[]{4, 5, 6}),
                3.5, "[暴力] [1,2,3], [4,5,6]")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 暴力解法：合并两个有序数组到新数组，再按总长度奇偶取中位数。
    // 时间 O(m+n) / 空间 O(m+n)。
    static class BruteForce {
        public double findMedianSortedArrays(int[] nums1, int[] nums2) {
            int m = nums1.length, n = nums2.length;
            int total = m + n;
            if (total == 0) {
                return 0.0;
            }
            int[] merged = new int[total];
            int i = 0, j = 0, k = 0;
            while (i < m && j < n) {
                merged[k++] = nums1[i] <= nums2[j] ? nums1[i++] : nums2[j++];
            }
            while (i < m) {
                merged[k++] = nums1[i++];
            }
            while (j < n) {
                merged[k++] = nums2[j++];
            }
            if ((total & 1) == 1) {
                return merged[total / 2];
            }
            // 用 long 求和避免 int 极值相加溢出
            long sum = (long) merged[total / 2 - 1] + merged[total / 2];
            return sum / 2.0;
        }
    }

    private static boolean check(double actual, double expected, String label) {
        boolean ok = Math.abs(actual - expected) < 1e-9; // 浮点比较用 epsilon
        System.out.printf("%-34s actual=%-6.2f expected=%-6.2f %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        return ok;
    }
}
