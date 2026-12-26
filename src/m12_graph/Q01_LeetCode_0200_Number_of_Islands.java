/*
 * ============================================================
 * [必做] 0200. Number of Islands
 * 难度：Medium
 * 链接：https://leetcode.com/problems/number-of-islands/
 * 模块：12 图论
 * 题型标签：网格 DFS · 岛屿
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：对每个未访问的 '1' 做 DFS/BFS 扩散并标记，每次发现新起点岛屿数 +1 → O(m·n)
 * 2) 优化：原地把访问过的 '1' 改成 '0' 省 visited 数组；用队列 BFS 避免蛇形网格深递归爆栈
 * 3) 复杂度：时间 O(m·n) / 空间 O(m·n)（队列最坏情况）
 *
 * 不变量：每个入队格子在入队前已改为 '0'；队列中所有格子属于当前正在计数的同一岛屿。
 * 坑：只算上下左右四个方向，不含对角线；空网格返回 0；LeetCode 允许原地修改网格。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m12_graph;

import java.util.ArrayDeque;

public class Q01_LeetCode_0200_Number_of_Islands {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        public int numIslands(char[][] grid) {
            if (grid == null || grid.length == 0 || grid[0].length == 0) {
                return 0;
            }
            int rows = grid.length, cols = grid[0].length;
            int count = 0;
            ArrayDeque<int[]> queue = new ArrayDeque<>();
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (grid[r][c] != '1') {
                        continue;
                    }
                    count++;
                    grid[r][c] = '0'; // 入队前标记，防止重复访问
                    queue.offer(new int[]{r, c});
                    while (!queue.isEmpty()) {
                        int[] cur = queue.poll();
                        for (int[] d : DIRS) {
                            int nr = cur[0] + d[0], nc = cur[1] + d[1];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                                grid[nr][nc] = '0';
                                queue.offer(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example1", s.numIslands(new char[][]{
                {'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'}
        }), 1);
        check("example2", s.numIslands(new char[][]{
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        }), 3);
        check("all water", s.numIslands(new char[][]{
                {'0', '0'}, {'0', '0'}
        }), 0);
        check("single land", s.numIslands(new char[][]{{'1'}}), 1);
        check("single water", s.numIslands(new char[][]{{'0'}}), 0);
        check("diagonal not connected", s.numIslands(new char[][]{
                {'1', '0'}, {'0', '1'}
        }), 2);
        check("empty grid", s.numIslands(new char[][]{}), 0);

        // 暴力解法：同一批用例再跑一遍（每次构造全新网格）
        BruteForce brute = new BruteForce();
        check("[暴力] example1", brute.numIslands(new char[][]{
                {'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'}
        }), 1);
        check("[暴力] example2", brute.numIslands(new char[][]{
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        }), 3);
        check("[暴力] all water", brute.numIslands(new char[][]{
                {'0', '0'}, {'0', '0'}
        }), 0);
        check("[暴力] single land", brute.numIslands(new char[][]{{'1'}}), 1);
        check("[暴力] single water", brute.numIslands(new char[][]{{'0'}}), 0);
        check("[暴力] diagonal not connected", brute.numIslands(new char[][]{
                {'1', '0'}, {'0', '1'}
        }), 2);
        check("[暴力] empty grid", brute.numIslands(new char[][]{}), 0);

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：对每个未访问的 '1' 用递归 DFS 扩散并用 visited 标记，每次发现新起点岛屿数 +1。
    // 时间 O(m·n) / 空间 O(m·n)（visited + 递归栈）。
    static class BruteForce {
        private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        public int numIslands(char[][] grid) {
            if (grid == null || grid.length == 0 || grid[0].length == 0) {
                return 0;
            }
            int rows = grid.length, cols = grid[0].length;
            boolean[][] visited = new boolean[rows][cols];
            int count = 0;
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (grid[r][c] == '1' && !visited[r][c]) {
                        count++;
                        dfs(grid, visited, r, c);
                    }
                }
            }
            return count;
        }

        private void dfs(char[][] grid, boolean[][] visited, int r, int c) {
            if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length
                    || visited[r][c] || grid[r][c] != '1') {
                return;
            }
            visited[r][c] = true;
            for (int[] d : DIRS) {
                dfs(grid, visited, r + d[0], c + d[1]);
            }
        }
    }

    private static void check(String name, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + actual + " expected=" + expected);
    }
}
