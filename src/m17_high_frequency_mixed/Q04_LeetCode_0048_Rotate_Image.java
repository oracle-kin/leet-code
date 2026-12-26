/*
 * ============================================================
 * [必做] 0048. Rotate Image
 * 难度：Medium
 * 链接：https://leetcode.com/problems/rotate-image/
 * 模块：17 高频混合
 * 题型标签：矩阵 · 旋转
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：复制原矩阵，按 new[j][n-1-i] = old[i][j] 写入 → O(n²) / O(n²) 额外空间。
 * 2) 优化：顺时针旋转 90° = 先沿主对角线转置，再翻转每一行（左右镜像）；原地交换。
 * 3) 复杂度：时间 O(n²) / 空间 O(1)。
 *
 * 不变量：转置后 a[i][j] = 原 a[j][i]；每行反转后 a[i][j] = 转置前 a[i][n-1-j] = 原 a[n-1-j][i]，
 *        正是顺时针旋转 90° 的目标位置。
 * 坑：转置只遍历上三角 j > i，否则会交换两次等于没转；n=1 无需操作。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.Arrays;

public class Q04_LeetCode_0048_Rotate_Image {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        int[][] m1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        solution.rotate(m1);
        check(m1, new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, "示例 3x3");

        int[][] m2 = {{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}};
        solution.rotate(m2);
        check(m2, new int[][]{{15, 13, 2, 5}, {14, 3, 4, 1}, {12, 6, 8, 9}, {16, 7, 10, 11}},
                "示例 4x4");

        // 边界：1x1、2x2、负数
        int[][] m3 = {{1}};
        solution.rotate(m3);
        check(m3, new int[][]{{1}}, "1x1 不变");

        int[][] m4 = {{1, 2}, {3, 4}};
        solution.rotate(m4);
        check(m4, new int[][]{{3, 1}, {4, 2}}, "2x2");

        int[][] m5 = {{-1, -2}, {-3, -4}};
        solution.rotate(m5);
        check(m5, new int[][]{{-3, -1}, {-4, -2}}, "2x2 负数");

        int[][] m6 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        solution.rotate(m6);
        solution.rotate(m6);
        solution.rotate(m6);
        solution.rotate(m6);
        check(m6, new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, "旋转 4 次还原");

        // 暴力解法：同一批场景再跑一遍（每次使用全新矩阵）
        BruteForce brute = new BruteForce();

        int[][] bm1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        brute.rotate(bm1);
        check(bm1, new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, "[暴力] 示例 3x3");

        int[][] bm2 = {{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}};
        brute.rotate(bm2);
        check(bm2, new int[][]{{15, 13, 2, 5}, {14, 3, 4, 1}, {12, 6, 8, 9}, {16, 7, 10, 11}},
                "[暴力] 示例 4x4");

        int[][] bm3 = {{1}};
        brute.rotate(bm3);
        check(bm3, new int[][]{{1}}, "[暴力] 1x1 不变");

        int[][] bm4 = {{1, 2}, {3, 4}};
        brute.rotate(bm4);
        check(bm4, new int[][]{{3, 1}, {4, 2}}, "[暴力] 2x2");

        int[][] bm5 = {{-1, -2}, {-3, -4}};
        brute.rotate(bm5);
        check(bm5, new int[][]{{-3, -1}, {-4, -2}}, "[暴力] 2x2 负数");

        int[][] bm6 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        brute.rotate(bm6);
        brute.rotate(bm6);
        brute.rotate(bm6);
        brute.rotate(bm6);
        check(bm6, new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, "[暴力] 旋转 4 次还原");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public void rotate(int[][] matrix) {
            int n = matrix.length;
            // 1. 沿主对角线转置：只交换上三角，避免换回原样
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    int tmp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = tmp;
                }
            }
            // 2. 每一行左右翻转
            for (int i = 0; i < n; i++) {
                for (int l = 0, r = n - 1; l < r; l++, r--) {
                    int tmp = matrix[i][l];
                    matrix[i][l] = matrix[i][r];
                    matrix[i][r] = tmp;
                }
            }
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：复制原矩阵，按 new[j][n-1-i] = old[i][j] 写入。
    // 时间 O(n²) / 空间 O(n²)。
    static class BruteForce {
        public void rotate(int[][] matrix) {
            int n = matrix.length;
            int[][] copy = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    copy[i][j] = matrix[i][j];
                }
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    matrix[j][n - 1 - i] = copy[i][j];
                }
            }
        }
    }

    private static void check(int[][] actual, int[][] expected, String label) {
        boolean ok = Arrays.deepEquals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.printf("%-24s %s%n%s%n", label, ok ? "PASS" : "FAIL",
                ok ? "" : "  actual  =" + Arrays.deepToString(actual)
                        + "\n  expected=" + Arrays.deepToString(expected));
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
