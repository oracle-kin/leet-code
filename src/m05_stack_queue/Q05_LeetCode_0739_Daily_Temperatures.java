/*
 * ============================================================
 * [必做] 0739. Daily Temperatures
 * 难度：Medium
 * 链接：https://leetcode.com/problems/daily-temperatures/
 * 模块：05 栈与队列
 * 题型标签：单调栈 · 下一个更大
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：对每个位置 i 向后扫描，找第一个温度更高的位置 j，答案为 j - i，找不到为 0；
 *          时间 O(n²) / 空间 O(1)。
 * 2) 优化：单调栈存下标；栈中温度从栈底到栈顶非递增；
 *          当前温度大于栈顶时，栈顶元素找到了下一个更高温度，弹出并记录距离；再把当前下标入栈；
 *          时间 O(n) / 空间 O(n)。
 * 3) 复杂度：时间 O(n)（每个下标入栈、出栈各至多一次）/ 空间 O(n)。
 *
 * 不变量：栈中下标递增，对应温度非递增；栈里保存的是“还没等到更高温度”的下标。
 * 坑：
 *  - 比较用 > 而不是 >=：相等温度不算“更高”，不能弹出；
 *  - 栈存下标而不是温度，方便直接算 i - idx；
 *  - 栈里剩余下标答案保持默认 0；
 *  - 空数组/单元素返回全 0 数组。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m05_stack_queue;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class Q05_LeetCode_0739_Daily_Temperatures {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.dailyTemperatures(new int[] {73, 74, 75, 71, 69, 72, 76, 73}),
                new int[] {1, 1, 4, 2, 1, 1, 0, 0}, "题面示例 1");
        check(solution.dailyTemperatures(new int[] {30, 40, 50, 60}),
                new int[] {1, 1, 1, 0}, "题面示例 2");
        check(solution.dailyTemperatures(new int[] {30, 60, 90}),
                new int[] {1, 1, 0}, "题面示例 3");

        // 边界
        check(solution.dailyTemperatures(new int[] {90, 60, 30}),
                new int[] {0, 0, 0}, "递减无更高");
        check(solution.dailyTemperatures(new int[] {50}),
                new int[] {0}, "单元素");
        check(solution.dailyTemperatures(new int[] {}),
                new int[] {}, "空数组");
        check(solution.dailyTemperatures(new int[] {70, 70, 70}),
                new int[] {0, 0, 0}, "全部相等");
        check(solution.dailyTemperatures(new int[] {71, 70, 72}),
                new int[] {2, 1, 0}, "末尾更高");
        check(solution.dailyTemperatures(new int[] {50, 50, 51}),
                new int[] {2, 1, 0}, "相等后更高");
        check(solution.dailyTemperatures(new int[] {73, 72, 71, 70, 69, 68}),
                new int[] {0, 0, 0, 0, 0, 0}, "长递减");
        check(solution.dailyTemperatures(new int[] {60, 50, 60, 40, 50, 70}),
                new int[] {5, 1, 3, 1, 1, 0}, "多段起伏");
        check(solution.dailyTemperatures(new int[] {40, 40, 41, 41, 42}),
                new int[] {2, 1, 2, 1, 0}, "重复温度分两批");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73}),
                new int[]{1, 1, 4, 2, 1, 1, 0, 0}, "[暴力] 题面示例 1");
        check(brute.dailyTemperatures(new int[]{30, 40, 50, 60}),
                new int[]{1, 1, 1, 0}, "[暴力] 题面示例 2");
        check(brute.dailyTemperatures(new int[]{30, 60, 90}),
                new int[]{1, 1, 0}, "[暴力] 题面示例 3");
        check(brute.dailyTemperatures(new int[]{90, 60, 30}),
                new int[]{0, 0, 0}, "[暴力] 递减无更高");
        check(brute.dailyTemperatures(new int[]{50}),
                new int[]{0}, "[暴力] 单元素");
        check(brute.dailyTemperatures(new int[]{}),
                new int[]{}, "[暴力] 空数组");
        check(brute.dailyTemperatures(new int[]{70, 70, 70}),
                new int[]{0, 0, 0}, "[暴力] 全部相等");
        check(brute.dailyTemperatures(new int[]{71, 70, 72}),
                new int[]{2, 1, 0}, "[暴力] 末尾更高");
        check(brute.dailyTemperatures(new int[]{50, 50, 51}),
                new int[]{2, 1, 0}, "[暴力] 相等后更高");
        check(brute.dailyTemperatures(new int[]{73, 72, 71, 70, 69, 68}),
                new int[]{0, 0, 0, 0, 0, 0}, "[暴力] 长递减");
        check(brute.dailyTemperatures(new int[]{60, 50, 60, 40, 50, 70}),
                new int[]{5, 1, 3, 1, 1, 0}, "[暴力] 多段起伏");
        check(brute.dailyTemperatures(new int[]{40, 40, 41, 41, 42}),
                new int[]{2, 1, 2, 1, 0}, "[暴力] 重复温度分两批");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[] dailyTemperatures(int[] temperatures) {
            if (temperatures == null) {
                return new int[0];
            }
            int n = temperatures.length;
            int[] answer = new int[n];
            Deque<Integer> stack = new ArrayDeque<>(); // 存下标，对应温度非递增

            for (int i = 0; i < n; i++) {
                while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                    // 栈顶等到第一个更高温度 i
                    int idx = stack.pop();
                    answer[idx] = i - idx;
                }
                stack.push(i);
            }
            return answer;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：对每个位置 i 向后扫描，找第一个温度更高的位置 j，答案为 j - i，找不到为 0。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int[] dailyTemperatures(int[] temperatures) {
            if (temperatures == null) {
                return new int[0];
            }
            int n = temperatures.length;
            int[] answer = new int[n];
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (temperatures[j] > temperatures[i]) {
                        answer[i] = j - i;
                        break;
                    }
                }
            }
            return answer;
        }
    }

    private static void check(int[] actual, int[] expected, String label) {
        boolean ok = Arrays.equals(actual, expected);
        System.out.printf("%-20s actual=%-26s expected=%-26s %s%n",
                label, Arrays.toString(actual), Arrays.toString(expected), ok ? "PASS" : "FAIL");
        if (ok) {
            passed++;
        } else {
            failed++;
        }
    }

    private static void summary() {
        System.out.println(failed == 0
                ? "ALL PASS (" + passed + " cases)"
                : "FAILED " + failed + " / " + (passed + failed) + " cases");
    }
}
