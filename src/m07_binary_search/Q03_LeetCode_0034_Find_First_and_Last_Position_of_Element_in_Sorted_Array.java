/*
 * ============================================================
 * [必做] 0034. Find First and Last Position of Element in Sorted Array
 * 难度：Medium
 * 链接：https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 * 模块：07 二分查找
 * 题型标签：二分 · 左右边界
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：线性扫描记录 target 第一次与最后一次出现的下标 → O(n)
 * 2) 优化：两次二分：先求 lower_bound 得到 first；校验存在后，再求最后一个 <= target 的下标 last
 * 3) 复杂度：时间 O(log n) / 空间 O(1)
 *
 * 不变量：第一次二分结束时 left 是第一个 >= target 的位置；第二次二分结束时 right 是最后一个 <= target 的位置。
 * 坑：空数组直接返回 {-1,-1}；first 可能等于 n 表示不存在；第二次二分 mid 向上取整防止死循环。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m07_binary_search;

import java.util.Arrays;

public class Q03_LeetCode_0034_Find_First_and_Last_Position_of_Element_in_Sorted_Array {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[] searchRange(int[] nums, int target) {
            int n = nums.length;

            // 1) lower_bound：第一个 >= target 的位置
            int left = 0;
            int right = n - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] >= target) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            int first = left;
            if (first == n || nums[first] != target) {
                return new int[]{-1, -1};
            }

            // 2) 在 [first, n-1] 中找最后一个 <= target 的位置
            left = first;
            right = n - 1;
            while (left <= right) {
                int mid = left + (right - left + 1) / 2; // 向上取整，避免 left+1 时死循环
                if (nums[mid] <= target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return new int[]{first, right};
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [5,7,7,8,8,10], 8", s.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8), new int[]{3, 4});
        check("示例2 [5,7,7,8,8,10], 6", s.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 6), new int[]{-1, -1});
        check("空数组", s.searchRange(new int[]{}, 0), new int[]{-1, -1});
        check("单元素命中", s.searchRange(new int[]{5}, 5), new int[]{0, 0});
        check("单元素未命中", s.searchRange(new int[]{5}, 4), new int[]{-1, -1});
        check("两元素全命中", s.searchRange(new int[]{2, 2}, 2), new int[]{0, 1});
        check("全相同", s.searchRange(new int[]{1, 1, 1}, 1), new int[]{0, 2});
        check("命中首元素", s.searchRange(new int[]{1, 2, 3}, 1), new int[]{0, 0});
        check("命中尾元素", s.searchRange(new int[]{1, 2, 3}, 3), new int[]{2, 2});
        check("负数重复", s.searchRange(new int[]{-3, -3, -1, 0, 0}, -3), new int[]{0, 1});
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [5,7,7,8,8,10], 8", brute.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8), new int[]{3, 4});
        check("[暴力] 示例2 [5,7,7,8,8,10], 6", brute.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 6), new int[]{-1, -1});
        check("[暴力] 空数组", brute.searchRange(new int[]{}, 0), new int[]{-1, -1});
        check("[暴力] 单元素命中", brute.searchRange(new int[]{5}, 5), new int[]{0, 0});
        check("[暴力] 单元素未命中", brute.searchRange(new int[]{5}, 4), new int[]{-1, -1});
        check("[暴力] 两元素全命中", brute.searchRange(new int[]{2, 2}, 2), new int[]{0, 1});
        check("[暴力] 全相同", brute.searchRange(new int[]{1, 1, 1}, 1), new int[]{0, 2});
        check("[暴力] 命中首元素", brute.searchRange(new int[]{1, 2, 3}, 1), new int[]{0, 0});
        check("[暴力] 命中尾元素", brute.searchRange(new int[]{1, 2, 3}, 3), new int[]{2, 2});
        check("[暴力] 负数重复", brute.searchRange(new int[]{-3, -3, -1, 0, 0}, -3), new int[]{0, 1});
        summary();
    }

    // 暴力解法：线性扫描记录 target 第一次与最后一次出现的下标。
    // 时间 O(n) / 空间 O(1)。
    static class BruteForce {
        public int[] searchRange(int[] nums, int target) {
            int first = -1;
            int last = -1;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == target) {
                    if (first == -1) {
                        first = i;
                    }
                    last = i;
                }
            }
            return new int[]{first, last};
        }
    }

    private static int passed = 0, failed = 0;

    private static void check(String label, int[] actual, int[] expected) {
        boolean ok = Arrays.equals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " | " + label
                + " | actual=" + Arrays.toString(actual) + " expected=" + Arrays.toString(expected));
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILURES: " + failed + ", passed: " + passed);
    }
}
