/*
 * ============================================================
 * [必做] 0875. Koko Eating Bananas
 * 难度：Medium
 * 链接：https://leetcode.com/problems/koko-eating-bananas/
 * 模块：07 二分查找
 * 题型标签：二分答案 · 最小速度
 * ============================================================
 *
 * 做题前先写 3 行（答案已填，建议先自己写再对照）：
 * 1) 暴力：从 k = 1 逐个尝试，判断能否在 h 小时内吃完 → O(n * maxPile)
 * 2) 优化：可行性关于 k 单调（k 越大越快），在 [1, max(piles)] 上二分最小可行 k
 * 3) 复杂度：时间 O(n log max(piles)) / 空间 O(1)
 *
 * 不变量：canFinish(k) 随 k 增大单调不增；二分保持「答案在 [left, right] 内」。
 * 坑：每堆耗时为 (pile + k - 1) / k 向上取整；累加用 long 防溢出；h >= n 时 k 最小为 1。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m07_binary_search;

public class Q07_LeetCode_0875_Koko_Eating_Bananas {

    public static void main(String[] args) {
        Solution s = new Solution();
        check("示例1 [3,6,7,11], h=8", s.minEatingSpeed(new int[]{3, 6, 7, 11}, 8), 4);
        check("示例2 [30,11,23,4,20], h=5", s.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5), 30);
        check("示例3 [30,11,23,4,20], h=6", s.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6), 23);
        check("单堆 h=1 [1]", s.minEatingSpeed(new int[]{1}, 1), 1);
        check("单堆 h 富余 [1], h=2", s.minEatingSpeed(new int[]{1}, 2), 1);
        check("h 等于堆数 [3,6,7,11], h=4", s.minEatingSpeed(new int[]{3, 6, 7, 11}, 4), 11);
        check("三堆 h=3 [5,5,5]", s.minEatingSpeed(new int[]{5, 5, 5}, 3), 5);
        check("三堆 h=15 [5,5,5]", s.minEatingSpeed(new int[]{5, 5, 5}, 15), 1);
        check("两堆 [2,2], h=3", s.minEatingSpeed(new int[]{2, 2}, 3), 2);
        check("大数单堆 [1e9], h=2", s.minEatingSpeed(new int[]{1000000000}, 2), 500000000);
        check("大数两堆 [1e9,1e9], h=3", s.minEatingSpeed(new int[]{1000000000, 1000000000}, 3), 1000000000);
        check("h 极大 [1,1,1], h=1e9", s.minEatingSpeed(new int[]{1, 1, 1}, 1000000000), 1);
        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] 示例1 [3,6,7,11], h=8", brute.minEatingSpeed(new int[]{3, 6, 7, 11}, 8), 4);
        check("[暴力] 示例2 [30,11,23,4,20], h=5", brute.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5), 30);
        check("[暴力] 示例3 [30,11,23,4,20], h=6", brute.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6), 23);
        check("[暴力] 单堆 h=1 [1]", brute.minEatingSpeed(new int[]{1}, 1), 1);
        check("[暴力] 单堆 h 富余 [1], h=2", brute.minEatingSpeed(new int[]{1}, 2), 1);
        check("[暴力] h 等于堆数 [3,6,7,11], h=4", brute.minEatingSpeed(new int[]{3, 6, 7, 11}, 4), 11);
        check("[暴力] 三堆 h=3 [5,5,5]", brute.minEatingSpeed(new int[]{5, 5, 5}, 3), 5);
        check("[暴力] 三堆 h=15 [5,5,5]", brute.minEatingSpeed(new int[]{5, 5, 5}, 15), 1);
        check("[暴力] 两堆 [2,2], h=3", brute.minEatingSpeed(new int[]{2, 2}, 3), 2);
        check("[暴力] 大数单堆 [1e9], h=2", brute.minEatingSpeed(new int[]{1000000000}, 2), 500000000);
        check("[暴力] 大数两堆 [1e9,1e9], h=3", brute.minEatingSpeed(new int[]{1000000000, 1000000000}, 3), 1000000000);
        check("[暴力] h 极大 [1,1,1], h=1e9", brute.minEatingSpeed(new int[]{1, 1, 1}, 1000000000), 1);
        summary();
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int minEatingSpeed(int[] piles, int h) {
            int left = 1;
            int right = 0;
            for (int p : piles) {
                right = Math.max(right, p); // 上界：每小时吃最大堆，1 小时一堆
            }
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (canFinish(piles, mid, h)) {
                    right = mid;     // mid 可行，尝试更小速度
                } else {
                    left = mid + 1;  // mid 太慢
                }
            }
            return left;
        }

        private boolean canFinish(int[] piles, int k, int h) {
            long hours = 0;
            for (int p : piles) {
                // 向上取整：(p + k - 1) / k，用 long 避免溢出
                hours += (p + k - 1L) / k;
                if (hours > h) {
                    return false;
                }
            }
            return true;
        }
    }

    // 暴力解法：从 k = 1 逐个尝试，判断能否在 h 小时内吃完。
    // 时间 O(n * maxPile) / 空间 O(1)。
    static class BruteForce {
        public int minEatingSpeed(int[] piles, int h) {
            for (int k = 1; ; k++) {
                if (canFinish(piles, k, h)) {
                    return k;
                }
            }
        }

        private boolean canFinish(int[] piles, int k, int h) {
            long hours = 0;
            for (int p : piles) {
                hours += (p + k - 1L) / k;
                if (hours > h) {
                    return false;
                }
            }
            return true;
        }
    }

    private static int passed = 0, failed = 0;

    private static void check(String label, int actual, int expected) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " | " + label + " | actual=" + actual + " expected=" + expected);
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILURES: " + failed + ", passed: " + passed);
    }
}
