/*
 * ============================================================
 * [必做] 0073. Set Matrix Zeroes
 * 难度：Medium
 * 链接：https://leetcode.com/problems/set-matrix-zeroes/
 * 模块：17 高频混合
 * 题型标签：矩阵 · 置零
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：记录所有 0 的行列集合（或复制矩阵），再按标记置零 → O(mn) 时间 / O(m+n) 或 O(mn) 空间。
 * 2) 优化：原地标记：用第 0 行标记哪些列要置零、第 0 列标记哪些行要置零；
 *          第 0 行/列自身是否置零用两个布尔变量先记下，避免标记污染原信息。
 * 3) 复杂度：时间 O(mn) / 空间 O(1)。
 *
 * 不变量：matrix[0][j]==0 表示第 j 列需要清零；matrix[i][0]==0 表示第 i 行需要清零。
 * 坑：必须先分别扫描第一行、第一列得到 firstRowZero/firstColZero，再扫描内部区域写标记，
 *     否则先写标记会让第 0 列的 0「污染」firstColZero 判断；最后单独处理第 0 行/列。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.Arrays;

public class Q05_LeetCode_0073_Set_Matrix_Zeroes {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        int[][] m1 = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        solution.setZeroes(m1);
        check(m1, new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}, "示例 3x3 中心 0");

        int[][] m2 = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
        solution.setZeroes(m2);
        check(m2, new int[][]{{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}}, "示例 3x4 首尾 0");

        // 边界：无 0、单格、只有第 0 行/列有 0、内部 0 影响首行首列、重复 0
        int[][] m3 = {{1, 2, 3}, {4, 5, 6}};
        solution.setZeroes(m3);
        check(m3, new int[][]{{1, 2, 3}, {4, 5, 6}}, "无 0 不变");

        int[][] m4 = {{0}};
        solution.setZeroes(m4);
        check(m4, new int[][]{{0}}, "1x1 为 0");

        int[][] m5 = {{1, 0, 3}, {4, 5, 6}};
        solution.setZeroes(m5);
        check(m5, new int[][]{{0, 0, 0}, {4, 0, 6}}, "第 0 行有 0");

        int[][] m6 = {{0, 1}, {2, 3}};
        solution.setZeroes(m6);
        check(m6, new int[][]{{0, 0}, {0, 3}}, "第 0 列有 0");

        int[][] m7 = {{1, 2, 3}, {4, 0, 6}, {7, 8, 9}};
        solution.setZeroes(m7);
        check(m7, new int[][]{{1, 0, 3}, {0, 0, 0}, {7, 0, 9}}, "内部 0 标记首行首列");

        int[][] m8 = {{1, 1}, {0, 0}};
        solution.setZeroes(m8);
        check(m8, new int[][]{{0, 0}, {0, 0}}, "整行为 0");

        int[][] m9 = {{0, 1}, {2, 3}, {4, 5}};
        solution.setZeroes(m9);
        check(m9, new int[][]{{0, 0}, {0, 3}, {0, 5}}, "第 0 行 0 影响整列");

        // 暴力解法：同一批用例再跑一遍（每次使用全新矩阵）
        BruteForce brute = new BruteForce();

        int[][] bm1 = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        brute.setZeroes(bm1);
        check(bm1, new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}, "[暴力] 示例 3x3 中心 0");

        int[][] bm2 = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
        brute.setZeroes(bm2);
        check(bm2, new int[][]{{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}}, "[暴力] 示例 3x4 首尾 0");

        int[][] bm3 = {{1, 2, 3}, {4, 5, 6}};
        brute.setZeroes(bm3);
        check(bm3, new int[][]{{1, 2, 3}, {4, 5, 6}}, "[暴力] 无 0 不变");

        int[][] bm4 = {{0}};
        brute.setZeroes(bm4);
        check(bm4, new int[][]{{0}}, "[暴力] 1x1 为 0");

        int[][] bm5 = {{1, 0, 3}, {4, 5, 6}};
        brute.setZeroes(bm5);
        check(bm5, new int[][]{{0, 0, 0}, {4, 0, 6}}, "[暴力] 第 0 行有 0");

        int[][] bm6 = {{0, 1}, {2, 3}};
        brute.setZeroes(bm6);
        check(bm6, new int[][]{{0, 0}, {0, 3}}, "[暴力] 第 0 列有 0");

        int[][] bm7 = {{1, 2, 3}, {4, 0, 6}, {7, 8, 9}};
        brute.setZeroes(bm7);
        check(bm7, new int[][]{{1, 0, 3}, {0, 0, 0}, {7, 0, 9}}, "[暴力] 内部 0 标记首行首列");

        int[][] bm8 = {{1, 1}, {0, 0}};
        brute.setZeroes(bm8);
        check(bm8, new int[][]{{0, 0}, {0, 0}}, "[暴力] 整行为 0");

        int[][] bm9 = {{0, 1}, {2, 3}, {4, 5}};
        brute.setZeroes(bm9);
        check(bm9, new int[][]{{0, 0}, {0, 3}, {0, 5}}, "[暴力] 第 0 行 0 影响整列");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public void setZeroes(int[][] matrix) {
            int m = matrix.length;
            int n = matrix[0].length;

            // 先单独记录第 0 行 / 第 0 列原本是否含 0（它们同时充当标记数组）
            boolean firstRowZero = false;
            boolean firstColZero = false;
            for (int j = 0; j < n; j++) {
                if (matrix[0][j] == 0) {
                    firstRowZero = true;
                }
            }
            for (int i = 0; i < m; i++) {
                if (matrix[i][0] == 0) {
                    firstColZero = true;
                }
            }

            // 扫描内部区域：用第 0 行/列记录需要置零的行列
            for (int i = 1; i < m; i++) {
                for (int j = 1; j < n; j++) {
                    if (matrix[i][j] == 0) {
                        matrix[i][0] = 0;
                        matrix[0][j] = 0;
                    }
                }
            }

            // 根据标记清零内部区域
            for (int i = 1; i < m; i++) {
                for (int j = 1; j < n; j++) {
                    if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                        matrix[i][j] = 0;
                    }
                }
            }

            // 最后处理第 0 行 / 第 0 列自身
            if (firstRowZero) {
                for (int j = 0; j < n; j++) {
                    matrix[0][j] = 0;
                }
            }
            if (firstColZero) {
                for (int i = 0; i < m; i++) {
                    matrix[i][0] = 0;
                }
            }
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：先记录所有含 0 的行和列，再统一置零。
    // 时间 O(mn) / 空间 O(m+n)。
    static class BruteForce {
        public void setZeroes(int[][] matrix) {
            int m = matrix.length;
            int n = matrix[0].length;
            boolean[] rowZero = new boolean[m];
            boolean[] colZero = new boolean[n];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (matrix[i][j] == 0) {
                        rowZero[i] = true;
                        colZero[j] = true;
                    }
                }
            }
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (rowZero[i] || colZero[j]) {
                        matrix[i][j] = 0;
                    }
                }
            }
        }
    }

    private static void check(int[][] actual, int[][] expected, String label) {
        boolean ok = Arrays.deepEquals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.printf("%-28s %s%n", label, ok ? "PASS" : "FAIL");
        if (!ok) {
            System.out.println("  actual  =" + Arrays.deepToString(actual));
            System.out.println("  expected=" + Arrays.deepToString(expected));
        }
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
