/*
 * ============================================================
 * [必做] 0026. Remove Duplicates from Sorted Array
 * 难度：Easy
 * 链接：https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 * 模块：01 数组与字符串
 * 题型标签：读写指针 · 原地删除
 * ============================================================
 *
 * 做题前 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：每个元素向后扫描去重并整体前移 → O(n²)
 * 2) 优化：数组已排序，相同值一定相邻；快指针找新值，慢指针写位置 → O(n)
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：nums[0..slow] 是已去重的前缀，slow 指向最后一个保留的元素。
 * 边界/坑：空数组返回 0；单元素返回 1；返回的是长度，只保证前 k 个元素正确。
 * 追问/变种：80（每个值最多保留两次）、27（删除指定值）、283（移动零）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m01_arrays_strings;

import java.util.Arrays;

public class Q01_LeetCode_0026_Remove_Duplicates_from_Sorted_Array {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int removeDuplicates(int[] nums) {
            // 防御编程
            if (nums.length == 0) {
                return 0;
            }
            // 不同元素的下标位置
            int slow = 0; // nums[0..slow] 为已去重前缀
            for (int fast = 1; fast < nums.length; fast++) {
                // 排序保证重复值相邻：与“最后一个保留值”不同才是新值
                if (nums[fast] != nums[slow]) {
                    // nums[slow]已经是一个不重复的元素，因此先向后移动1格，使用1格
                    slow++;
                    nums[slow] = nums[fast];
                }
            }
            // 易错点，返回slow；要求返回的是数组长度，应当＋1
            return slow + 1;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a = {1, 1, 2};
        checkPrefix(a, s.removeDuplicates(a), new int[]{1, 2});
        int[] b = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        checkPrefix(b, s.removeDuplicates(b), new int[]{0, 1, 2, 3, 4});
        int[] c = {-3, -1, -1, 0, 0, 2};
        checkPrefix(c, s.removeDuplicates(c), new int[]{-3, -1, 0, 2});
        int[] d = {1};
        checkPrefix(d, s.removeDuplicates(d), new int[]{1});
        int[] e = {};
        checkPrefix(e, s.removeDuplicates(e), new int[]{});

        // 暴力解法：同一批用例再跑一遍（使用全新输入）
        BruteForce brute = new BruteForce();
        int[] ba = {1, 1, 2};
        checkPrefix(ba, brute.removeDuplicates(ba), new int[]{1, 2}, "[暴力] 1,1,2");
        int[] bb = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        checkPrefix(bb, brute.removeDuplicates(bb), new int[]{0, 1, 2, 3, 4}, "[暴力] 长重复数组");
        int[] bc = {-3, -1, -1, 0, 0, 2};
        checkPrefix(bc, brute.removeDuplicates(bc), new int[]{-3, -1, 0, 2}, "[暴力] 负数与 0");
        int[] bd = {1};
        checkPrefix(bd, brute.removeDuplicates(bd), new int[]{1}, "[暴力] 单元素");
        int[] be = {};
        checkPrefix(be, brute.removeDuplicates(be), new int[]{}, "[暴力] 空数组");
    }

    private static void checkPrefix(int[] nums, int k, int[] expected, String label) {
        // 只比对前 k 个元素，后面残留值不计
        int[] actual = Arrays.copyOf(nums, k);
        System.out.println(label + " "
                + (Arrays.equals(actual, expected) ? "PASS" : "FAIL")
                + " k=" + k + " actual=" + Arrays.toString(actual)
                + " expected=" + Arrays.toString(expected));
    }

    private static void checkPrefix(int[] nums, int k, int[] expected) {
        // 只比对前 k 个元素，后面残留值不计
        int[] actual = Arrays.copyOf(nums, k);
        System.out.println((Arrays.equals(actual, expected) ? "PASS" : "FAIL")
                + " k=" + k + " actual=" + Arrays.toString(actual)
                + " expected=" + Arrays.toString(expected));
    }

    // 暴力解法：对每个元素向后扫描去重，发现重复就把它后面的元素整体前移一格。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int removeDuplicates(int[] nums) {
            int len = nums.length;
            for (int i = 0; i < len; i++) {
                int j = i + 1;
                while (j < len) {
                    if (nums[j] == nums[i]) {
                        // 整体前移一格，删除重复元素
                        for (int t = j; t < len - 1; t++) {
                            nums[t] = nums[t + 1];
                        }
                        len--;
                    } else {
                        j++;
                    }
                }
            }
            return len;
        }
    }
}
