/*
 * ============================================================
 * [必做] 0692. Top K Frequent Words
 * 难度：Medium
 * 链接：https://leetcode.com/problems/top-k-frequent-words/
 * 模块：10 堆与TopK
 * 题型标签：频率 + 堆 · 字典序 tie-break
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：统计频率后按「频率降序、同频字典序升序」全排序，取前 k → O(n log n)
 * 2) 优化：HashMap 计数 + 大小为 k 的小根堆，堆顶定义成「最差」候选（频率低；同频字典序大）
 * 3) 复杂度：时间 O(n log k) / 空间 O(n)
 *
 * 不变量：堆中始终保留当前最优的 k 个候选；堆顶 = 频率最小且同频字典序最大的单词。
 * 坑：Comparator 方向别写反——同频时用 b.compareTo(a)，让字典序大的留在堆顶先被淘汰。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m10_heap_topk;

import java.util.*;

public class Q04_LeetCode_0692_Top_K_Frequent_Words {

    private static int passed = 0;
    private static int failed = 0;

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<String> topKFrequent(String[] words, int k) {
            Map<String, Integer> freq = new HashMap<>();
            for (String w : words) {
                freq.merge(w, 1, Integer::sum);
            }

            // 小根堆：堆顶是最差候选（频率小；同频时字典序更大）
            PriorityQueue<String> minHeap = new PriorityQueue<>((a, b) -> {
                int fa = freq.get(a), fb = freq.get(b);
                if (fa != fb) {
                    return Integer.compare(fa, fb);
                }
                return b.compareTo(a);
            });

            for (String w : freq.keySet()) {
                minHeap.offer(w);
                if (minHeap.size() > k) {
                    minHeap.poll();
                }
            }

            // 依次弹出得到频率升序/字典序降序，再反转成题目要求
            List<String> res = new ArrayList<>(k);
            while (!minHeap.isEmpty()) {
                res.add(minHeap.poll());
            }
            Collections.reverse(res);
            return res;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check("example1 k=2",
                s.topKFrequent(new String[]{"i", "love", "leetcode", "i", "love", "coding"}, 2),
                List.of("i", "love"));
        check("example1 k=3",
                s.topKFrequent(new String[]{"i", "love", "leetcode", "i", "love", "coding"}, 3),
                List.of("i", "love", "coding"));
        check("lexicographic tie-break k=4",
                s.topKFrequent(new String[]{"the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"}, 4),
                List.of("the", "is", "sunny", "day"));
        check("all frequency tie k=2",
                s.topKFrequent(new String[]{"b", "a", "c"}, 2),
                List.of("a", "b"));
        check("single word", s.topKFrequent(new String[]{"hello"}, 1), List.of("hello"));
        check("k = distinct count",
                s.topKFrequent(new String[]{"x", "y", "x", "z"}, 3),
                List.of("x", "y", "z"));
        check("k = 1 with tie",
                s.topKFrequent(new String[]{"a", "b", "a", "b"}, 1),
                List.of("a"));

        // 暴力解法：同一批用例再跑一遍
        BruteForce brute = new BruteForce();
        check("[暴力] example1 k=2",
                brute.topKFrequent(new String[]{"i", "love", "leetcode", "i", "love", "coding"}, 2),
                List.of("i", "love"));
        check("[暴力] example1 k=3",
                brute.topKFrequent(new String[]{"i", "love", "leetcode", "i", "love", "coding"}, 3),
                List.of("i", "love", "coding"));
        check("[暴力] lexicographic tie-break k=4",
                brute.topKFrequent(new String[]{"the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"}, 4),
                List.of("the", "is", "sunny", "day"));
        check("[暴力] all frequency tie k=2",
                brute.topKFrequent(new String[]{"b", "a", "c"}, 2),
                List.of("a", "b"));
        check("[暴力] single word",
                brute.topKFrequent(new String[]{"hello"}, 1),
                List.of("hello"));
        check("[暴力] k = distinct count",
                brute.topKFrequent(new String[]{"x", "y", "x", "z"}, 3),
                List.of("x", "y", "z"));
        check("[暴力] k = 1 with tie",
                brute.topKFrequent(new String[]{"a", "b", "a", "b"}, 1),
                List.of("a"));

        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)" : "FAILED " + failed + ", passed " + passed);
    }

    // 暴力解法：统计频率后按「频率降序、同频字典序升序」全排序，取前 k；时间 O(n log n) / 空间 O(n)
    static class BruteForce {
        public List<String> topKFrequent(String[] words, int k) {
            Map<String, Integer> freq = new HashMap<>();
            for (String w : words) {
                freq.merge(w, 1, Integer::sum);
            }
            List<String> candidates = new ArrayList<>(freq.keySet());
            candidates.sort((a, b) -> {
                int fa = freq.get(a), fb = freq.get(b);
                if (fa != fb) {
                    return Integer.compare(fb, fa);
                }
                return a.compareTo(b);
            });
            return new ArrayList<>(candidates.subList(0, k));
        }
    }

    private static void check(String name, List<String> actual, List<String> expected) {
        boolean ok = actual.equals(expected);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS" : "FAIL") + " " + name + " actual=" + actual + " expected=" + expected);
    }
}
