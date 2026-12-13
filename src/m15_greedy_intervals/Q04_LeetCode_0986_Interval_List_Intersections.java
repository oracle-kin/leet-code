/*
 * ============================================================
 * [必做] 0986. Interval List Intersections
 * 难度：Medium
 * 链接：https://leetcode.com/problems/interval-list-intersections/
 * 模块：15 贪心与区间
 * 题型标签：区间 · 双指针 · 交集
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
package m15_greedy_intervals;

import java.util.*;

public class Q04_LeetCode_0986_Interval_List_Intersections {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
            // TODO 1：两个有序区间列表用双指针；交集为 [max(start), min(end)]
            // TODO 2：每次移动结束更早的指针；补边界与复杂度
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；覆盖无交集、端点相接、一个列表为空
        System.out.println("TODO: add test cases");
    }
}
