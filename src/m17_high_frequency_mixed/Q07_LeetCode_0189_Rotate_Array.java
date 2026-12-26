/*
 * ============================================================
 * [必做] 0189. Rotate Array
 * 难度：Medium
 * 链接：https://leetcode.com/problems/rotate-array/
 * 模块：17 高频混合
 * 题型标签：旋转数组 · 三次反转
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：每次把最后一个元素搬到前面，重复 k 次（或复制到新数组）→ O(n*k) / O(n)。
 * 2) 优化：k 对 n 取模；先整体反转，再反转前 k 个，最后反转后 n-k 个；原地三次反转。
 * 3) 复杂度：时间 O(n) / 空间 O(1)。
 *
 * 不变量：整体反转把「后 k 个 / 前 n-k 个」顺序都倒置；分别再反转两段后，段内顺序恢复，
 *        但两段整体位置已交换，得到右移 k 位的结果。
 * 坑：k 可能大于 n，必须先 k %= n；k==0 或 n<=1 直接返回；
 *     第二次反转区间是 [0, k-1]，第三次是 [k, n-1]。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m17_high_frequency_mixed;

import java.util.Arrays;

public class Q07_LeetCode_0189_Rotate_Array {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public void rotate(int[] nums, int k) {
            int n = nums.length;
            if (n <= 1) {
                return;
            }
            k %= n;
            if (k == 0) {
                return;
            }
            // 1. 整体反转
            reverse(nums, 0, n - 1);
            // 2. 反转前 k 个
            reverse(nums, 0, k - 1);
            // 3. 反转后 n-k 个
            reverse(nums, k, n - 1);
        }

        private void reverse(int[] nums, int l, int r) {
            while (l < r) {
                int tmp = nums[l];
                nums[l] = nums[r];
                nums[r] = tmp;
                l++;
                r--;
            }
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution, new int[]{1, 2, 3, 4, 5, 6, 7}, 3,
                new int[]{5, 6, 7, 1, 2, 3, 4}, "示例 k=3");
        check(solution, new int[]{-1, -100, 3, 99}, 2,
                new int[]{3, 99, -1, -100}, "示例 k=2");

        // 边界：k > n、k == n、k == 0、单元素、两元素
        check(solution, new int[]{1, 2}, 3, new int[]{2, 1}, "k > n 取模");
        check(solution, new int[]{1, 2, 3, 4}, 4, new int[]{1, 2, 3, 4}, "k == n 不变");
        check(solution, new int[]{1, 2, 3}, 0, new int[]{1, 2, 3}, "k == 0 不变");
        check(solution, new int[]{1}, 1, new int[]{1}, "单元素");
        check(solution, new int[]{1, 2, 3}, 6, new int[]{1, 2, 3}, "k == 2n 不变");
        check(solution, new int[]{1, 2, 3}, 1, new int[]{3, 1, 2}, "k=1");
        check(solution, new int[]{1, 2, 3, 4, 5}, 4, new int[]{2, 3, 4, 5, 1}, "k=n-1");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute, new int[]{1, 2, 3, 4, 5, 6, 7}, 3,
                new int[]{5, 6, 7, 1, 2, 3, 4}, "[暴力] 示例 k=3");
        check(brute, new int[]{-1, -100, 3, 99}, 2,
                new int[]{3, 99, -1, -100}, "[暴力] 示例 k=2");
        check(brute, new int[]{1, 2}, 3, new int[]{2, 1}, "[暴力] k > n 取模");
        check(brute, new int[]{1, 2, 3, 4}, 4, new int[]{1, 2, 3, 4}, "[暴力] k == n 不变");
        check(brute, new int[]{1, 2, 3}, 0, new int[]{1, 2, 3}, "[暴力] k == 0 不变");
        check(brute, new int[]{1}, 1, new int[]{1}, "[暴力] 单元素");
        check(brute, new int[]{1, 2, 3}, 6, new int[]{1, 2, 3}, "[暴力] k == 2n 不变");
        check(brute, new int[]{1, 2, 3}, 1, new int[]{3, 1, 2}, "[暴力] k=1");
        check(brute, new int[]{1, 2, 3, 4, 5}, 4, new int[]{2, 3, 4, 5, 1}, "[暴力] k=n-1");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(BruteForce brute, int[] input, int k, int[] expected, String label) {
        int[] actual = input.clone();
        brute.rotate(actual, k);
        boolean ok = Arrays.equals(actual, expected);
        if (ok) passed++;
        else failed++;
        System.out.printf("%-22s k=%-2d actual=%-20s expected=%-20s %s%n",
                label, k, Arrays.toString(actual), Arrays.toString(expected), ok ? "PASS" : "FAIL");
    }

    private static void check(Solution solution, int[] input, int k, int[] expected, String label) {
        int[] actual = input.clone();
        solution.rotate(actual, k);
        boolean ok = Arrays.equals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.printf("%-22s k=%-2d actual=%-20s expected=%-20s %s%n",
                label, k, Arrays.toString(actual), Arrays.toString(expected), ok ? "PASS" : "FAIL");
    }

    // 暴力解法：每次把最后一个元素搬到最前面，重复 k % n 次。
    // 时间 O(n·k) / 空间 O(1)。
    static class BruteForce {
        public void rotate(int[] nums, int k) {
            int n = nums.length;
            if (n <= 1) {
                return;
            }
            k %= n;
            for (int t = 0; t < k; t++) {
                int last = nums[n - 1];
                for (int i = n - 1; i > 0; i--) {
                    nums[i] = nums[i - 1];
                }
                nums[0] = last;
            }
        }
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
