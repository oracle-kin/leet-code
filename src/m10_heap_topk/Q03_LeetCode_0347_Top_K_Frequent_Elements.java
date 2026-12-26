/*
 * ============================================================
 * [必做] 0347. Top K Frequent Elements
 * 难度：Medium
 * 链接：https://leetcode.com/problems/top-k-frequent-elements/
 * 模块：10 堆与TopK
 * 题型标签：频率 + 堆/桶
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：HashMap 统计频率，按频率排序所有不同元素，取前 k → O(n log n)
 * 2) 优化：桶排序，桶下标 = 出现次数（1..n），从高频桶向低频桶收集直到 k 个 → O(n)
 * 3) 复杂度：时间 O(n) / 空间 O(n)
 *
 * 不变量：bucket[f] 保存恰好出现 f 次的所有不同元素；从 n 到 1 扫描保证先取高频。
 * 坑：出现次数最大为 n，桶数组大小要 n+1；结果顺序任意，测试需归一化比较。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m10_heap_topk;

import java.util.*;

public class Q03_LeetCode_0347_Top_K_Frequent_Elements {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example1", new int[]{1, 1, 1, 2, 2, 3}, 2, s.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2));
        check("single", new int[]{1}, 1, s.topKFrequent(new int[]{1}, 1));
        check("distinct frequencies", new int[]{4, 4, 4, 5, 5, 6, 6, 6}, 2,
                s.topKFrequent(new int[]{4, 4, 4, 5, 5, 6, 6, 6}, 2));
        check("negative values", new int[]{-1, -1, 2, 2, 2, 3}, 1,
                s.topKFrequent(new int[]{-1, -1, 2, 2, 2, 3}, 1));
        check("k = distinct count", new int[]{1, 2, 3, 4}, 4,
                s.topKFrequent(new int[]{1, 2, 3, 4}, 4));
        check("tie at boundary", new int[]{1, 1, 2, 2, 3}, 2,
                s.topKFrequent(new int[]{1, 1, 2, 2, 3}, 2));
        check("k = 1 with ties", new int[]{9, 8, 8, 9, 7}, 1,
                s.topKFrequent(new int[]{9, 8, 8, 9, 7}, 1));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example1", new int[]{1, 1, 1, 2, 2, 3}, 2,
                brute.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2));
        check("[暴力] single", new int[]{1}, 1,
                brute.topKFrequent(new int[]{1}, 1));
        check("[暴力] distinct frequencies", new int[]{4, 4, 4, 5, 5, 6, 6, 6}, 2,
                brute.topKFrequent(new int[]{4, 4, 4, 5, 5, 6, 6, 6}, 2));
        check("[暴力] negative values", new int[]{-1, -1, 2, 2, 2, 3}, 1,
                brute.topKFrequent(new int[]{-1, -1, 2, 2, 2, 3}, 1));
        check("[暴力] k = distinct count", new int[]{1, 2, 3, 4}, 4,
                brute.topKFrequent(new int[]{1, 2, 3, 4}, 4));
        check("[暴力] tie at boundary", new int[]{1, 1, 2, 2, 3}, 2,
                brute.topKFrequent(new int[]{1, 1, 2, 2, 3}, 2));
        check("[暴力] k = 1 with ties", new int[]{9, 8, 8, 9, 7}, 1,
                brute.topKFrequent(new int[]{9, 8, 8, 9, 7}, 1));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public int[] topKFrequent(int[] nums, int k) {
            Map<Integer, Integer> freq = new HashMap<>();
            for (int x : nums) {
                freq.merge(x, 1, Integer::sum);
            }

            // bucket[f] = 出现 f 次的所有元素
            List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
            for (int i = 0; i <= nums.length; i++) {
                buckets.add(new ArrayList<>());
            }
            for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
                buckets.get(e.getValue()).add(e.getKey());
            }

            int[] res = new int[k];
            int idx = 0;
            for (int f = nums.length; f >= 1 && idx < k; f--) {
                for (int val : buckets.get(f)) {
                    res[idx++] = val;
                    if (idx == k) {
                        break;
                    }
                }
            }
            return res;
        }
    }

    // 暴力解法：HashMap 统计频率，按频率降序全排序后取前 k 个；时间 O(n log n) / 空间 O(n)
    static class BruteForce {
        public int[] topKFrequent(int[] nums, int k) {
            Map<Integer, Integer> freq = new HashMap<>();
            for (int x : nums) {
                freq.merge(x, 1, Integer::sum);
            }
            List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(freq.entrySet());
            entries.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
            int[] res = new int[k];
            for (int i = 0; i < k; i++) {
                res[i] = entries.get(i).getKey();
            }
            return res;
        }
    }

    // 归一化校验：忽略顺序，且允许并列频次边界上返回任一合法 top-k 集合
    private static void check(String name, int[] nums, int k, int[] actual) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : nums) {
            freq.merge(x, 1, Integer::sum);
        }
        boolean ok = actual != null && actual.length == k;
        List<Integer> actualFreqs = new ArrayList<>();
        if (ok) {
            java.util.Set<Integer> seen = new java.util.HashSet<>();
            for (int x : actual) {
                if (!seen.add(x) || !freq.containsKey(x)) {
                    ok = false;
                    break;
                }
                actualFreqs.add(freq.get(x));
            }
        }
        if (ok) {
            List<Integer> allFreqs = new ArrayList<>(freq.values());
            allFreqs.sort((a, b) -> Integer.compare(b, a));
            actualFreqs.sort((a, b) -> Integer.compare(b, a));
            ok = actualFreqs.equals(allFreqs.subList(0, k));
        }
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + Arrays.toString(actual));
    }
}
