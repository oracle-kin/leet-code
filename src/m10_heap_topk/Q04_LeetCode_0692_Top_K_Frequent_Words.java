/*
 * ============================================================
 * [必做] 0692. Top K Frequent Words
 * 难度：Medium
 * 链接：https://leetcode.com/problems/top-k-frequent-words/
 * 模块：10 堆与TopK
 * 题型标签：频率 + 堆 · 字典序 tie-break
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
package m10_heap_topk;

import java.util.*;

public class Q04_LeetCode_0692_Top_K_Frequent_Words {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<String> topKFrequent(String[] words, int k) {
            // TODO 1：先统计频率，再用大小为 k 的小根堆；频率相同按字典序倒序比较
            // TODO 2：补边界与复杂度；注意 Java 字符串比较用 compareTo
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；重点覆盖“频率相同、字典序决定先后”
        System.out.println("TODO: add test cases");
    }
}
