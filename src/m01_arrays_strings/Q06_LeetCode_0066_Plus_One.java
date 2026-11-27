/*
 * ============================================================
 * [选做] 0066. Plus One
 * 难度：Easy
 * 链接：https://leetcode.com/problems/plus-one/
 * 模块：01 数组与字符串
 * 题型标签：进位 · 边界
 * ============================================================
 *
 * 做题前 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：转成整数 +1 再拆位 → 溢出（digits 最长 100 位），不可行
 * 2) 优化：从末位模拟手工加法；遇到小于 9 的位就 +1 返回，是 9 就置 0 继续进位
 * 3) 复杂度：时间 O(n)（最坏全 9）/ 空间 O(1)（最坏新建数组 O(n)）
 *
 * 不变量：当前下标右侧的位都已被进位处理成 0，且未处理部分仍是原值。
 * 边界/坑：[9] → [1,0]；[9,9,9] → [1,0,0,0] 需要扩容；[0] → [1]；
 *         不要在“全 9”时忘记返回新数组（原数组长度不够）。
 * 追问/变种：67（二进制加法）、2（两数相加，链表）、369（链表形式 +1）、
 *          989（数组形式加整数，需要处理整个加数）、415（字符串相加）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m01_arrays_strings;

import java.util.*;

public class Q06_LeetCode_0066_Plus_One {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[] plusOne(int[] digits) {
            for (int i = digits.length - 1; i >= 0; i--) {
                if (digits[i] < 9) {
                    digits[i]++;   // 无需继续进位
                    return digits;
                }
                digits[i] = 0;     // 9 + 1 = 10，本位归零，进位给高位
            }
            // 走到这里说明全为 9：长度 +1，最高位是 1，其余默认 0
            int[] ans = new int[digits.length + 1];
            ans[0] = 1;
            return ans;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.plusOne(new int[]{1, 2, 3}), new int[]{1, 2, 4});
        check(s.plusOne(new int[]{4, 3, 2, 1}), new int[]{4, 3, 2, 2});
        check(s.plusOne(new int[]{0}), new int[]{1});
        check(s.plusOne(new int[]{9}), new int[]{1, 0});
        check(s.plusOne(new int[]{9, 9, 9}), new int[]{1, 0, 0, 0});
    }

    private static void check(int[] actual, int[] expected) {
        System.out.println((Arrays.equals(actual, expected) ? "PASS" : "FAIL")
                + " actual=" + Arrays.toString(actual)
                + " expected=" + Arrays.toString(expected));
    }
}
