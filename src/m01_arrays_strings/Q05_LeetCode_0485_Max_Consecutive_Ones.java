/*
 * ============================================================
 * [选做] 0485. Max Consecutive Ones
 * 难度：Easy
 * 链接：https://leetcode.com/problems/max-consecutive-ones/
 * 模块：01 数组与字符串
 * 题型标签：一次遍历 · 计数
 * ============================================================
 *
 * 做题前 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：枚举每个 1 作为起点，向后数连续 1，取最长 → O(n²)
 * 2) 优化：一次遍历，遇 1 计数 +1，遇 0 清零，每步更新最大值 → O(n)
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：cur = 以当前元素结尾的连续 1 的个数；best = 已扫描部分的最长连续 1。
 * 边界/坑：空数组返回 0；全 1 返回 n；全 0 返回 0。
 * 追问/变种：1004（最多翻转 k 个 0）、487（最多翻转 1 个 0）、1446（连续相同字符）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m01_arrays_strings;

import java.util.*;

public class Q05_LeetCode_0485_Max_Consecutive_Ones {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int findMaxConsecutiveOnes(int[] nums) {
            // 全局最长
            int best = 0;
            // 当前最长
            int cur = 0;
            for (int x : nums) {
                // 只有 1 能延长连续段；0 直接断掉
                cur = (x == 1) ? cur + 1 : 0;
                best = Math.max(best, cur);
            }
            return best;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.findMaxConsecutiveOnes(new int[]{1, 1, 0, 1, 1, 1}), 3);
        check(s.findMaxConsecutiveOnes(new int[]{1, 0, 1, 1, 0, 1}), 2);
        check(s.findMaxConsecutiveOnes(new int[]{0}), 0);
        check(s.findMaxConsecutiveOnes(new int[]{1, 1, 1}), 3);
        check(s.findMaxConsecutiveOnes(new int[]{}), 0); // 题面保证 n >= 1，这里仅自测空输入
    }

    private static void check(int actual, int expected) {
        System.out.printf("%s actual=%d expected=%d%n",
                actual == expected ? "PASS" : "FAIL", actual, expected);
    }
}
