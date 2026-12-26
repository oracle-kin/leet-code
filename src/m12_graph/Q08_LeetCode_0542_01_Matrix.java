/*
 * ============================================================
 * [必做] 0542. 01 Matrix
 * 难度：Medium
 * 链接：https://leetcode.com/problems/01-matrix/
 * 模块：12 图论
 * 题型标签：多源 BFS · 距离
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：对每个 1 单独做 BFS 找最近 0 → O((m·n)²)
 * 2) 优化：多源 BFS：所有 0 同时入队（距离 0），逐层扩散，首次访问即最短距离；每个格子只入队一次
 * 3) 复杂度：时间 O(m·n) / 空间 O(m·n)（队列与结果矩阵）
 *
 * 不变量：dist[r][c] == -1 表示尚未访问；BFS 按层推进，首次赋值的距离就是到最近 0 的最短距离。
 * 坑：所有 0 一开始全部入队；不修改输入矩阵 mat，距离写入新矩阵；四个方向不含对角线。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m12_graph;

import java.util.ArrayDeque;
import java.util.Arrays;

public class Q08_LeetCode_0542_01_Matrix {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        public int[][] updateMatrix(int[][] mat) {
            int rows = mat.length;
            if (rows == 0) {
                return new int[0][];
            }
            int cols = mat[0].length;
            int[][] dist = new int[rows][cols];
            ArrayDeque<int[]> queue = new ArrayDeque<>();

            for (int r = 0; r < rows; r++) {
                Arrays.fill(dist[r], -1);
                for (int c = 0; c < cols; c++) {
                    if (mat[r][c] == 0) {
                        dist[r][c] = 0;
                        queue.offer(new int[]{r, c});
                    }
                }
            }

            while (!queue.isEmpty()) {
                int[] cur = queue.poll();
                for (int[] d : DIRS) {
                    int nr = cur[0] + d[0], nc = cur[1] + d[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && dist[nr][nc] == -1) {
                        dist[nr][nc] = dist[cur[0]][cur[1]] + 1;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
            return dist;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example1 center one adjacent zero", new int[][]{
                {0, 0, 0}, {0, 1, 0}, {0, 0, 0}
        }, new int[][]{
                {0, 0, 0}, {0, 1, 0}, {0, 0, 0}
        });
        check("example2", new int[][]{
                {0, 0, 0}, {0, 1, 0}, {1, 1, 1}
        }, new int[][]{
                {0, 0, 0}, {0, 1, 0}, {1, 2, 1}
        });
        check("mixed zeros", new int[][]{
                {1, 0, 1}, {1, 1, 0}, {1, 1, 1}
        }, new int[][]{
                {1, 0, 1}, {2, 1, 0}, {3, 2, 1}
        });
        check("corner zeros", new int[][]{
                {1, 1, 0}, {1, 1, 0}, {0, 0, 0}
        }, new int[][]{
                {2, 1, 0}, {1, 1, 0}, {0, 0, 0}
        });
        check("center zero", new int[][]{
                {1, 1, 1}, {1, 0, 1}, {1, 1, 1}
        }, new int[][]{
                {2, 1, 2}, {1, 0, 1}, {2, 1, 2}
        });
        check("single zero", new int[][]{{0}}, new int[][]{{0}});
        check("single row", new int[][]{{0, 1, 1}}, new int[][]{{0, 1, 2}});

        // 暴力解法：同一批用例再跑一遍（每次构造全新输入矩阵）
        checkBrute("[暴力] example1 center one adjacent zero", new int[][]{
                {0, 0, 0}, {0, 1, 0}, {0, 0, 0}
        }, new int[][]{
                {0, 0, 0}, {0, 1, 0}, {0, 0, 0}
        });
        checkBrute("[暴力] example2", new int[][]{
                {0, 0, 0}, {0, 1, 0}, {1, 1, 1}
        }, new int[][]{
                {0, 0, 0}, {0, 1, 0}, {1, 2, 1}
        });
        checkBrute("[暴力] mixed zeros", new int[][]{
                {1, 0, 1}, {1, 1, 0}, {1, 1, 1}
        }, new int[][]{
                {1, 0, 1}, {2, 1, 0}, {3, 2, 1}
        });
        checkBrute("[暴力] corner zeros", new int[][]{
                {1, 1, 0}, {1, 1, 0}, {0, 0, 0}
        }, new int[][]{
                {2, 1, 0}, {1, 1, 0}, {0, 0, 0}
        });
        checkBrute("[暴力] center zero", new int[][]{
                {1, 1, 1}, {1, 0, 1}, {1, 1, 1}
        }, new int[][]{
                {2, 1, 2}, {1, 0, 1}, {2, 1, 2}
        });
        checkBrute("[暴力] single zero", new int[][]{{0}}, new int[][]{{0}});
        checkBrute("[暴力] single row", new int[][]{{0, 1, 1}}, new int[][]{{0, 1, 2}});

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    private static void checkBrute(String name, int[][] mat, int[][] expected) {
        int[][] before = copy(mat);
        int[][] actual = new BruteForce().updateMatrix(mat);
        boolean unchanged = Arrays.deepEquals(before, mat);
        boolean ok = Arrays.deepEquals(actual, expected) && unchanged;
        if (ok) passed++;
        else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name
                + " actual=" + format(actual) + " expected=" + format(expected)
                + " inputUnchanged=" + unchanged);
    }

    // 暴力解法：对每个格子单独做一次 BFS，找到最近的 0 并记录距离。
    // 时间 O((m·n)²) / 空间 O(m·n)。
    static class BruteForce {
        private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        public int[][] updateMatrix(int[][] mat) {
            int rows = mat.length;
            if (rows == 0) {
                return new int[0][];
            }
            int cols = mat[0].length;
            int[][] dist = new int[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (mat[r][c] == 0) {
                        dist[r][c] = 0;
                    } else {
                        dist[r][c] = bfsNearestZero(mat, r, c);
                    }
                }
            }
            return dist;
        }

        private int bfsNearestZero(int[][] mat, int startR, int startC) {
            int rows = mat.length, cols = mat[0].length;
            boolean[][] visited = new boolean[rows][cols];
            ArrayDeque<int[]> queue = new ArrayDeque<>();
            visited[startR][startC] = true;
            queue.offer(new int[]{startR, startC, 0});
            while (!queue.isEmpty()) {
                int[] cur = queue.poll();
                for (int[] d : DIRS) {
                    int nr = cur[0] + d[0], nc = cur[1] + d[1];
                    if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || visited[nr][nc]) {
                        continue;
                    }
                    if (mat[nr][nc] == 0) {
                        return cur[2] + 1;
                    }
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc, cur[2] + 1});
                }
            }
            return -1; // 题目保证至少有一个 0
        }
    }

    private static void check(String name, int[][] mat, int[][] expected) {
        int[][] before = copy(mat);
        int[][] actual = new Solution().updateMatrix(mat);
        boolean unchanged = Arrays.deepEquals(before, mat);
        boolean ok = Arrays.deepEquals(actual, expected) && unchanged;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name
                + " actual=" + format(actual) + " expected=" + format(expected)
                + " inputUnchanged=" + unchanged);
    }

    private static int[][] copy(int[][] mat) {
        int[][] res = new int[mat.length][];
        for (int i = 0; i < mat.length; i++) {
            res[i] = mat[i].clone();
        }
        return res;
    }

    private static String format(int[][] m) {
        if (m == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < m.length; i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(Arrays.toString(m[i]));
        }
        return sb.append("]").toString();
    }
}
