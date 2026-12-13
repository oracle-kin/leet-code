/*
 * ============================================================
 * [必做] 0721. Accounts Merge
 * 难度：Medium
 * 链接：https://leetcode.com/problems/accounts-merge/
 * 模块：12 图论
 * 题型标签：并查集 · 数据合并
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
package m12_graph;

import java.util.*;

public class Q06_LeetCode_0721_Accounts_Merge {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<String>> accountsMerge(List<List<String>> accounts) {
            // TODO 1：把每个 email 映射成节点，同一账户内的 email 做 union
            // TODO 2：按根节点分组，组内排序后在开头加上账户名
            // TODO 3：补边界与复杂度；注意同名账户但无共同 email 不能合并
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；覆盖“同一邮箱出现在多个账户”的情况
        System.out.println("TODO: add test cases");
    }
}
