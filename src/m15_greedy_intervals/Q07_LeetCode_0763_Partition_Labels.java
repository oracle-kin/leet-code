/*
 * ============================================================
 * [必做] 0763. Partition Labels
 * 难度：Medium
 * 链接：https://leetcode.com/problems/partition-labels/
 * 模块：15 贪心与区间
 * 题型标签：贪心 · 划分字母
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：枚举每个切分点，检查各段内字符是否只在段内出现；时间 O(n²) 或更高。
 * 2) 优化：先记录每个字符最后出现的下标；从左扫描，用 end 维护当前段必须延伸到的最远
 *    最后出现位置（end = max(end, last[c])），当 i == end 时这一段可以切分。
 * 3) 复杂度：时间 O(n) / 空间 O(1)（字符集固定 26）
 *
 * 不变量：当前段 [start, i] 内的所有字符最后出现位置都 <= end，故 [start, end] 必须整体成段。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m15_greedy_intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q07_LeetCode_0763_Partition_Labels {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<Integer> partitionLabels(String s) {
            int[] last = new int[26];
            for (int i = 0; i < s.length(); i++) {
                last[s.charAt(i) - 'a'] = i;
            }
            List<Integer> res = new ArrayList<>();
            int start = 0;
            int end = 0;
            for (int i = 0; i < s.length(); i++) {
                // 当前段必须至少覆盖到该字符的最后一次出现
                end = Math.max(end, last[s.charAt(i) - 'a']);
                if (i == end) {
                    // 段内所有字符都不会在后面出现，可以切分
                    res.add(end - start + 1);
                    start = i + 1;
                }
            }
            return res;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int passed = 0, failed = 0;

        // 题面示例
        if (check(solution.partitionLabels("ababcbacadefegdehijhklij"),
                Arrays.asList(9, 7, 8), "\"ababcbacadefegdehijhklij\"")) passed++; else failed++;
        if (check(solution.partitionLabels("eccbbbbdec"),
                Arrays.asList(10), "\"eccbbbbdec\" 整体一段")) passed++; else failed++;

        // 边界：全不同、全相同、单字符、空串
        if (check(solution.partitionLabels("abc"),
                Arrays.asList(1, 1, 1), "\"abc\" 全不同")) passed++; else failed++;
        if (check(solution.partitionLabels("aaaa"),
                Arrays.asList(4), "\"aaaa\" 全相同")) passed++; else failed++;
        if (check(solution.partitionLabels("a"),
                Arrays.asList(1), "\"a\" 单字符")) passed++; else failed++;
        if (check(solution.partitionLabels(""),
                Arrays.asList(), "\"\" 空串")) passed++; else failed++;
        if (check(solution.partitionLabels("abac"),
                Arrays.asList(3, 1), "\"abac\"")) passed++; else failed++;
        if (check(solution.partitionLabels("baab"),
                Arrays.asList(4), "\"baab\" 回文包裹")) passed++; else failed++;

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        if (check(brute.partitionLabels("ababcbacadefegdehijhklij"),
                Arrays.asList(9, 7, 8), "[暴力] \"ababcbacadefegdehijhklij\"")) passed++;
        else failed++;
        if (check(brute.partitionLabels("eccbbbbdec"),
                Arrays.asList(10), "[暴力] \"eccbbbbdec\" 整体一段")) passed++;
        else failed++;
        if (check(brute.partitionLabels("abc"),
                Arrays.asList(1, 1, 1), "[暴力] \"abc\" 全不同")) passed++;
        else failed++;
        if (check(brute.partitionLabels("aaaa"),
                Arrays.asList(4), "[暴力] \"aaaa\" 全相同")) passed++;
        else failed++;
        if (check(brute.partitionLabels("a"),
                Arrays.asList(1), "[暴力] \"a\" 单字符")) passed++;
        else failed++;
        if (check(brute.partitionLabels(""),
                Arrays.asList(), "[暴力] \"\" 空串")) passed++;
        else failed++;
        if (check(brute.partitionLabels("abac"),
                Arrays.asList(3, 1), "[暴力] \"abac\"")) passed++;
        else failed++;
        if (check(brute.partitionLabels("baab"),
                Arrays.asList(4), "[暴力] \"baab\" 回文包裹")) passed++;
        else failed++;

        System.out.println(failed == 0 ? "ALL PASS (" + passed + "/" + passed + ")"
                : "FAILED: " + failed + " / " + (passed + failed) + " cases");
    }

    // 暴力解法：从左到右尝试每个切分点，用 indexOf/lastIndexOf 检查当前段内字符是否都不在段外出现。
    // 时间 O(n^3) 最坏 / 空间 O(1) 额外（不计结果）。
    static class BruteForce {
        public List<Integer> partitionLabels(String s) {
            List<Integer> res = new ArrayList<>();
            if (s == null || s.isEmpty()) {
                return res;
            }
            int start = 0;
            while (start < s.length()) {
                for (int end = start; end < s.length(); end++) {
                    if (isClosedSegment(s, start, end)) {
                        res.add(end - start + 1);
                        start = end + 1;
                        break;
                    }
                }
            }
            return res;
        }

        private boolean isClosedSegment(String s, int start, int end) {
            for (int i = start; i <= end; i++) {
                char c = s.charAt(i);
                if (s.indexOf(c) < start || s.lastIndexOf(c) > end) {
                    return false;
                }
            }
            return true;
        }
    }

    private static boolean check(List<Integer> actual, List<Integer> expected, String label) {
        boolean ok = actual.equals(expected);
        System.out.printf("%-32s actual=%s expected=%s %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        return ok;
    }
}
