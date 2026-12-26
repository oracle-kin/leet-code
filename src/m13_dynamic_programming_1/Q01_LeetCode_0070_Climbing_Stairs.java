/*
 * ============================================================
 * [必做] 0070. Climbing Stairs
 * 难度：Easy
 * 链接：https://leetcode.com/problems/climbing-stairs/
 * 模块：13 动态规划一
 * 题型标签：线性 DP · 爬楼梯
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：递归 f(n)=f(n-1)+f(n-2)，指数级重复计算
 * 2) 优化：递推只需前两项，滚动变量压缩空间；也可矩阵快速幂做到 O(log n)
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：prev2 = 走到第 i-2 阶的方法数，prev1 = 走到第 i-1 阶的方法数。
 * 边界/坑：n=1 返回 1，n=2 返回 2；n=45 时结果为 1836311903，仍在 int 范围内。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m13_dynamic_programming_1;

public class Q01_LeetCode_0070_Climbing_Stairs {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int climbStairs(int n) {
            if (n <= 2) {
                return n;
            }
            int prev2 = 1; // f(1)
            int prev1 = 2; // f(2)
            for (int i = 3; i <= n; i++) {
                int cur = prev1 + prev2; // f(i) = f(i-1) + f(i-2)
                prev2 = prev1;
                prev1 = cur;
            }
            return prev1;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("n=2 (示例1)", s.climbStairs(2), 2);
        check("n=3 (示例2)", s.climbStairs(3), 3);
        check("n=1 最小输入", s.climbStairs(1), 1);
        check("n=4", s.climbStairs(4), 5);
        check("n=10", s.climbStairs(10), 89);
        check("n=45 最大边界", s.climbStairs(45), 1836311903);

        // 暴力解法：只跑小规模用例（n=45 时递归约 18 亿次调用，无法在本地跑完）
        BruteForce brute = new BruteForce();
        check("[暴力] n=2 (示例1)", brute.climbStairs(2), 2);
        check("[暴力] n=3 (示例2)", brute.climbStairs(3), 3);
        check("[暴力] n=1 最小输入", brute.climbStairs(1), 1);
        check("[暴力] n=4", brute.climbStairs(4), 5);
        check("[暴力] n=10", brute.climbStairs(10), 89);
        printSummary();
    }

    // 暴力解法：直接按定义递归 f(n) = f(n-1) + f(n-2)，存在大量重复计算。
    // 时间 O(2^n) / 空间 O(n)（递归栈）。
    static class BruteForce {
        public int climbStairs(int n) {
            if (n <= 2) {
                return n;
            }
            return climbStairs(n - 1) + climbStairs(n - 2);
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
