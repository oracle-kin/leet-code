/*
 * ============================================================
 * [必做] 0994. Rotting Oranges
 * 难度：Medium
 * 链接：https://leetcode.com/problems/rotting-oranges/
 * 模块：12 图论
 * 题型标签：多源 BFS · 腐烂
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：每分钟扫描整个网格，把与腐烂橘子相邻的新鲜橘子变烂，直到不再变化 → O(分钟数·m·n)
 * 2) 优化：多源 BFS：所有腐烂橘子同时入队，按层扩散；每层代表 1 分钟，并维护剩余新鲜橘子数
 * 3) 复杂度：时间 O(m·n)（每个格子最多入队一次） / 空间 O(m·n)（队列）
 *
 * 不变量：队列中的橘子按腐烂时间分层；fresh 记录尚未腐烂的新鲜橘子数量。
 * 坑：初始 fresh == 0 直接返回 0（即使没有腐烂橘子）；无腐烂源且有新鲜橘子返回 -1；按层计数。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m12_graph;

import java.util.ArrayDeque;

public class Q07_LeetCode_0994_Rotting_Oranges {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        public int orangesRotting(int[][] grid) {
            if (grid == null || grid.length == 0 || grid[0].length == 0) {
                return 0;
            }
            int rows = grid.length, cols = grid[0].length;
            ArrayDeque<int[]> queue = new ArrayDeque<>();
            int fresh = 0;
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (grid[r][c] == 2) {
                        queue.offer(new int[]{r, c});
                    } else if (grid[r][c] == 1) {
                        fresh++;
                    }
                }
            }
            if (fresh == 0) {
                return 0;
            }

            int minutes = 0;
            // 每一层队列元素代表同一分钟新腐烂的橘子
            while (!queue.isEmpty() && fresh > 0) {
                int size = queue.size();
                for (int i = 0; i < size; i++) {
                    int[] cur = queue.poll();
                    for (int[] d : DIRS) {
                        int nr = cur[0] + d[0], nc = cur[1] + d[1];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                            grid[nr][nc] = 2;
                            fresh--;
                            queue.offer(new int[]{nr, nc});
                        }
                    }
                }
                minutes++;
            }
            // 仍有新鲜橘子说明不可达
            return fresh == 0 ? minutes : -1;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example1", s.orangesRotting(new int[][]{
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        }), 4);
        check("example2 unreachable", s.orangesRotting(new int[][]{
                {2, 1, 1},
                {0, 1, 1},
                {1, 0, 1}
        }), -1);
        check("no fresh and one rotten", s.orangesRotting(new int[][]{{0, 2}}), 0);
        check("all empty", s.orangesRotting(new int[][]{{0}}), 0);
        check("fresh only", s.orangesRotting(new int[][]{{1}}), -1);
        check("rotten only", s.orangesRotting(new int[][]{{2}}), 0);
        check("adjacent fresh", s.orangesRotting(new int[][]{{1, 2}}), 1);
        check("both sides spread", s.orangesRotting(new int[][]{{1, 2, 1}}), 1);
        check("two sources", s.orangesRotting(new int[][]{
                {2, 1, 1},
                {0, 0, 1},
                {1, 1, 2}
        }), 2);

        // 暴力解法：同一批用例再跑一遍（每次构造全新网格）
        BruteForce brute = new BruteForce();
        check("[暴力] example1", brute.orangesRotting(new int[][]{
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        }), 4);
        check("[暴力] example2 unreachable", brute.orangesRotting(new int[][]{
                {2, 1, 1},
                {0, 1, 1},
                {1, 0, 1}
        }), -1);
        check("[暴力] no fresh and one rotten", brute.orangesRotting(new int[][]{{0, 2}}), 0);
        check("[暴力] all empty", brute.orangesRotting(new int[][]{{0}}), 0);
        check("[暴力] fresh only", brute.orangesRotting(new int[][]{{1}}), -1);
        check("[暴力] rotten only", brute.orangesRotting(new int[][]{{2}}), 0);
        check("[暴力] adjacent fresh", brute.orangesRotting(new int[][]{{1, 2}}), 1);
        check("[暴力] both sides spread", brute.orangesRotting(new int[][]{{1, 2, 1}}), 1);
        check("[暴力] two sources", brute.orangesRotting(new int[][]{
                {2, 1, 1},
                {0, 0, 1},
                {1, 1, 2}
        }), 2);

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：每分钟扫描整个网格，把与腐烂橘子相邻的新鲜橘子变烂，直到不再变化。
    // 时间 O(分钟数·m·n) / 空间 O(m·n)（本分钟待腐烂位置）。
    static class BruteForce {
        private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        public int orangesRotting(int[][] grid) {
            if (grid == null || grid.length == 0 || grid[0].length == 0) {
                return 0;
            }
            int rows = grid.length, cols = grid[0].length;
            int minutes = 0;
            while (true) {
                int[][] toRot = new int[rows * cols][2];
                int cnt = 0;
                for (int r = 0; r < rows; r++) {
                    for (int c = 0; c < cols; c++) {
                        if (grid[r][c] != 1) {
                            continue;
                        }
                        for (int[] d : DIRS) {
                            int nr = r + d[0], nc = c + d[1];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 2) {
                                toRot[cnt++] = new int[]{r, c};
                                break;
                            }
                        }
                    }
                }
                if (cnt == 0) {
                    break;
                }
                // 本分钟扫描结束后统一变烂，避免同分钟连锁扩散
                for (int i = 0; i < cnt; i++) {
                    grid[toRot[i][0]][toRot[i][1]] = 2;
                }
                minutes++;
            }
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (grid[r][c] == 1) {
                        return -1;
                    }
                }
            }
            return minutes;
        }
    }

    private static void check(String name, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + actual + " expected=" + expected);
    }
}
