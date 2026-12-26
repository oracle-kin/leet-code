/*
 * ============================================================
 * [必做] 1004. Max Consecutive Ones III
 * 难度：Medium
 * 链接：https://leetcode.com/problems/max-consecutive-ones-iii/
 * 模块：04 滑动窗口
 * 题型标签：变长窗口 · 至多 K 个 0
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举每个左端点，向右累加 0 的个数，记录 0 不超过 k 的最长区间；
 *          时间 O(n²) / 空间 O(1)。
 * 2) 优化：滑动窗口；把窗口内 0 全部翻成 1，合法条件是窗口内 0 的个数 <= k；
 *          右指针加入新元素，0 超过 k 时左指针收缩到合法；时间 O(n) / 空间 O(1)。
 * 3) 复杂度：时间 O(n)（每个元素进入/离开窗口一次）/ 空间 O(1)。
 *
 * 不变量：窗口 [left, right] 内 0 的个数 zeros 始终 <= k，因此整个窗口可以变成连续 1。
 * 坑：
 *  - 只有元素为 0 时 zeros 才增减；
 *  - 收缩用 while (zeros > k)，不能只 if；
 *  - k = 0 时退化为最长连续 1；k 足够大时答案为 n；
 *  - 空数组返回 0；全 1 数组直接得 n。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m04_sliding_window;

public class Q06_LeetCode_1004_Max_Consecutive_Ones_III {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.longestOnes(new int[] {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2), 6, "题面示例 1");
        check(solution.longestOnes(new int[] {0, 0, 1, 1, 1, 0, 0}, 0), 3, "题面示例 2");

        // 边界
        check(solution.longestOnes(new int[] {1, 1, 1, 1}, 0), 4, "全 1 k=0");
        check(solution.longestOnes(new int[] {0, 0, 0}, 0), 0, "全 0 k=0");
        check(solution.longestOnes(new int[] {0, 0, 0}, 3), 3, "全 0 k 足够");
        check(solution.longestOnes(new int[] {1, 0, 1, 0, 1}, 1), 3, "交替 k=1");
        check(solution.longestOnes(new int[] {1, 0, 1, 0, 1}, 2), 5, "交替 k=2");
        check(solution.longestOnes(new int[] {}, 0), 0, "空数组");
        check(solution.longestOnes(new int[] {0}, 1), 1, "单 0 k=1");
        check(solution.longestOnes(new int[] {0}, 0), 0, "单 0 k=0");
        check(solution.longestOnes(new int[] {1, 0, 0, 1, 1, 1, 0, 1}, 1), 5, "中间连续 1");
        check(solution.longestOnes(new int[] {1, 1, 0, 1, 1}, 0), 2, "k=0 两端");
        check(solution.longestOnes(new int[] {1, 1, 0, 1, 1}, 1), 5, "k=1 覆盖全串");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.longestOnes(new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2), 6, "[暴力] 题面示例 1");
        check(brute.longestOnes(new int[]{0, 0, 1, 1, 1, 0, 0}, 0), 3, "[暴力] 题面示例 2");
        check(brute.longestOnes(new int[]{1, 1, 1, 1}, 0), 4, "[暴力] 全 1 k=0");
        check(brute.longestOnes(new int[]{0, 0, 0}, 0), 0, "[暴力] 全 0 k=0");
        check(brute.longestOnes(new int[]{0, 0, 0}, 3), 3, "[暴力] 全 0 k 足够");
        check(brute.longestOnes(new int[]{1, 0, 1, 0, 1}, 1), 3, "[暴力] 交替 k=1");
        check(brute.longestOnes(new int[]{1, 0, 1, 0, 1}, 2), 5, "[暴力] 交替 k=2");
        check(brute.longestOnes(new int[]{}, 0), 0, "[暴力] 空数组");
        check(brute.longestOnes(new int[]{0}, 1), 1, "[暴力] 单 0 k=1");
        check(brute.longestOnes(new int[]{0}, 0), 0, "[暴力] 单 0 k=0");
        check(brute.longestOnes(new int[]{1, 0, 0, 1, 1, 1, 0, 1}, 1), 5, "[暴力] 中间连续 1");
        check(brute.longestOnes(new int[]{1, 1, 0, 1, 1}, 0), 2, "[暴力] k=0 两端");
        check(brute.longestOnes(new int[]{1, 1, 0, 1, 1}, 1), 5, "[暴力] k=1 覆盖全串");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int longestOnes(int[] nums, int k) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            int left = 0;
            int zeros = 0; // 当前窗口内 0 的个数
            int best = 0;

            for (int right = 0; right < nums.length; right++) {
                if (nums[right] == 0) {
                    zeros++;
                }
                // 0 超过 k 个时，左指针右移到窗口重新合法
                while (zeros > k) {
                    if (nums[left] == 0) {
                        zeros--;
                    }
                    left++;
                }
                best = Math.max(best, right - left + 1);
            }
            return best;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：枚举每个左端点，向右累加 0 的个数，记录 0 不超过 k 的最长区间。
    // 时间 O(n²) / 空间 O(1)。
    static class BruteForce {
        public int longestOnes(int[] nums, int k) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            int best = 0;
            for (int left = 0; left < nums.length; left++) {
                int zeros = 0;
                for (int right = left; right < nums.length; right++) {
                    if (nums[right] == 0) {
                        zeros++;
                    }
                    if (zeros > k) {
                        break;
                    }
                    best = Math.max(best, right - left + 1);
                }
            }
            return best;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-22s actual=%-6d expected=%-6d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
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
