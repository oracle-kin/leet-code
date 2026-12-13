/*
 * ============================================================
 * [选做] 0032. Longest Valid Parentheses
 * 难度：Hard
 * 链接：https://leetcode.com/problems/longest-valid-parentheses/
 * 模块：18 经典hard
 * 题型标签：栈 · DP · 最长有效括号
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
package m18_classic_hard;

import java.util.*;

public class Q08_LeetCode_0032_Longest_Valid_Parentheses {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉静态；本地调试保留外层包装。
    static class Solution {
        public int longestValidParentheses(String s) {
            // TODO 1：栈里存下标，先压 -1 作为哨兵；遇到 ')' 弹栈并计算长度
            // TODO 2：也可以写 DP；补边界与复杂度
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；覆盖全左括号、全右括号、"(())"、"()(()"
        System.out.println("TODO: add test cases");
    }
}
