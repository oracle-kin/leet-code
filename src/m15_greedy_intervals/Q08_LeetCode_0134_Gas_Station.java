/*
 * ============================================================
 * [选做] 0134. Gas Station
 * 难度：Medium
 * 链接：https://leetcode.com/problems/gas-station/
 * 模块：15 贪心与区间
 * 题型标签：贪心 · 加油站
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举每个起点模拟一圈，油量不足则换下一个；时间 O(n²) / 空间 O(1)。
 * 2) 优化：先判总油量 >= 总消耗，否则无解；否则一次遍历维护当前起点到 i 的剩余油量，
 *    一旦 tank < 0 说明 [start..i] 中任何起点都不可能到达 i+1，直接令 start = i + 1。
 * 3) 复杂度：时间 O(n) / 空间 O(1)
 *
 * 不变量：start 之前的所有位置均已被证明不能作为起点；tank 是从 start 到 i 的净油量。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m15_greedy_intervals;

public class Q08_LeetCode_0134_Gas_Station {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int canCompleteCircuit(int[] gas, int[] cost) {
            if (gas == null || cost == null || gas.length == 0) {
                return -1;
            }
            long total = 0;
            long tank = 0;
            int start = 0;
            for (int i = 0; i < gas.length; i++) {
                long diff = (long) gas[i] - cost[i];
                total += diff;
                tank += diff;
                if (tank < 0) {
                    // 从 start 出发到 i 已欠油：start..i 都不能作为起点
                    start = i + 1;
                    tank = 0;
                }
            }
            // 净油量为负则无论从哪出发都绕不了一圈
            return total >= 0 ? start : -1;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int passed = 0, failed = 0;

        // 题面示例
        if (check(solution.canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}),
                3, "gas=[1,2,3,4,5] cost=[3,4,5,1,2]")) passed++; else failed++;
        if (check(solution.canCompleteCircuit(new int[]{2, 3, 4}, new int[]{3, 4, 3}),
                -1, "gas=[2,3,4] cost=[3,4,3] 无解")) passed++; else failed++;

        // 边界：单站可行/不可行、全零、零油 + 负净差、负气值、最后一段才是解
        if (check(solution.canCompleteCircuit(new int[]{5}, new int[]{4}),
                0, "单站可行 gas=5 cost=4")) passed++; else failed++;
        if (check(solution.canCompleteCircuit(new int[]{5}, new int[]{6}),
                -1, "单站不可行 gas=5 cost=6")) passed++; else failed++;
        if (check(solution.canCompleteCircuit(new int[]{0, 0}, new int[]{0, 0}),
                0, "全零 gas/cost")) passed++; else failed++;
        if (check(solution.canCompleteCircuit(new int[]{0, 1}, new int[]{1, 0}),
                1, "gas=[0,1] cost=[1,0] 解在尾部")) passed++; else failed++;
        if (check(solution.canCompleteCircuit(new int[]{-1, 2}, new int[]{0, 0}),
                1, "负气值 gas=[-1,2] cost=[0,0]")) passed++; else failed++;
        if (check(solution.canCompleteCircuit(new int[]{3, 0, 0}, new int[]{1, 1, 1}),
                0, "gas=[3,0,0] cost=[1,1,1]")) passed++; else failed++;
        if (check(solution.canCompleteCircuit(new int[]{}, new int[]{}),
                -1, "空数组")) passed++; else failed++;
        if (check(solution.canCompleteCircuit(new int[]{1, 1, 1}, new int[]{1, 1, 1}),
                0, "每站净油 0")) passed++; else failed++;
        if (check(solution.canCompleteCircuit(new int[]{0, 0, 0}, new int[]{0, 0, 1}),
                -1, "总净油为负")) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        if (check(brute.canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}),
                3, "[暴力] gas=[1,2,3,4,5] cost=[3,4,5,1,2]")) passed++;
        else failed++;
        if (check(brute.canCompleteCircuit(new int[]{2, 3, 4}, new int[]{3, 4, 3}),
                -1, "[暴力] gas=[2,3,4] cost=[3,4,3] 无解")) passed++;
        else failed++;
        if (check(brute.canCompleteCircuit(new int[]{5}, new int[]{4}),
                0, "[暴力] 单站可行 gas=5 cost=4")) passed++;
        else failed++;
        if (check(brute.canCompleteCircuit(new int[]{5}, new int[]{6}),
                -1, "[暴力] 单站不可行 gas=5 cost=6")) passed++;
        else failed++;
        if (check(brute.canCompleteCircuit(new int[]{0, 0}, new int[]{0, 0}),
                0, "[暴力] 全零 gas/cost")) passed++;
        else failed++;
        if (check(brute.canCompleteCircuit(new int[]{0, 1}, new int[]{1, 0}),
                1, "[暴力] gas=[0,1] cost=[1,0] 解在尾部")) passed++;
        else failed++;
        if (check(brute.canCompleteCircuit(new int[]{-1, 2}, new int[]{0, 0}),
                1, "[暴力] 负气值 gas=[-1,2] cost=[0,0]")) passed++;
        else failed++;
        if (check(brute.canCompleteCircuit(new int[]{3, 0, 0}, new int[]{1, 1, 1}),
                0, "[暴力] gas=[3,0,0] cost=[1,1,1]")) passed++;
        else failed++;
        if (check(brute.canCompleteCircuit(new int[]{}, new int[]{}),
                -1, "[暴力] 空数组")) passed++;
        else failed++;
        if (check(brute.canCompleteCircuit(new int[]{1, 1, 1}, new int[]{1, 1, 1}),
                0, "[暴力] 每站净油 0")) passed++;
        else failed++;
        if (check(brute.canCompleteCircuit(new int[]{0, 0, 0}, new int[]{0, 0, 1}),
                -1, "[暴力] 总净油为负")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 暴力解法：枚举每个起点模拟绕行一圈，油量不足则换下一个起点。
    // 时间 O(n^2) / 空间 O(1)。
    static class BruteForce {
        public int canCompleteCircuit(int[] gas, int[] cost) {
            if (gas == null || cost == null || gas.length == 0) {
                return -1;
            }
            int n = gas.length;
            for (int start = 0; start < n; start++) {
                long tank = 0;
                boolean ok = true;
                for (int step = 0; step < n; step++) {
                    int i = (start + step) % n;
                    tank += (long) gas[i] - cost[i];
                    if (tank < 0) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    return start;
                }
            }
            return -1;
        }
    }

    private static boolean check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-44s actual=%-3d expected=%-3d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        return ok;
    }
}
