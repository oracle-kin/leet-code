/*
 * ============================================================
 * [必做] 0239. Sliding Window Maximum
 * 难度：Hard
 * 链接：https://leetcode.com/problems/sliding-window-maximum/
 * 模块：18 经典hard
 * 题型标签：单调队列 · 窗口最大
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：每个长度为 k 的窗口线性扫描求最大值；时间 O(nk) / 空间 O(1)。
 * 2) 优化：单调递减双端队列存下标；右端入队前弹出所有 <= 当前值的队尾（它们不可能再成为
 *    后续窗口最大值），左端弹出滑出窗口的下标；队首即窗口最大值。
 * 3) 复杂度：时间 O(n) / 空间 O(k)（结果数组 O(n-k+1) 不计）
 *
 * 不变量：队列内下标递增、对应值严格递减；队首始终是当前窗口最大值的下标。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m18_classic_hard;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class Q04_LeetCode_0239_Sliding_Window_Maximum {

    public static void main(String[] args) {
        Solution solution = new Solution();
        BruteForce brute = new BruteForce();
        int passed = 0, failed = 0;

        // 题面示例
        if (check(solution.maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3),
                new int[]{3, 3, 5, 5, 6, 7}, "[1,3,-1,-3,5,3,6,7], k=3")) passed++; else failed++;
        if (check(solution.maxSlidingWindow(new int[]{1}, 1),
                new int[]{1}, "[1], k=1")) passed++; else failed++;

        // 边界：k=1、k=n、k>n、空数组、重复值、单调序列、负数与极值
        if (check(solution.maxSlidingWindow(new int[]{1, -1}, 1),
                new int[]{1, -1}, "[1,-1], k=1")) passed++; else failed++;
        if (check(solution.maxSlidingWindow(new int[]{9, 11}, 2),
                new int[]{11}, "[9,11], k=2")) passed++; else failed++;
        if (check(solution.maxSlidingWindow(new int[]{4, -2}, 2),
                new int[]{4}, "[4,-2], k=2")) passed++; else failed++;
        if (check(solution.maxSlidingWindow(new int[]{1, 3, 1, 2, 0, 5}, 3),
                new int[]{3, 3, 2, 5}, "[1,3,1,2,0,5], k=3")) passed++; else failed++;
        if (check(solution.maxSlidingWindow(new int[]{5, 5, 5, 5}, 2),
                new int[]{5, 5, 5}, "[5,5,5,5], k=2")) passed++; else failed++;
        if (check(solution.maxSlidingWindow(new int[]{1, 2, 3, 4}, 2),
                new int[]{2, 3, 4}, "[1,2,3,4], k=2")) passed++; else failed++;
        if (check(solution.maxSlidingWindow(new int[]{4, 3, 2, 1}, 2),
                new int[]{4, 3, 2}, "[4,3,2,1], k=2")) passed++; else failed++;
        if (check(solution.maxSlidingWindow(new int[]{}, 3),
                new int[]{}, "[] 空数组")) passed++; else failed++;
        if (check(solution.maxSlidingWindow(new int[]{1, 2}, 3),
                new int[]{}, "k > n")) passed++; else failed++;
        if (check(solution.maxSlidingWindow(
                        new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE}, 2),
                new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, "int 极值")) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍
        if (check(brute.maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3),
                new int[]{3, 3, 5, 5, 6, 7}, "[暴力] [1,3,-1,-3,5,3,6,7], k=3")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(new int[]{1}, 1),
                new int[]{1}, "[暴力] [1], k=1")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(new int[]{1, -1}, 1),
                new int[]{1, -1}, "[暴力] [1,-1], k=1")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(new int[]{9, 11}, 2),
                new int[]{11}, "[暴力] [9,11], k=2")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(new int[]{4, -2}, 2),
                new int[]{4}, "[暴力] [4,-2], k=2")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(new int[]{1, 3, 1, 2, 0, 5}, 3),
                new int[]{3, 3, 2, 5}, "[暴力] [1,3,1,2,0,5], k=3")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(new int[]{5, 5, 5, 5}, 2),
                new int[]{5, 5, 5}, "[暴力] [5,5,5,5], k=2")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(new int[]{1, 2, 3, 4}, 2),
                new int[]{2, 3, 4}, "[暴力] [1,2,3,4], k=2")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(new int[]{4, 3, 2, 1}, 2),
                new int[]{4, 3, 2}, "[暴力] [4,3,2,1], k=2")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(new int[]{}, 3),
                new int[]{}, "[暴力] [] 空数组")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(new int[]{1, 2}, 3),
                new int[]{}, "[暴力] k > n")) passed++;
        else failed++;
        if (check(brute.maxSlidingWindow(
                        new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE}, 2),
                new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, "[暴力] int 极值")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[] maxSlidingWindow(int[] nums, int k) {
            if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
                return new int[0];
            }
            int n = nums.length;
            int[] res = new int[n - k + 1];
            Deque<Integer> dq = new ArrayDeque<>(); // 存下标
            for (int i = 0; i < n; i++) {
                // 队首下标已滑出窗口 [i-k+1, i]
                while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                    dq.pollFirst();
                }
                // 队尾对应值 <= 当前值，将来不可能再成为最大值，直接淘汰
                while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                    dq.pollLast();
                }
                dq.offerLast(i);
                if (i >= k - 1) {
                    res[i - k + 1] = nums[dq.peekFirst()];
                }
            }
            return res;
        }
    }

    // 暴力解法：对每个长度为 k 的窗口线性扫描求最大值。
    // 时间 O(n·k) / 空间 O(1)（结果数组不计）。
    static class BruteForce {
        public int[] maxSlidingWindow(int[] nums, int k) {
            if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
                return new int[0];
            }
            int n = nums.length;
            int[] res = new int[n - k + 1];
            for (int start = 0; start + k <= n; start++) {
                int max = nums[start];
                for (int j = start + 1; j < start + k; j++) {
                    max = Math.max(max, nums[j]);
                }
                res[start] = max;
            }
            return res;
        }
    }

    private static boolean check(int[] actual, int[] expected, String label) {
        boolean ok = Arrays.equals(actual, expected);
        System.out.printf("%-34s actual=%s expected=%s %s%n",
                label, Arrays.toString(actual), Arrays.toString(expected), ok ? "PASS" : "FAIL");
        return ok;
    }
}
