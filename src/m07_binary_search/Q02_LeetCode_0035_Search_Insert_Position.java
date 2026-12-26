/*
 * ============================================================
 * [必做] 0035. Search Insert Position
 * 难度：Easy
 * 链接：https://leetcode.com/problems/search-insert-position/
 * 模块：07 二分查找
 * 题型标签：二分 · 插入位置
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：从左到右找第一个 >= target 的下标，找不到返回 n → O(n)
 * 2) 优化：在 [left, right) 上做 lower_bound 二分，找第一个 >= target 的位置
 * 3) 复杂度：时间 O(log n) / 空间 O(1)
 *
 * 不变量：right 及其右侧元素都 >= target；left 左侧元素都 < target。结束时 left == right 即答案。
 * 坑：right 初始为 n（不是 n-1）；返回 left 直接可为 n（插入到末尾）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m07_binary_search;

public class Q02_LeetCode_0035_Search_Insert_Position {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int searchInsert(int[] nums, int target) {
            int left = 0;
            int right = nums.length; // 左闭右开 [left, right)
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] >= target) {
                    right = mid;     // mid 可能是答案，保留
                } else {
                    left = mid + 1;  // mid 及其左侧都 < target
                }
            }
            return left;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 找到 5", s.searchInsert(new int[]{1, 3, 5, 6}, 5), 2);
        check("示例2 插入 2", s.searchInsert(new int[]{1, 3, 5, 6}, 2), 1);
        check("示例3 插入 7", s.searchInsert(new int[]{1, 3, 5, 6}, 7), 4);
        check("插入 0（最前）", s.searchInsert(new int[]{1, 3, 5, 6}, 0), 0);
        check("单元素小于", s.searchInsert(new int[]{1}, 0), 0);
        check("单元素等于", s.searchInsert(new int[]{1}, 1), 0);
        check("单元素大于", s.searchInsert(new int[]{1}, 2), 1);
        check("空数组", s.searchInsert(new int[]{}, 3), 0);
        check("重复值取第一个", s.searchInsert(new int[]{1, 2, 2, 2, 3}, 2), 1);
        check("负数插入", s.searchInsert(new int[]{-5, -2, 0, 4}, -3), 1);
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 找到 5", brute.searchInsert(new int[]{1, 3, 5, 6}, 5), 2);
        check("[暴力] 示例2 插入 2", brute.searchInsert(new int[]{1, 3, 5, 6}, 2), 1);
        check("[暴力] 示例3 插入 7", brute.searchInsert(new int[]{1, 3, 5, 6}, 7), 4);
        check("[暴力] 插入 0（最前）", brute.searchInsert(new int[]{1, 3, 5, 6}, 0), 0);
        check("[暴力] 单元素小于", brute.searchInsert(new int[]{1}, 0), 0);
        check("[暴力] 单元素等于", brute.searchInsert(new int[]{1}, 1), 0);
        check("[暴力] 单元素大于", brute.searchInsert(new int[]{1}, 2), 1);
        check("[暴力] 空数组", brute.searchInsert(new int[]{}, 3), 0);
        check("[暴力] 重复值取第一个", brute.searchInsert(new int[]{1, 2, 2, 2, 3}, 2), 1);
        check("[暴力] 负数插入", brute.searchInsert(new int[]{-5, -2, 0, 4}, -3), 1);
        summary();
    }

    // 暴力解法：从左到右找第一个 >= target 的下标，找不到返回 n。
    // 时间 O(n) / 空间 O(1)。
    static class BruteForce {
        public int searchInsert(int[] nums, int target) {
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] >= target) {
                    return i;
                }
            }
            return nums.length;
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
