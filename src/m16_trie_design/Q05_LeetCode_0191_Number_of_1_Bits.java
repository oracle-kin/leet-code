/*
 * ============================================================
 * [必做] 0191. Number of 1 Bits
 * 难度：Easy
 * 链接：https://leetcode.com/problems/number-of-1-bits/
 * 模块：16 Trie与设计
 * 题型标签：位运算 · popcount
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：循环 32 次统计 n & 1，然后逻辑右移/无符号右移 → O(32)。
 * 2) 优化：n & (n - 1) 每次消掉最低位的 1；循环次数恰为 1 的个数，全 0 立即结束。
 * 3) 复杂度：时间 O(1)（最多 32 次，实际为 popcount） / 空间 O(1)。
 *
 * 不变量：每轮后新的 n 等于原 n 去掉「当前最低位的 1」后的结果；
 *        因为 n 非 0 时 n & (n - 1) 必然严格减少一个 1，直到 0，所以循环次数 = 1 的个数。
 * 坑：Java 的 int 有符号，0xFFFFFFFF 传入是 -1；不能用 >> 或 != 0 以外的有符号假设，
 *     但 n & (n - 1) 是纯位运算，对负数同样正确（-1 会循环 32 次）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m16_trie_design;

public class Q05_LeetCode_0191_Number_of_1_Bits {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.hammingWeight(11), 3, "示例 11 (1011)");
        check(solution.hammingWeight(128), 1, "示例 128 (1000_0000)");
        check(solution.hammingWeight(0xFFFFFFFD), 31, "示例 0xFFFFFFFD");

        // 边界：0、1、全 1、符号位
        check(solution.hammingWeight(0), 0, "0");
        check(solution.hammingWeight(1), 1, "1");
        check(solution.hammingWeight(-1), 32, "0xFFFFFFFF（Java -1）");
        check(solution.hammingWeight(0x7FFFFFFF), 31, "0x7FFFFFFF");
        check(solution.hammingWeight(Integer.MIN_VALUE), 1, "0x80000000");
        check(solution.hammingWeight(0x55555555), 16, "0x55555555");
        check(solution.hammingWeight(0xAAAAAAAA), 16, "0xAAAAAAAA");
        check(solution.hammingWeight(0xF0000000), 4, "0xF0000000");

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check(brute.hammingWeight(11), 3, "[暴力] 示例 11 (1011)");
        check(brute.hammingWeight(128), 1, "[暴力] 示例 128 (1000_0000)");
        check(brute.hammingWeight(0xFFFFFFFD), 31, "[暴力] 示例 0xFFFFFFFD");
        check(brute.hammingWeight(0), 0, "[暴力] 0");
        check(brute.hammingWeight(1), 1, "[暴力] 1");
        check(brute.hammingWeight(-1), 32, "[暴力] 0xFFFFFFFF（Java -1）");
        check(brute.hammingWeight(0x7FFFFFFF), 31, "[暴力] 0x7FFFFFFF");
        check(brute.hammingWeight(Integer.MIN_VALUE), 1, "[暴力] 0x80000000");
        check(brute.hammingWeight(0x55555555), 16, "[暴力] 0x55555555");
        check(brute.hammingWeight(0xAAAAAAAA), 16, "[暴力] 0xAAAAAAAA");
        check(brute.hammingWeight(0xF0000000), 4, "[暴力] 0xF0000000");

        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        // 注意：LeetCode 传入的是无符号 32 位整数，Java 用 int 接收。
        public int hammingWeight(int n) {
            int count = 0;
            while (n != 0) {
                // 消掉最低位的 1：n = 1100 -> n-1 = 1011 -> n&(n-1) = 1000
                n &= n - 1;
                count++;
            }
            return count;
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：循环 32 次统计最低位 n & 1，然后无符号右移。
    // 时间 O(32) / 空间 O(1)。
    static class BruteForce {
        public int hammingWeight(int n) {
            int count = 0;
            for (int i = 0; i < 32; i++) {
                count += n & 1;
                n >>>= 1;
            }
            return count;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.printf("%-36s actual=%-4d expected=%-4d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
