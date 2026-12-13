/*
 * ============================================================
 * [必做] 0169. Majority Element
 * 难度：Easy
 * 链接：https://leetcode.com/problems/majority-element/
 * 模块：17 高频混合
 * 题型标签：Boyer-Moore 投票 · 众数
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

public class Q11_LeetCode_0169_Majority_Element {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int majorityElement(int[] nums) {
            // TODO 1：先写哈希计数；再写 Boyer-Moore 投票（候选 + 计数）
            // TODO 2：补边界与复杂度；说明为什么出现次数 > n/2 时投票法一定留下正确答案
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；覆盖只有一种元素、众数在开头/结尾
        System.out.println("TODO: add test cases");
    }
}
