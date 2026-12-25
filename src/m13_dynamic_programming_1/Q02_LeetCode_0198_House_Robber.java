/*
 * ============================================================
 * [必做] 0198. House Robber
 * 难度：Medium
 * 链接：https://leetcode.com/problems/house-robber/
 * 模块：13 动态规划一
 * 题型标签：线性 DP · 打家劫舍
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：递归/回溯枚举每间偷或不偷，指数级
 * 2) 优化：f(i)=max(f(i-1), f(i-2)+nums[i])，滚动两个变量
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：prev1 = 前 i-1 间能偷到的最大金额，prev2 = 前 i-2 间的最大金额。
 * 边界/坑：空数组返回 0；单间直接取它；相邻不能同时偷；负值按“可以不偷”处理为 0。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m13_dynamic_programming_1;

import java.util.Arrays;

public class Q02_LeetCode_0198_House_Robber {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int rob(int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            int prev2 = 0; // 前 i-2 间
            int prev1 = 0; // 前 i-1 间
            for (int num : nums) {
                // 偷当前：prev2 + num；不偷当前：prev1
                int cur = Math.max(prev1, prev2 + num);
                prev2 = prev1;
                prev1 = cur;
            }
            return prev1;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [1,2,3,1]", s.rob(new int[]{1, 2, 3, 1}), 4);
        check("示例2 [2,7,9,3,1]", s.rob(new int[]{2, 7, 9, 3, 1}), 12);
        check("空数组", s.rob(new int[]{}), 0);
        check("单元素 [5]", s.rob(new int[]{5}), 5);
        check("全零 [0,0,0]", s.rob(new int[]{0, 0, 0}), 0);
        check("含负值 [2,-1,3]", s.rob(new int[]{2, -1, 3}), 5);
        check("相邻取舍 [2,1,1,2]", s.rob(new int[]{2, 1, 1, 2}), 4);
        int[] big = new int[100];
        Arrays.fill(big, 400);
        check("100 间全 400 边界", s.rob(big), 20000);
        printSummary();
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
