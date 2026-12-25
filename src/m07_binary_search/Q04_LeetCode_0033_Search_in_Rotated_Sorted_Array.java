/*
 * ============================================================
 * [必做] 0033. Search in Rotated Sorted Array
 * 难度：Medium
 * 链接：https://leetcode.com/problems/search-in-rotated-sorted-array/
 * 模块：07 二分查找
 * 题型标签：旋转数组 · 二分
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：线性扫描找 target → O(n)
 * 2) 优化：二分；mid 处判断哪半段有序（nums[left] <= nums[mid] 则左半有序），
 *          只保留可能包含 target 的那一半
 * 3) 复杂度：时间 O(log n) / 空间 O(1)
 *
 * 不变量：旋转后的数组至少有一半是有序的；每次丢弃不含 target 的一半。
 * 坑：有序侧判断要带等号 nums[left] <= nums[mid]（mid==left 时左半只有一个元素）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m07_binary_search;

public class Q04_LeetCode_0033_Search_in_Rotated_Sorted_Array {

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
                if (nums[left] <= nums[mid]) {
                    // 左半段 [left, mid] 有序
                    if (nums[left] <= target && target < nums[mid]) {
                        right = mid - 1;
                    } else {
                        left = mid + 1;
                    }
                } else {
                    // 右半段 [mid, right] 有序
                    if (nums[mid] < target && target <= nums[right]) {
                        left = mid + 1;
                    } else {
                        right = mid - 1;
                    }
                }
            }
            return -1;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 找到 0", s.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0), 4);
        check("示例2 找不到 3", s.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3), -1);
        check("示例3 单元素命中", s.search(new int[]{1}, 1), 0);
        check("单元素未命中", s.search(new int[]{1}, 0), -1);
        check("两元素旋转 [3,1] 找 1", s.search(new int[]{3, 1}, 1), 1);
        check("两元素旋转 [3,1] 找 3", s.search(new int[]{3, 1}, 3), 0);
        check("两元素旋转 [1,3] 找 3", s.search(new int[]{1, 3}, 3), 1);
        check("未旋转 [1,2,3] 找 2", s.search(new int[]{1, 2, 3}, 2), 1);
        check("命中首元素 [6,7,1,2,3,4,5] 找 6", s.search(new int[]{6, 7, 1, 2, 3, 4, 5}, 6), 0);
        check("命中尾元素 [6,7,1,2,3,4,5] 找 5", s.search(new int[]{6, 7, 1, 2, 3, 4, 5}, 5), 6);
        check("负数旋转 [-1,0,3,5,9,12] 找 -1", s.search(new int[]{-1, 0, 3, 5, 9, 12}, -1), 0);
        summary();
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
