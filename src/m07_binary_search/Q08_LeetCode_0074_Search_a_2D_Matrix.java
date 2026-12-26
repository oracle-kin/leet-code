/*
 * ============================================================
 * [选做] 0074. Search a 2D Matrix
 * 难度：Medium
 * 链接：https://leetcode.com/problems/search-a-2d-matrix/
 * 模块：07 二分查找
 * 题型标签：二维矩阵 · 二分
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：逐行逐列扫描找 target → O(mn)
 * 2) 优化：把 m×n 矩阵按行展开成有序一维数组，一次二分；下标 mid 映射为 (mid/n, mid%n)
 * 3) 复杂度：时间 O(log(mn)) / 空间 O(1)
 *
 * 不变量：虚拟一维数组的下标 [left, right] 内可能含 target；按行展开后整体严格递增。
 * 坑：空矩阵或空行直接返回 false；映射用 mid / n 与 mid % n（n 为列数）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m07_binary_search;

public class Q08_LeetCode_0074_Search_a_2D_Matrix {

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] m1 = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        check("示例1 找到 3", s.searchMatrix(m1, 3), true);
        check("示例2 找不到 13", s.searchMatrix(m1, 13), false);
        check("单元素命中", s.searchMatrix(new int[][]{{1}}, 1), true);
        check("单元素未命中", s.searchMatrix(new int[][]{{1}}, 2), false);
        check("2x2 命中 5", s.searchMatrix(new int[][]{{1, 3}, {5, 7}}, 5), true);
        check("2x2 未命中 4", s.searchMatrix(new int[][]{{1, 3}, {5, 7}}, 4), false);
        check("单行命中", s.searchMatrix(new int[][]{{1, 3, 5}}, 3), true);
        check("单行未命中", s.searchMatrix(new int[][]{{1, 3, 5}}, 4), false);
        check("单列命中", s.searchMatrix(new int[][]{{1}, {3}, {5}}, 5), true);
        check("单列未命中", s.searchMatrix(new int[][]{{1}, {3}, {5}}, 2), false);
        check("空矩阵", s.searchMatrix(new int[][]{}, 1), false);
        check("空行矩阵", s.searchMatrix(new int[][]{{}}, 1), false);
        check("负数命中 -1", s.searchMatrix(new int[][]{{-5, -1}, {0, 2}}, -1), true);
        check("负数未命中 -3", s.searchMatrix(new int[][]{{-5, -1}, {0, 2}}, -3), false);
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        int[][] bm1 = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        check("[暴力] 示例1 找到 3", brute.searchMatrix(bm1, 3), true);
        check("[暴力] 示例2 找不到 13", brute.searchMatrix(bm1, 13), false);
        check("[暴力] 单元素命中", brute.searchMatrix(new int[][]{{1}}, 1), true);
        check("[暴力] 单元素未命中", brute.searchMatrix(new int[][]{{1}}, 2), false);
        check("[暴力] 2x2 命中 5", brute.searchMatrix(new int[][]{{1, 3}, {5, 7}}, 5), true);
        check("[暴力] 2x2 未命中 4", brute.searchMatrix(new int[][]{{1, 3}, {5, 7}}, 4), false);
        check("[暴力] 单行命中", brute.searchMatrix(new int[][]{{1, 3, 5}}, 3), true);
        check("[暴力] 单行未命中", brute.searchMatrix(new int[][]{{1, 3, 5}}, 4), false);
        check("[暴力] 单列命中", brute.searchMatrix(new int[][]{{1}, {3}, {5}}, 5), true);
        check("[暴力] 单列未命中", brute.searchMatrix(new int[][]{{1}, {3}, {5}}, 2), false);
        check("[暴力] 空矩阵", brute.searchMatrix(new int[][]{}, 1), false);
        check("[暴力] 空行矩阵", brute.searchMatrix(new int[][]{{}}, 1), false);
        check("[暴力] 负数命中 -1", brute.searchMatrix(new int[][]{{-5, -1}, {0, 2}}, -1), true);
        check("[暴力] 负数未命中 -3", brute.searchMatrix(new int[][]{{-5, -1}, {0, 2}}, -3), false);
        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean searchMatrix(int[][] matrix, int target) {
            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
                return false;
            }
            int m = matrix.length;
            int n = matrix[0].length;
            int left = 0;
            int right = m * n - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                int val = matrix[mid / n][mid % n];
                if (val == target) {
                    return true;
                }
                if (val < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return false;
        }
    }

    // 暴力解法：逐行逐列扫描找 target。
    // 时间 O(mn) / 空间 O(1)。
    static class BruteForce {
        public boolean searchMatrix(int[][] matrix, int target) {
            if (matrix == null) {
                return false;
            }
            for (int[] row : matrix) {
                for (int val : row) {
                    if (val == target) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private static int passed = 0, failed = 0;

    private static void check(String label, boolean actual, boolean expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " | " + label + " | actual=" + actual + " expected=" + expected);
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILURES: " + failed + ", passed: " + passed);
    }
}
