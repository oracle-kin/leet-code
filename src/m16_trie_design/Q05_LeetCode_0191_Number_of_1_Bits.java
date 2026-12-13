/*
 * ============================================================
 * [必做] 0191. Number of 1 Bits
 * 难度：Easy
 * 链接：https://leetcode.com/problems/number-of-1-bits/
 * 模块：16 Trie与设计
 * 题型标签：位运算 · popcount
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
package m16_trie_design;

import java.util.*;

public class Q05_LeetCode_0191_Number_of_1_Bits {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        // 注意：LeetCode 传入的是无符号 32 位整数，Java 用 int 接收。
        public int hammingWeight(int n) {
            // TODO 1：用 n & (n - 1) 每次消掉最低位的 1
            // TODO 2：补边界与复杂度；说明为什么循环次数等于 1 的个数
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；覆盖 0、1、0xFFFFFFFF（Java 用 -1 表示）
        System.out.println("TODO: add test cases");
    }
}
