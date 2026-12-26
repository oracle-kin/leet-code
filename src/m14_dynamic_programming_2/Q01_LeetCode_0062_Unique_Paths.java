/*
 * ============================================================
 * [必做] 0062. Unique Paths
 * 难度：Medium
 * 链接：https://leetcode.com/problems/unique-paths/
 * 模块：14 动态规划二
 * 题型标签：网格 DP · 路径数
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：dfs 枚举向右/向下所有路径，指数级
 * 2) 优化：dp[i][j] = dp[i-1][j] + dp[i][j-1]，滚动一维数组，第一行初始化为 1
 * 3) 复杂度：时间 O(m*n) / 空间 O(min(m,n))
 *
 * 不变量：dp[j] 更新前是上一行到达 (i-1,j) 的方法数，dp[j-1] 是当前行 (i,j-1) 的方法数。
 * 边界/坑：m=1 或 n=1 只有 1 条路；交换行列让短边做滚动数组；答案保证在 int 范围内。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m14_dynamic_programming_2;

import java.util.Arrays;

public class Q01_LeetCode_0062_Unique_Paths {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int uniquePaths(int m, int n) {
            if (m <= 0 || n <= 0) {
                return 0;
            }
            // 路径数关于行列对称；用短边作为滚动数组长度
            int rows = m;
            int cols = n;
            if (cols > rows) {
                int tmp = rows;
                rows = cols;
                cols = tmp;
            }
            int[] dp = new int[cols];
            Arrays.fill(dp, 1); // 第一行：只能一直向右
            for (int i = 1; i < rows; i++) {
                for (int j = 1; j < cols; j++) {
                    // dp[j] 旧值=上方，dp[j-1] 新值=左方
                    dp[j] += dp[j - 1];
                }
            }
            return dp[cols - 1];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 3x7", s.uniquePaths(3, 7), 28);
        check("示例2 3x2", s.uniquePaths(3, 2), 3);
        check("1x1", s.uniquePaths(1, 1), 1);
        check("1x5", s.uniquePaths(1, 5), 1);
        check("5x1", s.uniquePaths(5, 1), 1);
        check("10x10", s.uniquePaths(10, 10), 48620);
        check("18x17 接近 int 边界", s.uniquePaths(18, 17), 1166803110);
        check("非法 0 行", s.uniquePaths(0, 5), 0);

        // 暴力解法：只跑规模可控的用例（18x17 路径数约 11 亿，dfs 枚举不可行）
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 3x7", brute.uniquePaths(3, 7), 28);
        check("[暴力] 示例2 3x2", brute.uniquePaths(3, 2), 3);
        check("[暴力] 1x1", brute.uniquePaths(1, 1), 1);
        check("[暴力] 1x5", brute.uniquePaths(1, 5), 1);
        check("[暴力] 5x1", brute.uniquePaths(5, 1), 1);
        check("[暴力] 10x10", brute.uniquePaths(10, 10), 48620);
        check("[暴力] 非法 0 行", brute.uniquePaths(0, 5), 0);
        printSummary();
    }

    // 暴力解法：dfs 枚举向右/向下所有路径。时间 O(C(m+n, m)) / 空间 O(m+n)（递归栈）。
    static class BruteForce {
        public int uniquePaths(int m, int n) {
            if (m <= 0 || n <= 0) {
                return 0;
            }
            return dfs(0, 0, m, n);
        }

        private int dfs(int i, int j, int m, int n) {
            if (i == m - 1 && j == n - 1) {
                return 1;
            }
            int paths = 0;
            if (i + 1 < m) {
                paths += dfs(i + 1, j, m, n);
            }
            if (j + 1 < n) {
                paths += dfs(i, j + 1, m, n);
            }
            return paths;
        }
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
