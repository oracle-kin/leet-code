/*
 * ============================================================
 * [必做] 0064. Minimum Path Sum
 * 难度：Medium
 * 链接：https://leetcode.com/problems/minimum-path-sum/
 * 模块：14 动态规划二
 * 题型标签：网格 DP · 最小路径和
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：dfs 枚举所有向右/向下路径求和，指数级
 * 2) 优化：dp[j] = min(上方 dp[j], 左方 dp[j-1]) + grid[i][j]，一维滚动
 * 3) 复杂度：时间 O(m*n) / 空间 O(n)
 *
 * 不变量：dp[j] 更新前是上一行到达 (i-1,j) 的最小和，dp[j-1] 是当前行 (i,j-1) 的最小和。
 * 边界/坑：第一行只能从左边来，第一列只能从上边来；空网格返回 0；grid 元素非负。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m14_dynamic_programming_2;

public class Q02_LeetCode_0064_Minimum_Path_Sum {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int minPathSum(int[][] grid) {
            if (grid == null || grid.length == 0 || grid[0].length == 0) {
                return 0;
            }
            int rows = grid.length;
            int cols = grid[0].length;
            int[] dp = new int[cols];
            dp[0] = grid[0][0];
            // 第一行只能从左边走过来
            for (int j = 1; j < cols; j++) {
                dp[j] = dp[j - 1] + grid[0][j];
            }
            for (int i = 1; i < rows; i++) {
                // 第一列只能从上边走过来
                dp[0] += grid[i][0];
                for (int j = 1; j < cols; j++) {
                    dp[j] = Math.min(dp[j], dp[j - 1]) + grid[i][j];
                }
            }
            return dp[cols - 1];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1", s.minPathSum(new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7);
        check("示例2", s.minPathSum(new int[][]{{1, 2, 3}, {4, 5, 6}}), 12);
        check("单格 [5]", s.minPathSum(new int[][]{{5}}), 5);
        check("全零 2x2", s.minPathSum(new int[][]{{0, 0}, {0, 0}}), 0);
        check("2x2", s.minPathSum(new int[][]{{1, 2}, {3, 4}}), 7);
        check("单行", s.minPathSum(new int[][]{{1, 2, 3, 4, 5}}), 15);
        check("单列", s.minPathSum(new int[][]{{1}, {2}, {3}}), 6);
        check("空网格", s.minPathSum(new int[][]{}), 0);
        check("200x200 全 100 边界", s.minPathSum(gridOf(200, 200, 100)), 39900);

        // 暴力解法：只跑小网格用例（200x200 路径数指数级，dfs 枚举不可行）
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1", brute.minPathSum(new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7);
        check("[暴力] 示例2", brute.minPathSum(new int[][]{{1, 2, 3}, {4, 5, 6}}), 12);
        check("[暴力] 单格 [5]", brute.minPathSum(new int[][]{{5}}), 5);
        check("[暴力] 全零 2x2", brute.minPathSum(new int[][]{{0, 0}, {0, 0}}), 0);
        check("[暴力] 2x2", brute.minPathSum(new int[][]{{1, 2}, {3, 4}}), 7);
        check("[暴力] 单行", brute.minPathSum(new int[][]{{1, 2, 3, 4, 5}}), 15);
        check("[暴力] 单列", brute.minPathSum(new int[][]{{1}, {2}, {3}}), 6);
        check("[暴力] 空网格", brute.minPathSum(new int[][]{}), 0);
        printSummary();
    }

    // 暴力解法：dfs 枚举所有向右/向下路径并求路径和。时间指数级 / 空间 O(m+n)（递归栈）。
    static class BruteForce {
        public int minPathSum(int[][] grid) {
            if (grid == null || grid.length == 0 || grid[0].length == 0) {
                return 0;
            }
            return dfs(grid, 0, 0);
        }

        private int dfs(int[][] grid, int i, int j) {
            if (i == grid.length - 1 && j == grid[0].length - 1) {
                return grid[i][j];
            }
            int best = Integer.MAX_VALUE;
            if (i + 1 < grid.length) {
                best = Math.min(best, grid[i][j] + dfs(grid, i + 1, j));
            }
            if (j + 1 < grid[0].length) {
                best = Math.min(best, grid[i][j] + dfs(grid, i, j + 1));
            }
            return best;
        }
    }

    private static int[][] gridOf(int rows, int cols, int value) {
        int[][] grid = new int[rows][cols];
        for (int[] row : grid) {
            java.util.Arrays.fill(row, value);
        }
        return grid;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) {
            passed++;
        } else {
            failed++;
        }
        System.out.println((ok ? "PASS" : "FAIL") + " | " + name + " | actual=" + actual
                + (ok ? "" : " expected=" + expected));
    }

    private static void printSummary() {
        System.out.println("SUMMARY: " + (failed == 0 ? "ALL PASS" : failed + " FAILED")
                + " (" + passed + "/" + (passed + failed) + ")");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
