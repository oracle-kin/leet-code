/*
 * ============================================================
 * [必做] 0162. Find Peak Element
 * 难度：Medium
 * 链接：https://leetcode.com/problems/find-peak-element/
 * 模块：07 二分查找
 * 题型标签：二分 · 峰值
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：线性扫描找第一个满足 nums[i] > nums[i+1] 的位置（没有则返回末尾）→ O(n)
 * 2) 优化：二分；比较 nums[mid] 与 nums[mid+1]，若 nums[mid] < nums[mid+1] 峰值在右半，
 *          否则在左半（含 mid）
 * 3) 复杂度：时间 O(log n) / 空间 O(1)
 *
 * 不变量：峰值一定在 [left, right] 内；每次朝「上坡」方向收缩区间。
 * 坑：边界视为 -∞，因此端点也可能是峰值；right = mid 而非 mid - 1。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m07_binary_search;

import java.util.Arrays;

public class Q06_LeetCode_0162_Find_Peak_Element {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int findPeakElement(int[] nums) {
            int left = 0;
            int right = nums.length - 1;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] < nums[mid + 1]) {
                    // mid 处于上坡，峰值在右半
                    left = mid + 1;
                } else {
                    // mid 处于下坡或峰顶，峰值在左半（含 mid）
                    right = mid;
                }
            }
            return left;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        checkPeak("示例1 [1,2,3,1] 唯一峰在下标2", new int[]{1, 2, 3, 1}, 2);
        checkPeak("示例2 [1,2,1,3,5,6,4] 任一峰值", new int[]{1, 2, 1, 3, 5, 6, 4}, 5);
        checkPeak("单元素 [1]", new int[]{1}, 0);
        checkPeak("递减 [3,2,1] 峰在首", new int[]{3, 2, 1}, 0);
        checkPeak("递增 [1,2,3] 峰在尾", new int[]{1, 2, 3}, 2);
        checkPeak("双元素递增 [1,2]", new int[]{1, 2}, 1);
        checkPeak("双元素递减 [2,1]", new int[]{2, 1}, 0);
        checkPeak("中间峰 [1,3,2]", new int[]{1, 3, 2}, 1);
        checkPeak("负数 [-2,-1,-3] 峰在下标1", new int[]{-2, -1, -3}, 1);
        checkPeak("多峰 [1,5,4,6,5] 任一峰值", new int[]{1, 5, 4, 6, 5}, 1);
        // 暴力解法：同一批用例再跑一遍（任一合法峰值均通过）
        BruteForce brute = new BruteForce();
        int[] b1 = {1, 2, 3, 1};
        checkPeak("[暴力] 示例1 [1,2,3,1] 唯一峰在下标2", b1, brute.findPeakElement(b1));
        int[] b2 = {1, 2, 1, 3, 5, 6, 4};
        checkPeak("[暴力] 示例2 [1,2,1,3,5,6,4] 任一峰值", b2, brute.findPeakElement(b2));
        int[] b3 = {1};
        checkPeak("[暴力] 单元素 [1]", b3, brute.findPeakElement(b3));
        int[] b4 = {3, 2, 1};
        checkPeak("[暴力] 递减 [3,2,1] 峰在首", b4, brute.findPeakElement(b4));
        int[] b5 = {1, 2, 3};
        checkPeak("[暴力] 递增 [1,2,3] 峰在尾", b5, brute.findPeakElement(b5));
        int[] b6 = {1, 2};
        checkPeak("[暴力] 双元素递增 [1,2]", b6, brute.findPeakElement(b6));
        int[] b7 = {2, 1};
        checkPeak("[暴力] 双元素递减 [2,1]", b7, brute.findPeakElement(b7));
        int[] b8 = {1, 3, 2};
        checkPeak("[暴力] 中间峰 [1,3,2]", b8, brute.findPeakElement(b8));
        int[] b9 = {-2, -1, -3};
        checkPeak("[暴力] 负数 [-2,-1,-3] 峰在下标1", b9, brute.findPeakElement(b9));
        int[] b10 = {1, 5, 4, 6, 5};
        checkPeak("[暴力] 多峰 [1,5,4,6,5] 任一峰值", b10, brute.findPeakElement(b10));
        summary();
    }

    // 暴力解法：线性扫描找第一个满足 nums[i] > nums[i+1] 的位置（没有则返回末尾）。
    // 时间 O(n) / 空间 O(1)。
    static class BruteForce {
        public int findPeakElement(int[] nums) {
            for (int i = 0; i + 1 < nums.length; i++) {
                if (nums[i] > nums[i + 1]) {
                    return i;
                }
            }
            return nums.length - 1;
        }
    }

    // 校验返回值确实是峰值（多峰时任意峰值均合法）
    private static void checkPeak(String label, int[] nums, int idx) {
        boolean ok = idx >= 0 && idx < nums.length;
        if (ok && idx > 0) {
            ok = nums[idx] > nums[idx - 1];
        }
        if (ok && idx + 1 < nums.length) {
            ok = nums[idx] > nums[idx + 1];
        }
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " | " + label
                + " | idx=" + idx + " nums=" + Arrays.toString(nums));
    }

    private static int passed = 0, failed = 0;

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILURES: " + failed + ", passed: " + passed);
    }
}
