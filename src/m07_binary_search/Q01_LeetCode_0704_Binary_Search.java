/*
 * ============================================================
 * [必做] 0704. Binary Search
 * 难度：Easy
 * 链接：https://leetcode.com/problems/binary-search/
 * 模块：07 二分查找
 * 题型标签：标准二分 · 左闭右闭
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：从头到尾线性扫描找 target → O(n)
 * 2) 优化：在有序数组上维护闭区间 [left, right]，每次比较 nums[mid] 与 target，丢弃不含 target 的一半
 * 3) 复杂度：时间 O(log n) / 空间 O(1)
 *
 * 不变量：若 target 存在，必在 [left, right] 内；区间为空时结束，返回 -1。
 * 坑：mid 用 left + (right - left) / 2 防溢出；循环条件 left <= right（闭区间）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m07_binary_search;

public class Q01_LeetCode_0704_Binary_Search {

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 找到 9", s.search(new int[]{-1, 0, 3, 5, 9, 12}, 9), 4);
        check("示例2 找不到 2", s.search(new int[]{-1, 0, 3, 5, 9, 12}, 2), -1);
        check("首元素命中", s.search(new int[]{-1, 0, 3, 5, 9, 12}, -1), 0);
        check("尾元素命中", s.search(new int[]{-1, 0, 3, 5, 9, 12}, 12), 5);
        check("小于最小值", s.search(new int[]{-1, 0, 3, 5, 9, 12}, -5), -1);
        check("大于最大值", s.search(new int[]{-1, 0, 3, 5, 9, 12}, 13), -1);
        check("单元素命中", s.search(new int[]{5}, 5), 0);
        check("单元素未命中", s.search(new int[]{5}, 3), -1);
        check("空数组", s.search(new int[]{}, 1), -1);
        check("负数命中", s.search(new int[]{-10, -5, -2, 0}, -5), 1);
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 找到 9", brute.search(new int[]{-1, 0, 3, 5, 9, 12}, 9), 4);
        check("[暴力] 示例2 找不到 2", brute.search(new int[]{-1, 0, 3, 5, 9, 12}, 2), -1);
        check("[暴力] 首元素命中", brute.search(new int[]{-1, 0, 3, 5, 9, 12}, -1), 0);
        check("[暴力] 尾元素命中", brute.search(new int[]{-1, 0, 3, 5, 9, 12}, 12), 5);
        check("[暴力] 小于最小值", brute.search(new int[]{-1, 0, 3, 5, 9, 12}, -5), -1);
        check("[暴力] 大于最大值", brute.search(new int[]{-1, 0, 3, 5, 9, 12}, 13), -1);
        check("[暴力] 单元素命中", brute.search(new int[]{5}, 5), 0);
        check("[暴力] 单元素未命中", brute.search(new int[]{5}, 3), -1);
        check("[暴力] 空数组", brute.search(new int[]{}, 1), -1);
        check("[暴力] 负数命中", brute.search(new int[]{-10, -5, -2, 0}, -5), 1);
        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int search(int[] nums, int target) {
            int left = 0;
            int right = nums.length - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] == target) {
                    return mid;
                }
                if (nums[mid] < target) {
                    left = mid + 1;  // 答案在右半
                } else {
                    right = mid - 1; // 答案在左半
                }
            }
            return -1;
        }
    }

    // 暴力解法：从头到尾线性扫描找 target。
    // 时间 O(n) / 空间 O(1)。
    static class BruteForce {
        public int search(int[] nums, int target) {
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == target) {
                    return i;
                }
            }
            return -1;
        }
    }

    private static int passed = 0, failed = 0;

    private static void check(String label, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " | " + label + " | actual=" + actual + " expected=" + expected);
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILURES: " + failed + ", passed: " + passed);
    }
}
