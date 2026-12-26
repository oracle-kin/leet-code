/*
 * ============================================================
 * [必做] 0213. House Robber II
 * 难度：Medium
 * 链接：https://leetcode.com/problems/house-robber-ii/
 * 模块：13 动态规划一
 * 题型标签：环形 DP · 打家劫舍 II
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举每间偷或不偷并检查首尾冲突，指数级
 * 2) 优化：首尾相邻不能同时偷 → 拆成 [0,n-2] 和 [1,n-1] 两个线性打家劫舍，取较大值
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：线性区间内 prev1/prev2 滚动维护前 i-1、前 i-2 间的最大金额。
 * 边界/坑：n=1 只能偷这一间；n=2 取两者较大；拆区间后的空区间返回 0。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m13_dynamic_programming_1;

public class Q03_LeetCode_0213_House_Robber_II {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int rob(int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            if (nums.length == 1) {
                return nums[0];
            }
            // 情况一：不偷最后一间；情况二：不偷第一间
            return Math.max(robRange(nums, 0, nums.length - 2),
                    robRange(nums, 1, nums.length - 1));
        }

        private int robRange(int[] nums, int left, int right) {
            int prev2 = 0;
            int prev1 = 0;
            for (int i = left; i <= right; i++) {
                int cur = Math.max(prev1, prev2 + nums[i]);
                prev2 = prev1;
                prev1 = cur;
            }
            return prev1;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [2,3,2]", s.rob(new int[]{2, 3, 2}), 3);
        check("示例2 [1,2,3,1]", s.rob(new int[]{1, 2, 3, 1}), 4);
        check("空数组", s.rob(new int[]{}), 0);
        check("单元素 [5]", s.rob(new int[]{5}), 5);
        check("两元素 [1,2]", s.rob(new int[]{1, 2}), 2);
        check("两元素 [7,3]", s.rob(new int[]{7, 3}), 7);
        check("首尾冲突 [2,1,1,2]", s.rob(new int[]{2, 1, 1, 2}), 3);
        check("全零 [0,0,0]", s.rob(new int[]{0, 0, 0}), 0);
        check("负值 [-1,-2]", s.rob(new int[]{-1, -2}), 0);
        check("五间 [1,3,1,3,100]", s.rob(new int[]{1, 3, 1, 3, 100}), 103);

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [2,3,2]", brute.rob(new int[]{2, 3, 2}), 3);
        check("[暴力] 示例2 [1,2,3,1]", brute.rob(new int[]{1, 2, 3, 1}), 4);
        check("[暴力] 空数组", brute.rob(new int[]{}), 0);
        check("[暴力] 单元素 [5]", brute.rob(new int[]{5}), 5);
        check("[暴力] 两元素 [1,2]", brute.rob(new int[]{1, 2}), 2);
        check("[暴力] 两元素 [7,3]", brute.rob(new int[]{7, 3}), 7);
        check("[暴力] 首尾冲突 [2,1,1,2]", brute.rob(new int[]{2, 1, 1, 2}), 3);
        check("[暴力] 全零 [0,0,0]", brute.rob(new int[]{0, 0, 0}), 0);
        check("[暴力] 负值 [-1,-2]", brute.rob(new int[]{-1, -2}), 0);
        check("[暴力] 五间 [1,3,1,3,100]", brute.rob(new int[]{1, 3, 1, 3, 100}), 103);
        printSummary();
    }

    // 暴力解法：递归枚举每间偷或不偷，跳过相邻并检查首尾冲突。
    // 时间 O(2^n) / 空间 O(n)（递归栈）。
    static class BruteForce {
        public int rob(int[] nums) {
            if (nums == null || nums.length == 0) {
                return 0;
            }
            return dfs(nums, 0, false, false, 0);
        }

        private int dfs(int[] nums, int index, boolean prevTaken, boolean firstTaken, int sum) {
            if (index == nums.length) {
                return sum;
            }
            // 不偷当前
            int best = dfs(nums, index + 1, false, firstTaken, sum);
            // 偷当前：不能与上一间相邻；最后一间不能与第一间同时偷
            if (!prevTaken && !(index == nums.length - 1 && nums.length > 1 && firstTaken)) {
                boolean newFirst = index == 0 || firstTaken;
                best = Math.max(best, dfs(nums, index + 1, true, newFirst, sum + nums[index]));
            }
            return best;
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
