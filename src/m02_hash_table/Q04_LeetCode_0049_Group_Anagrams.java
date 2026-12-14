/*
 * ============================================================
 * [必做] 0049. Group Anagrams
 * 难度：Medium
 * 链接：https://leetcode.com/problems/group-anagrams/
 * 模块：02 哈希表
 * 题型标签：HashMap · 分组 key
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：两两比较字符串是否为异位词（排序或计数），用并查集/标记把同组的放一起。
 *          时间 O(n² · k log k) / 空间 O(n)。
 * 2) 优化：异位词排序后完全相同，因此把「排序后的字符串」作为 HashMap 的 key，
 *          同一个 key 的单词放进同一个 list。时间 O(n · k log k) / 空间 O(n · k)。
 * 3) 更优：用长度 26 的字符计数数组序列化成 key，避免排序。
 *          时间 O(n · k) / 空间 O(n · k)。
 *
 * 不变量：key 相同的单词互为异位词（字符种类与次数完全一致）。
 * 坑：单词可能是空串；组与组、组内元素的顺序都不重要；
 *    key 要用「内容」而不是数组引用（数组的 hashCode 是身份哈希）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m02_hash_table;

import java.util.*;

public class Q04_LeetCode_0049_Group_Anagrams {

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}),
                List.of(List.of("bat"), List.of("nat", "tan"), List.of("ate", "eat", "tea")),
                "题面示例 6 个单词");

        // 边界
        check(solution.groupAnagrams(new String[]{""}),
                List.of(List.of("")),
                "单个空串");
        check(solution.groupAnagrams(new String[]{"a"}),
                List.of(List.of("a")),
                "单个字符");
        check(solution.groupAnagrams(new String[]{"", ""}),
                List.of(List.of("", "")),
                "两个空串同组");
        check(solution.groupAnagrams(new String[]{"ab", "ba", "abc", "cba", "bac", "xyz"}),
                List.of(List.of("ab", "ba"), List.of("abc", "cba", "bac"), List.of("xyz")),
                "多组混合");
        check(solution.groupAnagrams(new String[]{"a", "b", "c", "d", "e"}),
                List.of(List.of("a"), List.of("b"), List.of("c"), List.of("d"), List.of("e")),
                "全部互不相同");
        check(solution.groupAnagrams(new String[]{"listen", "silent", "enlist", "google"}),
                List.of(List.of("listen", "silent", "enlist"), List.of("google")),
                "长异位词");
    }

    private static void check(List<List<String>> actual, List<List<String>> expected, String label) {
        // 组间、组内顺序都不重要：组内排序后，再把各组排序成字符串列表比较
        boolean pass = normalize(actual).equals(normalize(expected));
        System.out.printf("%-24s actual=%-55s expected=%-55s %s%n",
                label, actual, expected, pass ? "PASS" : "FAIL");
    }

    private static List<String> normalize(List<List<String>> groups) {
        List<String> result = new ArrayList<>();
        if (groups == null) {
            return result;
        }
        for (List<String> group : groups) {
            List<String> sorted = new ArrayList<>(group);
            Collections.sort(sorted);
            result.add(String.join(",", sorted));
        }
        Collections.sort(result);
        return result;
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public List<List<String>> groupAnagrams(String[] strs) {
            // 分组 key -> 该组所有单词；LinkedHashMap 不是必需，用 HashMap 即可
            Map<String, List<String>> groups = new HashMap<>();

            for (String s : strs) {
                // 计数数组序列化成 key：字符种类与次数相同 <=> key 相同
                int[] count = new int[26];
                for (char c : s.toCharArray()) {
                    count[c - 'a']++;
                }
                String key = Arrays.toString(count);

                // computeIfAbsent：key 首次出现时创建新组，之后直接追加
                groups.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
            }

            // values() 就是分组结果；组间顺序无关，无需额外排序
            return new ArrayList<>(groups.values());
        }

        // 方案二（更容易想到）：排序后的字符串作为 key，时间 O(n · k log k)
        // String key = sortString(s);
        // private static String sortString(String s) {
        //     char[] chars = s.toCharArray();
        //     Arrays.sort(chars);
        //     return new String(chars);
        // }
    }
}
