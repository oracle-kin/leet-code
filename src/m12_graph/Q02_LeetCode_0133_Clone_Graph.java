/*
 * ============================================================
 * [必做] 0133. Clone Graph
 * 难度：Medium
 * 链接：https://leetcode.com/problems/clone-graph/
 * 模块：12 图论
 * 题型标签：图 DFS · 克隆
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

public class Q02_LeetCode_0133_Clone_Graph {

    static class Node {
        public int val;
        public List<Node> neighbors;
        public Node() {
            val = 0;
            neighbors = new ArrayList<>();
        }
        public Node(int _val) {
            val = _val;
            neighbors = new ArrayList<>();
        }
        public Node(int _val, List<Node> _neighbors) {
            val = _val;
            neighbors = _neighbors;
        }
    }
    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public Node cloneGraph(Node node) {
            // TODO 1：先写暴力，能跑通再优化
            // TODO 2：补边界与复杂度
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；先跑暴力，再换优化
        // 本地调试示例：按题面构造对象/调用方法
        System.out.println("TODO: add test cases");
    }
}
