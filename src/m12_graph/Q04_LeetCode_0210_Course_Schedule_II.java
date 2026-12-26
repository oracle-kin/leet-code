/*
 * ============================================================
 * [必做] 0210. Course Schedule II
 * 难度：Medium
 * 链接：https://leetcode.com/problems/course-schedule-ii/
 * 模块：12 图论
 * 题型标签：拓扑 · 输出顺序
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：DFS 后序记录完成的课程，逆序即拓扑序；检测到访问中的节点说明有环 → O(V+E)
 * 2) 优化：Kahn 队列拓扑排序，按入度 0 出队顺序记录；若记录数量少于 V 则存在环返回空数组
 * 3) 复杂度：时间 O(V+E) / 空间 O(V+E)（邻接表 + 入度 + 队列）
 *
 * 不变量：队列中课程可立即修读；出队顺序保证每条先修边 b -> a 中 b 先于 a 出现。
 * 坑：结果长度必须等于 numCourses，否则返回 new int[0]；同一 DAG 可能有多个合法拓扑序。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m12_graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q04_LeetCode_0210_Course_Schedule_II {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[] findOrder(int numCourses, int[][] prerequisites) {
            List<List<Integer>> adj = new ArrayList<>(numCourses);
            for (int i = 0; i < numCourses; i++) {
                adj.add(new ArrayList<>());
            }
            int[] indegree = new int[numCourses];
            if (prerequisites != null) {
                for (int[] p : prerequisites) {
                    int course = p[0], pre = p[1];
                    adj.get(pre).add(course); // pre -> course
                    indegree[course]++;
                }
            }

            ArrayDeque<Integer> queue = new ArrayDeque<>();
            for (int i = 0; i < numCourses; i++) {
                if (indegree[i] == 0) {
                    queue.offer(i);
                }
            }

            int[] order = new int[numCourses];
            int idx = 0;
            while (!queue.isEmpty()) {
                int cur = queue.poll();
                order[idx++] = cur;
                for (int next : adj.get(cur)) {
                    if (--indegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }
            // 有环则无法修完所有课程
            return idx == numCourses ? order : new int[0];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("2 courses [[1,0]]", 2, new int[][]{{1, 0}}, s.findOrder(2, new int[][]{{1, 0}}), false);
        check("example 4 courses", 4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}},
                s.findOrder(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}), false);
        check("single course", 1, new int[][]{}, s.findOrder(1, new int[][]{}), false);
        check("chain 0<-1<-2", 3, new int[][]{{1, 0}, {2, 1}},
                s.findOrder(3, new int[][]{{1, 0}, {2, 1}}), false);
        check("reverse chain 2<-1<-0", 3, new int[][]{{0, 1}, {0, 2}, {1, 2}},
                s.findOrder(3, new int[][]{{0, 1}, {0, 2}, {1, 2}}), false);
        check("disconnected DAG", 4, new int[][]{{1, 0}, {3, 2}},
                s.findOrder(4, new int[][]{{1, 0}, {3, 2}}), false);
        check("2-course cycle", 2, new int[][]{{1, 0}, {0, 1}},
                s.findOrder(2, new int[][]{{1, 0}, {0, 1}}), true);
        check("4-node cycle", 4, new int[][]{{1, 0}, {2, 1}, {3, 2}, {1, 3}},
                s.findOrder(4, new int[][]{{1, 0}, {2, 1}, {3, 2}, {1, 3}}), true);
        check("isolated + cycle", 4, new int[][]{{1, 0}, {3, 2}, {2, 3}},
                s.findOrder(4, new int[][]{{1, 0}, {3, 2}, {2, 3}}), true);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 2 courses [[1,0]]", 2, new int[][]{{1, 0}}, brute.findOrder(2, new int[][]{{1, 0}}), false);
        check("[暴力] example 4 courses", 4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}},
                brute.findOrder(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}), false);
        check("[暴力] single course", 1, new int[][]{}, brute.findOrder(1, new int[][]{}), false);
        check("[暴力] chain 0<-1<-2", 3, new int[][]{{1, 0}, {2, 1}},
                brute.findOrder(3, new int[][]{{1, 0}, {2, 1}}), false);
        check("[暴力] reverse chain 2<-1<-0", 3, new int[][]{{0, 1}, {0, 2}, {1, 2}},
                brute.findOrder(3, new int[][]{{0, 1}, {0, 2}, {1, 2}}), false);
        check("[暴力] disconnected DAG", 4, new int[][]{{1, 0}, {3, 2}},
                brute.findOrder(4, new int[][]{{1, 0}, {3, 2}}), false);
        check("[暴力] 2-course cycle", 2, new int[][]{{1, 0}, {0, 1}},
                brute.findOrder(2, new int[][]{{1, 0}, {0, 1}}), true);
        check("[暴力] 4-node cycle", 4, new int[][]{{1, 0}, {2, 1}, {3, 2}, {1, 3}},
                brute.findOrder(4, new int[][]{{1, 0}, {2, 1}, {3, 2}, {1, 3}}), true);
        check("[暴力] isolated + cycle", 4, new int[][]{{1, 0}, {3, 2}, {2, 3}},
                brute.findOrder(4, new int[][]{{1, 0}, {3, 2}, {2, 3}}), true);

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：DFS 后序记录完成的课程，逆序即拓扑序；三色标记检测到环则返回空数组。
    // 时间 O(V+E) / 空间 O(V+E)。
    static class BruteForce {
        private boolean cycle;

        public int[] findOrder(int numCourses, int[][] prerequisites) {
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
            List<Integer> postOrder = new ArrayList<>(numCourses);
            cycle = false;
            for (int i = 0; i < numCourses; i++) {
                if (state[i] == 0) {
                    dfs(i, adj, state, postOrder);
                }
            }
            if (cycle) {
                return new int[0];
            }
            int[] order = new int[numCourses];
            for (int i = 0; i < numCourses; i++) {
                order[i] = postOrder.get(numCourses - 1 - i);
            }
            return order;
        }

        private void dfs(int cur, List<List<Integer>> adj, int[] state, List<Integer> postOrder) {
            state[cur] = 1;
            for (int next : adj.get(cur)) {
                if (state[next] == 1) {
                    cycle = true;
                    return;
                }
                if (state[next] == 0) {
                    dfs(next, adj, state, postOrder);
                }
            }
            state[cur] = 2;
            postOrder.add(cur);
        }
    }

    private static void check(String name, int numCourses, int[][] prerequisites,
                              int[] actual, boolean expectCycle) {
        boolean ok;
        if (expectCycle) {
            ok = actual != null && actual.length == 0;
        } else {
            ok = validTopo(numCourses, prerequisites, actual);
        }
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name
                + " actual=" + Arrays.toString(actual) + (expectCycle ? " expected=[]" : " expected=valid topo"));
    }

    // 拓扑合法性：是 0..n-1 的排列，且每条先修边 b -> a 满足 b 出现在 a 之前
    private static boolean validTopo(int n, int[][] prerequisites, int[] order) {
        if (order == null || order.length != n) {
            return false;
        }
        boolean[] seen = new boolean[n];
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) {
            int v = order[i];
            if (v < 0 || v >= n || seen[v]) {
                return false;
            }
            seen[v] = true;
            pos[v] = i;
        }
        for (int[] p : prerequisites) {
            int course = p[0], pre = p[1];
            if (pos[pre] >= pos[course]) {
                return false;
            }
        }
        return true;
    }
}
