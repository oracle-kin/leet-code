/*
 * ============================================================
 * [必做] 0211. Design Add and Search Words Data Structure
 * 难度：Medium
 * 链接：https://leetcode.com/problems/design-add-and-search-words-data-structure/
 * 模块：16 Trie与设计
 * 题型标签：Trie · 通配符搜索
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：用 List 存所有单词；search 时遍历每个同长度单词逐字符比较，遇 '.' 跳过 → 每次 O(单词总数 * L)。
 * 2) 优化：Trie 存单词；普通字符按孩子下钻，'.' 枚举 26 个孩子做 DFS 回溯，共享前缀只存一份。
 * 3) 复杂度：addWord O(L)；search 最坏 O(26^k * L)（k 为 '.' 个数），本节点只枚举实际存在的孩子，空间 O(总字符数 * 26)。
 *
 * 不变量：dfs(node, idx) 表示「word[idx..] 能否从 node 匹配到某个完整单词」。
 * 坑：'.' 只在当前层枚举所有存在的孩子；结束时必须落在 isEnd 节点；
 *     单词长度不一致直接返回 false；递归深度 = 单词长度（<= 25）。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m16_trie_design;

import java.util.HashSet;
import java.util.Set;

public class Q02_LeetCode_0211_Design_Add_and_Search_Words_Data_Structure {

    // 提交到 LeetCode 时，把 WordDictionary 类取出并去掉 static；本地调试保留外层包装。
    static class WordDictionary {
        private static class Node {
            Node[] children = new Node[26];
            boolean isEnd;
        }

        private final Node root;

        public WordDictionary() {
            root = new Node();
        }

        public void addWord(String word) {
            Node cur = root;
            for (int i = 0; i < word.length(); i++) {
                int idx = word.charAt(i) - 'a';
                if (cur.children[idx] == null) {
                    cur.children[idx] = new Node();
                }
                cur = cur.children[idx];
            }
            cur.isEnd = true;
        }

        public boolean search(String word) {
            return dfs(root, word, 0);
        }

        /** 从 node 出发匹配 word[idx..]：普通字符走对应孩子，'.' 尝试所有存在的孩子。 */
        private boolean dfs(Node node, String word, int idx) {
            if (node == null) {
                return false;
            }
            if (idx == word.length()) {
                return node.isEnd;
            }
            char c = word.charAt(idx);
            if (c == '.') {
                for (Node child : node.children) {
                    if (child != null && dfs(child, word, idx + 1)) {
                        return true;
                    }
                }
                return false;
            }
            return dfs(node.children[c - 'a'], word, idx + 1);
        }
    }

    public static void main(String[] args) {
        // LeetCode 示例
        WordDictionary wd = new WordDictionary();
        wd.addWord("bad");
        wd.addWord("dad");
        wd.addWord("mad");
        check(wd.search("pad"), false, "示例 search(pad)");
        check(wd.search("bad"), true, "示例 search(bad)");
        check(wd.search(".ad"), true, "示例 search(.ad)");
        check(wd.search("b.."), true, "示例 search(b..)");

        // 边界：单字符、点号位置、长度不匹配、共享前缀
        WordDictionary w2 = new WordDictionary();
        w2.addWord("a");
        w2.addWord("ab");
        check(w2.search("."), true, "单字符通配 .");
        check(w2.search("a"), true, "精确 a");
        check(w2.search(".."), true, "两位通配 ..");
        check(w2.search("..."), false, "长度过长 ...");
        check(w2.search(".b"), true, ".b 命中 ab");
        check(w2.search("a."), true, "a. 命中 ab");
        check(w2.search("b"), false, "未插入 b");
        check(w2.search("a.b"), false, "长度不匹配 a.b");

        WordDictionary w3 = new WordDictionary();
        w3.addWord("at");
        w3.addWord("and");
        w3.addWord("an");
        w3.addWord("add");
        check(w3.search("a"), false, "前缀 an 不是完整单词");
        check(w3.search(".at"), false, "缺少 ?at 匹配");
        w3.addWord("bat");
        check(w3.search(".at"), true, "补 bat 后 .at");
        check(w3.search("an."), true, "an. 命中 and");
        check(w3.search("a.d"), true, "a.d 命中 and/add");
        check(w3.search("a.."), true, "a.. 命中 and/add");
        check(w3.search("a..."), false, "a... 无匹配");
        check(w3.search("b.t"), true, "b.t 命中 bat");
        check(w3.search("b.."), true, "b.. 命中 bat");

        // 暴力解法：同一批场景在全新实例上重放
        BruteForce b1 = new BruteForce();
        b1.addWord("bad");
        b1.addWord("dad");
        b1.addWord("mad");
        check(b1.search("pad"), false, "[暴力] 示例 search(pad)");
        check(b1.search("bad"), true, "[暴力] 示例 search(bad)");
        check(b1.search(".ad"), true, "[暴力] 示例 search(.ad)");
        check(b1.search("b.."), true, "[暴力] 示例 search(b..)");

        BruteForce b2 = new BruteForce();
        b2.addWord("a");
        b2.addWord("ab");
        check(b2.search("."), true, "[暴力] 单字符通配 .");
        check(b2.search("a"), true, "[暴力] 精确 a");
        check(b2.search(".."), true, "[暴力] 两位通配 ..");
        check(b2.search("..."), false, "[暴力] 长度过长 ...");
        check(b2.search(".b"), true, "[暴力] .b 命中 ab");
        check(b2.search("a."), true, "[暴力] a. 命中 ab");
        check(b2.search("b"), false, "[暴力] 未插入 b");
        check(b2.search("a.b"), false, "[暴力] 长度不匹配 a.b");

        BruteForce b3 = new BruteForce();
        b3.addWord("at");
        b3.addWord("and");
        b3.addWord("an");
        b3.addWord("add");
        check(b3.search("a"), false, "[暴力] 前缀 an 不是完整单词");
        check(b3.search(".at"), false, "[暴力] 缺少 ?at 匹配");
        b3.addWord("bat");
        check(b3.search(".at"), true, "[暴力] 补 bat 后 .at");
        check(b3.search("an."), true, "[暴力] an. 命中 and");
        check(b3.search("a.d"), true, "[暴力] a.d 命中 and/add");
        check(b3.search("a.."), true, "[暴力] a.. 命中 and/add");
        check(b3.search("a..."), false, "[暴力] a... 无匹配");
        check(b3.search("b.t"), true, "[暴力] b.t 命中 bat");
        check(b3.search("b.."), true, "[暴力] b.. 命中 bat");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：HashSet 存所有单词；search 时遍历同长度单词逐字符比较，遇 '.' 跳过。
    // 时间：addWord O(1)，search O(n·L)（n 为单词总数，L 为单词长度） / 空间 O(总字符数)。
    static class BruteForce {
        private final Set<String> words = new HashSet<>();

        public void addWord(String word) {
            words.add(word);
        }

        public boolean search(String word) {
            for (String w : words) {
                if (w.length() != word.length()) {
                    continue;
                }
                boolean match = true;
                for (int i = 0; i < word.length(); i++) {
                    char c = word.charAt(i);
                    if (c != '.' && c != w.charAt(i)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    return true;
                }
            }
            return false;
        }
    }

    private static void check(boolean actual, boolean expected, String label) {
        boolean ok = actual == expected;
        if (ok) passed++; else failed++;
        System.out.printf("%-36s actual=%-5b expected=%-5b %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
    }

    private static void summary() {
        System.out.println(failed == 0 ? "ALL PASS (" + passed + " cases)"
                : "FAILURES: " + failed + " failed / " + (passed + failed) + " cases");
    }
}
