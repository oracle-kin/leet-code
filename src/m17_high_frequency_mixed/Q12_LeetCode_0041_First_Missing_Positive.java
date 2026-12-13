/*
 * ============================================================
 * [必做] 0041. First Missing Positive
 * 难度：Hard
 * 链接：https://leetcode.com/problems/first-missing-positive/
 * 模块：17 高频混合
 * 题型标签：原地哈希 · 下标映射
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：
 * 2) 优化：
 * 3) 复杂度：时间 O( ) / 空间 O( )
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.*;

public class Q12_LeetCode_0041_First_Missing_Positive {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int firstMissingPositive(int[] nums) {
            // TODO 1：把值 v（1 <= v <= n）放到下标 v-1；用 while 交换直到归位
            // TODO 2：再从前往后找第一个 nums[i] != i+1；都正确则返回 n+1
            // TODO 3：补边界与复杂度；只用 O(1) 额外空间
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；覆盖负数、0、重复值、1..n 全齐
        System.out.println("TODO: add test cases");
    }
}
