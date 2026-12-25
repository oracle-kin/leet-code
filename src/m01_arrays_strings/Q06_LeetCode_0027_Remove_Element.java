/*
 * ============================================================
 * [选做] 0027. Remove Element
 * 难度：Easy
 * 链接：https://leetcode.com/problems/remove-element/
 * 模块：01 数组与字符串
 * 题型标签：读写指针 · 原地删除
 * ============================================================
 *
 * 做题前 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：遇到 val 就整体前移一格 → O(n²)
 * 2) 优化：读写指针，快指针扫描、慢指针只写不等于 val 的值 → O(n)
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：nums[0..slow) 是保留下来的元素，顺序不变。
 * 边界/坑：空数组返回 0；全等于 val 返回 0；没有 val 返回 n；
 *         元素顺序可以改变，但读写指针版本顺便保序，更稳。
 * 追问/变种：26（去重，必须保序）、283（移动零）、203（删除链表元素）；
 *          官方第二种“与末尾交换”在 val 很少时移动次数更少，但会打乱顺序。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m01_arrays_strings;

import java.util.Arrays;

public class Q06_LeetCode_0027_Remove_Element {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int removeElement(int[] nums, int val) {
            // 不等于val的元素索引
            int slow = 0;
            for (int fast = 0; fast < nums.length; fast++) {
                // 找不等于val的元素索引
                if (nums[fast] != val) {
                    // 保留这个元素，并移动到下一格
                    nums[slow++] = nums[fast];
                }
            }
            // 由于新移动的一个还未消费，slow就是当前数组的长度
            return slow;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();

        int[] a = {3, 2, 2, 3};
        checkPrefix(a, s.removeElement(a, 3), new int[]{2, 2});

        int[] b = {0, 1, 2, 2, 3, 0, 4, 2};
        checkPrefix(b, s.removeElement(b, 2), new int[]{0, 1, 3, 0, 4});

        int[] c = {};
        checkPrefix(c, s.removeElement(c, 1), new int[]{});

        int[] d = {1, 1, 1};
        checkPrefix(d, s.removeElement(d, 1), new int[]{});

        int[] e = {1, 2, 3};
        checkPrefix(e, s.removeElement(e, 4), new int[]{1, 2, 3});
    }

    private static void checkPrefix(int[] nums, int k, int[] expected) {
        // 只比对前 k 个元素，后面残留值不计
        int[] actual = Arrays.copyOf(nums, k);
        System.out.println((Arrays.equals(actual, expected) ? "PASS" : "FAIL")
                + " k=" + k + " actual=" + Arrays.toString(actual)
                + " expected=" + Arrays.toString(expected));
    }
}
