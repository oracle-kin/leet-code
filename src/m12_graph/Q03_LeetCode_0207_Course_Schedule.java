/*
 * ============================================================
 * [必做] 0207. Course Schedule
 * 难度：Medium
 * 链接：https://leetcode.com/problems/course-schedule/
 * 模块：12 图论
 * 题型标签：拓扑 · 环检测
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：DFS 三色标记（0 未访 / 1 访问中 / 2 已完成），遇到访问中的节点说明有环 → O(V+E)
 * 2) 优化：Kahn 拓扑排序：入度 0 入队，逐个出队并削减后继入度；能处理全部 V 门课则无环
 * 3) 复杂度：时间 O(V+E) / 空间 O(V+E)（邻接表 + 入度数组 + 队列）
 *
 * 不变量：队列中课程入度均为 0（先修课已全部完成）；processed 是已拓扑排序的课程数。
 * 坑：prerequisites[i] = [a, b] 表示 b 是 a 的先修课，应建边 b → a（别反）；自环也会被判环。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m12_graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class Q03_LeetCode_0207_Course_Schedule {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean canFinish(int numCourses, int[][] prerequisites) {
            List<List<Integer>> adj = new ArrayList<>(numCourses);
            for (int i = 0; i < numCourses; i++) {
                adj.add(new ArrayList<>());
            }
            int[] indegree = new int[numCourses];
            if (prerequisites != null) {
                for (int[] p : prerequisites) {
                    int course = p[0], pre = p[1];
                    // 先修课 pre -> 课程 course
                    adj.get(pre).add(course);
                    indegree[course]++;
                }
            }

            ArrayDeque<Integer> queue = new ArrayDeque<>();
            for (int i = 0; i < numCourses; i++) {
                if (indegree[i] == 0) {
                    queue.offer(i);
                }
            }
            int processed = 0;
            while (!queue.isEmpty()) {
                int cur = queue.poll();
                processed++;
                for (int next : adj.get(cur)) {
                    if (--indegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }
            // 有环时环上课程入度永远无法降到 0
            return processed == numCourses;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("2 courses [[1,0]]", s.canFinish(2, new int[][]{{1, 0}}), true);
        check("2-course cycle", s.canFinish(2, new int[][]{{1, 0}, {0, 1}}), false);
        check("chain 0<-1<-2", s.canFinish(3, new int[][]{{0, 1}, {1, 2}}), true);
        check("4-node cycle", s.canFinish(4, new int[][]{{1, 0}, {2, 1}, {3, 2}, {1, 3}}), false);
        check("diamond", s.canFinish(5, new int[][]{{1, 4}, {2, 4}, {3, 1}, {3, 2}}), true);
        check("no prerequisites", s.canFinish(3, new int[][]{}), true);
        check("single course", s.canFinish(1, new int[][]{}), true);
        check("self loop", s.canFinish(1, new int[][]{{0, 0}}), false);
        check("isolated + cycle", s.canFinish(4, new int[][]{{1, 0}, {3, 2}, {2, 3}}), false);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 2 courses [[1,0]]", brute.canFinish(2, new int[][]{{1, 0}}), true);
        check("[暴力] 2-course cycle", brute.canFinish(2, new int[][]{{1, 0}, {0, 1}}), false);
        check("[暴力] chain 0<-1<-2", brute.canFinish(3, new int[][]{{0, 1}, {1, 2}}), true);
        check("[暴力] 4-node cycle", brute.canFinish(4, new int[][]{{1, 0}, {2, 1}, {3, 2}, {1, 3}}), false);
        check("[暴力] diamond", brute.canFinish(5, new int[][]{{1, 4}, {2, 4}, {3, 1}, {3, 2}}), true);
        check("[暴力] no prerequisites", brute.canFinish(3, new int[][]{}), true);
        check("[暴力] single course", brute.canFinish(1, new int[][]{}), true);
        check("[暴力] self loop", brute.canFinish(1, new int[][]{{0, 0}}), false);
        check("[暴力] isolated + cycle", brute.canFinish(4, new int[][]{{1, 0}, {3, 2}, {2, 3}}), false);

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：DFS 三色标记（0 未访 / 1 访问中 / 2 已完成），遇到访问中的节点说明有环。
    // 时间 O(V+E) / 空间 O(V+E)。
    static class BruteForce {
        public boolean canFinish(int numCourses, int[][] prerequisites) {
            List<List<Integer>> adj = new ArrayList<>(numCourses);
            for (int i = 0; i < numCourses; i++) {
                adj.add(new ArrayList<>());
            }
            if (prerequisites != null) {
                for (int[] p : prerequisites) {
                    adj.get(p[1]).add(p[0]); // 先修课 p[1] -> 课程 p[0]
                }
            }
            int[] state = new int[numCourses];
            for (int i = 0; i < numCourses; i++) {
                if (state[i] == 0 && hasCycle(i, adj, state)) {
                    return false;
                }
            }
            return true;
        }

        private boolean hasCycle(int cur, List<List<Integer>> adj, int[] state) {
            state[cur] = 1;
            for (int next : adj.get(cur)) {
                if (state[next] == 1) {
                    return true;
                }
                if (state[next] == 0 && hasCycle(next, adj, state)) {
                    return true;
                }
            }
            state[cur] = 2;
            return false;
        }
    }

    private static void check(String name, boolean actual, boolean expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + actual + " expected=" + expected);
    }
}
