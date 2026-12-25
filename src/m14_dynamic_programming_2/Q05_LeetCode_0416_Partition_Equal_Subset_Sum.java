/*
 * ============================================================
 * [必做] 0416. Partition Equal Subset Sum
 * 难度：Medium
 * 链接：https://leetcode.com/problems/partition-equal-subset-sum/
 * 模块：14 动态规划二
 * 题型标签：0-1 背包 · 子集和
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举每个元素选/不选，2^n 个子集和
 * 2) 优化：总和为奇数直接 false；否则转成 0-1 背包能否凑出 target = sum/2，一维倒序更新
 * 3) 复杂度：时间 O(n * target) / 空间 O(target)
 *
 * 不变量：dp[j] = 是否存在子集和为 j；倒序遍历 j 保证每个 nums[i] 只用一次。
 * 边界/坑：总和为奇数 false；元素 > target 可直接跳过；0 不改变可达性；空数组返回 false。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m14_dynamic_programming_2;

public class Q05_LeetCode_0416_Partition_Equal_Subset_Sum {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public boolean canPartition(int[] nums) {
            if (nums == null || nums.length == 0) {
                return false;
            }
            int sum = 0;
            for (int x : nums) {
                sum += x;
            }
            if ((sum & 1) != 0) {
                return false;
            }
            int target = sum / 2;
            boolean[] dp = new boolean[target + 1];
            dp[0] = true;
            for (int x : nums) {
                if (x > target) {
                    continue; // 正数超过目标不可能被选
                }
                // 倒序：保证每个元素只用一次（0-1 背包）
                for (int j = target; j >= x; j--) {
                    dp[j] = dp[j] || dp[j - x];
                }
            }
            return dp[target];
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [1,5,11,5]", s.canPartition(new int[]{1, 5, 11, 5}), true);
        check("示例2 [1,2,3,5]", s.canPartition(new int[]{1, 2, 3, 5}), false);
        check("[1,1]", s.canPartition(new int[]{1, 1}), true);
        check("[2,2]", s.canPartition(new int[]{2, 2}), true);
        check("单元素 [1]", s.canPartition(new int[]{1}), false);
        check("单元素 [2]", s.canPartition(new int[]{2}), false);
        check("全零 [0,0]", s.canPartition(new int[]{0, 0}), true);
        check("偶数总和但无解 [1,2,5]", s.canPartition(new int[]{1, 2, 5}), false);
        check("[3,3,3,4,5]", s.canPartition(new int[]{3, 3, 3, 4, 5}), true);
        check("空数组", s.canPartition(new int[]{}), false);
        check("200 个 100 边界", s.canPartition(repeat(200, 100)), true);
        check("199 个 100 不可能", s.canPartition(repeat(199, 100)), false);
        printSummary();
    }

    private static int[] repeat(int n, int value) {
        int[] a = new int[n];
        java.util.Arrays.fill(a, value);
        return a;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean actual, boolean expected) {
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
