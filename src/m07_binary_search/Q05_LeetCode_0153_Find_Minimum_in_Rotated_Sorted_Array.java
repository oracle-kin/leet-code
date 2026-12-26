/*
 * ============================================================
 * [必做] 0153. Find Minimum in Rotated Sorted Array
 * 难度：Medium
 * 链接：https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 * 模块：07 二分查找
 * 题型标签：旋转数组 · 最小值
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：线性扫描取最小值 → O(n)
 * 2) 优化：二分；比较 nums[mid] 与 nums[right]：若 nums[mid] > nums[right]，
 *          最小值在右半 (mid, right]；否则在 [left, mid]
 * 3) 复杂度：时间 O(log n) / 空间 O(1)
 *
 * 不变量：最小值始终在 [left, right] 内；区间缩到 left == right 时 nums[left] 即答案。
 * 坑：要跟 nums[right] 比而不是 nums[left]；否则 right = mid（mid 仍可能是最小值）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m07_binary_search;

public class Q05_LeetCode_0153_Find_Minimum_in_Rotated_Sorted_Array {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int findMin(int[] nums) {
            int left = 0;
            int right = nums.length - 1;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] > nums[right]) {
                    // mid 在左半上升段，最小值只能在其右侧
                    left = mid + 1;
                } else {
                    // mid 可能是最小值，保留 mid
                    right = mid;
                }
            }
            return nums[left];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [3,4,5,1,2]", s.findMin(new int[]{3, 4, 5, 1, 2}), 1);
        check("示例2 [4,5,6,7,0,1,2]", s.findMin(new int[]{4, 5, 6, 7, 0, 1, 2}), 0);
        check("示例3 未旋转 [11,13,15,17]", s.findMin(new int[]{11, 13, 15, 17}), 11);
        check("双元素旋转 [2,1]", s.findMin(new int[]{2, 1}), 1);
        check("双元素未旋转 [1,2]", s.findMin(new int[]{1, 2}), 1);
        check("单元素 [1]", s.findMin(new int[]{1}), 1);
        check("旋转点在中部 [5,1,3]", s.findMin(new int[]{5, 1, 3}), 1);
        check("旋转点靠后 [2,3,1]", s.findMin(new int[]{2, 3, 1}), 1);
        check("旋转点在首 [5,1,2,3,4]", s.findMin(new int[]{5, 1, 2, 3, 4}), 1);
        check("负数旋转 [0,3,-5,-2,-1]", s.findMin(new int[]{0, 3, -5, -2, -1}), -5);
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [3,4,5,1,2]", brute.findMin(new int[]{3, 4, 5, 1, 2}), 1);
        check("[暴力] 示例2 [4,5,6,7,0,1,2]", brute.findMin(new int[]{4, 5, 6, 7, 0, 1, 2}), 0);
        check("[暴力] 示例3 未旋转 [11,13,15,17]", brute.findMin(new int[]{11, 13, 15, 17}), 11);
        check("[暴力] 双元素旋转 [2,1]", brute.findMin(new int[]{2, 1}), 1);
        check("[暴力] 双元素未旋转 [1,2]", brute.findMin(new int[]{1, 2}), 1);
        check("[暴力] 单元素 [1]", brute.findMin(new int[]{1}), 1);
        check("[暴力] 旋转点在中部 [5,1,3]", brute.findMin(new int[]{5, 1, 3}), 1);
        check("[暴力] 旋转点靠后 [2,3,1]", brute.findMin(new int[]{2, 3, 1}), 1);
        check("[暴力] 旋转点在首 [5,1,2,3,4]", brute.findMin(new int[]{5, 1, 2, 3, 4}), 1);
        check("[暴力] 负数旋转 [0,3,-5,-2,-1]", brute.findMin(new int[]{0, 3, -5, -2, -1}), -5);
        summary();
    }

    // 暴力解法：线性扫描取最小值。
    // 时间 O(n) / 空间 O(1)。
    static class BruteForce {
        public int findMin(int[] nums) {
            int min = nums[0];
            for (int i = 1; i < nums.length; i++) {
                if (nums[i] < min) {
                    min = nums[i];
                }
            }
            return min;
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
