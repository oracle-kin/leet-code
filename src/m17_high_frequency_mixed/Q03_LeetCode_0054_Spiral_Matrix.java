/*
 * ============================================================
 * [必做] 0054. Spiral Matrix
 * 难度：Medium
 * 链接：https://leetcode.com/problems/spiral-matrix/
 * 模块：17 高频混合
 * 题型标签：矩阵 · 螺旋
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：维护 visited 矩阵和方向数组 (右/下/左/上)，走完 m*n 格，撞墙或已访问则右转 → O(mn) / O(mn) 空间。
 * 2) 优化：四个边界 top/bottom/left/right，按「上边→右边→下边→左边」依次收缩；
 *          每走完一条边就收缩对应边界，避免重复访问。
 * 3) 复杂度：时间 O(mn) / 空间 O(1)（除输出列表外）。
 *
 * 不变量：当前待遍历区域恰为 [top..bottom] × [left..right]；
 *        每圈依次输出上边（左→右）、右边（上→下）、下边（右→左，仅当 top<=bottom）、左边（下→上，仅当 left<=right）。
 * 坑：最后两条边必须先判断边界是否仍有效，否则单行/单列/非方形矩阵会重复输出；
 *     空矩阵直接返回空列表。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.ArrayList;
import java.util.List;

public class Q03_LeetCode_0054_Spiral_Matrix {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}),
                new int[]{1, 2, 3, 6, 9, 8, 7, 4, 5}, "示例 3x3");
        check(solution.spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}),
                new int[]{1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7}, "示例 3x4");

        // 边界：单行、单列、1x1、2x2、2x3、空矩阵
        check(solution.spiralOrder(new int[][]{{1}}), new int[]{1}, "1x1");
        check(solution.spiralOrder(new int[][]{{1, 2, 3, 4}}), new int[]{1, 2, 3, 4}, "单行 1x4");
        check(solution.spiralOrder(new int[][]{{1}, {2}, {3}, {4}}), new int[]{1, 2, 3, 4}, "单列 4x1");
        check(solution.spiralOrder(new int[][]{{1, 2}, {3, 4}}), new int[]{1, 2, 4, 3}, "2x2");
        check(solution.spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}}), new int[]{1, 2, 3, 6, 5, 4}, "2x3");
        check(solution.spiralOrder(new int[][]{{1, 2}, {3, 4}, {5, 6}}), new int[]{1, 2, 4, 6, 5, 3}, "3x2");
        check(solution.spiralOrder(new int[][]{}), new int[]{}, "空矩阵");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}),
                new int[]{1, 2, 3, 6, 9, 8, 7, 4, 5}, "[暴力] 示例 3x3");
        check(brute.spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}),
                new int[]{1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7}, "[暴力] 示例 3x4");
        check(brute.spiralOrder(new int[][]{{1}}), new int[]{1}, "[暴力] 1x1");
        check(brute.spiralOrder(new int[][]{{1, 2, 3, 4}}), new int[]{1, 2, 3, 4}, "[暴力] 单行 1x4");
        check(brute.spiralOrder(new int[][]{{1}, {2}, {3}, {4}}), new int[]{1, 2, 3, 4}, "[暴力] 单列 4x1");
        check(brute.spiralOrder(new int[][]{{1, 2}, {3, 4}}), new int[]{1, 2, 4, 3}, "[暴力] 2x2");
        check(brute.spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}}), new int[]{1, 2, 3, 6, 5, 4}, "[暴力] 2x3");
        check(brute.spiralOrder(new int[][]{{1, 2}, {3, 4}, {5, 6}}), new int[]{1, 2, 4, 6, 5, 3}, "[暴力] 3x2");
        check(brute.spiralOrder(new int[][]{}), new int[]{}, "[暴力] 空矩阵");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<Integer> spiralOrder(int[][] matrix) {
            List<Integer> res = new ArrayList<>();
            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
                return res;
            }
            int top = 0;
            int bottom = matrix.length - 1;
            int left = 0;
            int right = matrix[0].length - 1;

            while (top <= bottom && left <= right) {
                // 1. 上边：左 -> 右
                for (int j = left; j <= right; j++) {
                    res.add(matrix[top][j]);
                }
                top++;

                // 2. 右边：上 -> 下
                for (int i = top; i <= bottom; i++) {
                    res.add(matrix[i][right]);
                }
                right--;

                // 3. 下边：右 -> 左（仅在 top 仍 <= bottom 时存在）
                if (top <= bottom) {
                    for (int j = right; j >= left; j--) {
                        res.add(matrix[bottom][j]);
                    }
                    bottom--;
                }

                // 4. 左边：下 -> 上（仅在 left 仍 <= right 时存在）
                if (left <= right) {
                    for (int i = bottom; i >= top; i--) {
                        res.add(matrix[i][left]);
                    }
                    left++;
                }
            }
            return res;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：维护 visited 矩阵和方向数组（右/下/左/上），走完 m*n 格，撞墙或已访问则右转。
    // 时间 O(mn) / 空间 O(mn)。
    static class BruteForce {
        public List<Integer> spiralOrder(int[][] matrix) {
            List<Integer> res = new ArrayList<>();
            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
                return res;
            }
            int m = matrix.length;
            int n = matrix[0].length;
            boolean[][] visited = new boolean[m][n];
            int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            int r = 0;
            int c = 0;
            int dir = 0;
            for (int step = 0; step < m * n; step++) {
                res.add(matrix[r][c]);
                visited[r][c] = true;
                int nr = r + dirs[dir][0];
                int nc = c + dirs[dir][1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n || visited[nr][nc]) {
                    dir = (dir + 1) % 4;
                    nr = r + dirs[dir][0];
                    nc = c + dirs[dir][1];
                }
                r = nr;
                c = nc;
            }
            return res;
        }
    }

    private static void check(List<Integer> actual, int[] expected, String label) {
        boolean ok = actual.size() == expected.length;
        if (ok) {
            for (int i = 0; i < expected.length; i++) {
                if (actual.get(i) != expected[i]) {
                    ok = false;
                    break;
                }
            }
        }
        if (ok) passed++; else failed++;
        System.out.printf("%-24s actual=%-32s expected=%-32s %s%n",
                label, actual, java.util.Arrays.toString(expected), ok ? "PASS" : "FAIL");
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
