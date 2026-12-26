/*
 * ============================================================
 * [必做] 0208. Implement Trie (Prefix Tree)
 * 难度：Medium
 * 链接：https://leetcode.com/problems/implement-trie-prefix-tree/
 * 模块：16 Trie与设计
 * 题型标签：Trie · 前缀树
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：用 HashSet 存所有完整单词，startsWith 时遍历所有单词逐个判断前缀 → O(总字符数) 每次查询。
 * 2) 优化：每个节点维护 26 个孩子指针 + isEnd 标记；插入/查找按字符逐层下钻，公共前缀只存一份。
 * 3) 复杂度：插入/查询/前缀查询均为 O(L)（L 为单词长度），空间 O(总字符数 * 26)（可用哈希孩子降到 O(总字符数)）。
 *
 * 不变量：从根走到某节点走过的字符序列就是该节点代表的前缀；
 *        isEnd == true 表示该路径恰好是一个已插入单词（前缀本身不一定是单词）。
 * 坑：search 必须同时检查路径存在且最后节点 isEnd；startsWith 只看路径存在。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m16_trie_design;

import java.util.HashSet;
import java.util.Set;

public class Q01_LeetCode_0208_Implement_Trie_Prefix_Tree {

    // 提交到 LeetCode 时，把 Trie 类取出并去掉 static；本地调试保留外层包装。
    static class Trie {
        private static class Node {
            Node[] children = new Node[26];
            boolean isEnd;
        }

        private final Node root;

        public Trie() {
            // 根节点不存字符，代表空前缀
            root = new Node();
        }

        public void insert(String word) {
            Node cur = root;
            for (int i = 0; i < word.length(); i++) {
                int idx = word.charAt(i) - 'a';
                if (cur.children[idx] == null) {
                    cur.children[idx] = new Node();
                }
                cur = cur.children[idx];
            }
            // 走完整个单词才标记为结尾
            cur.isEnd = true;
        }

        public boolean search(String word) {
            Node node = traverse(word);
            // 路径存在且终点是某个完整单词
            return node != null && node.isEnd;
        }

        public boolean startsWith(String prefix) {
            // 只要前缀路径存在即可，不要求 isEnd
            return traverse(prefix) != null;
        }

        /** 沿 prefix 下钻；任意一层缺孩子则返回 null。 */
        private Node traverse(String prefix) {
            Node cur = root;
            for (int i = 0; i < prefix.length(); i++) {
                int idx = prefix.charAt(i) - 'a';
                cur = cur.children[idx];
                if (cur == null) {
                    return null;
                }
            }
            return cur;
        }
    }

    public static void main(String[] args) {
        // LeetCode 示例
        Trie trie = new Trie();
        trie.insert("apple");
        check(trie.search("apple"), true, "示例 search(apple)");
        check(trie.search("app"), false, "示例 search(app) 未插入");
        check(trie.startsWith("app"), true, "示例 startsWith(app)");
        trie.insert("app");
        check(trie.search("app"), true, "补插 app 后 search(app)");

        // 边界：单个字符、重复插入、长单词前缀、不存在分支
        Trie t2 = new Trie();
        t2.insert("a");
        check(t2.search("a"), true, "单字符 search(a)");
        check(t2.startsWith("a"), true, "单字符 startsWith(a)");
        check(t2.search("ab"), false, "超出长度的 search(ab)");
        t2.insert("a");
        check(t2.search("a"), true, "重复插入 search(a)");
        t2.insert("abc");
        check(t2.search("ab"), false, "中间前缀不是单词");
        check(t2.startsWith("ab"), true, "中间前缀 startsWith(ab)");
        check(t2.search("abcd"), false, "更长的 search(abcd)");
        check(t2.startsWith("b"), false, "无分支 startsWith(b)");
        check(t2.search("b"), false, "无分支 search(b)");

        // 多单词共享前缀
        Trie t3 = new Trie();
        t3.insert("cat");
        t3.insert("car");
        t3.insert("dog");
        check(t3.search("ca"), false, "共享前缀本身不是单词");
        check(t3.startsWith("ca"), true, "共享前缀 startsWith(ca)");
        check(t3.search("car"), true, "分支 car");
        check(t3.search("cat"), true, "分支 cat");
        check(t3.search("cab"), false, "不存在的分支 cab");
        check(t3.search("dog"), true, "单词 dog");
        check(t3.startsWith("do"), true, "前缀 do");

        // 暴力解法：同一批场景在全新实例上重放
        BruteForce b1 = new BruteForce();
        b1.insert("apple");
        check(b1.search("apple"), true, "[暴力] 示例 search(apple)");
        check(b1.search("app"), false, "[暴力] 示例 search(app) 未插入");
        check(b1.startsWith("app"), true, "[暴力] 示例 startsWith(app)");
        b1.insert("app");
        check(b1.search("app"), true, "[暴力] 补插 app 后 search(app)");

        BruteForce b2 = new BruteForce();
        b2.insert("a");
        check(b2.search("a"), true, "[暴力] 单字符 search(a)");
        check(b2.startsWith("a"), true, "[暴力] 单字符 startsWith(a)");
        check(b2.search("ab"), false, "[暴力] 超出长度的 search(ab)");
        b2.insert("a");
        check(b2.search("a"), true, "[暴力] 重复插入 search(a)");
        b2.insert("abc");
        check(b2.search("ab"), false, "[暴力] 中间前缀不是单词");
        check(b2.startsWith("ab"), true, "[暴力] 中间前缀 startsWith(ab)");
        check(b2.search("abcd"), false, "[暴力] 更长的 search(abcd)");
        check(b2.startsWith("b"), false, "[暴力] 无分支 startsWith(b)");
        check(b2.search("b"), false, "[暴力] 无分支 search(b)");

        BruteForce b3 = new BruteForce();
        b3.insert("cat");
        b3.insert("car");
        b3.insert("dog");
        check(b3.search("ca"), false, "[暴力] 共享前缀本身不是单词");
        check(b3.startsWith("ca"), true, "[暴力] 共享前缀 startsWith(ca)");
        check(b3.search("car"), true, "[暴力] 分支 car");
        check(b3.search("cat"), true, "[暴力] 分支 cat");
        check(b3.search("cab"), false, "[暴力] 不存在的分支 cab");
        check(b3.search("dog"), true, "[暴力] 单词 dog");
        check(b3.startsWith("do"), true, "[暴力] 前缀 do");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：用 HashSet 存所有完整单词，search 直接查集合，startsWith 遍历所有单词逐个判断前缀。
    // 时间：insert/search O(1)，startsWith O(n·m)（n 为单词数，m 为前缀长度） / 空间 O(总字符数)。
    static class BruteForce {
        private final Set<String> words = new HashSet<>();

        public void insert(String word) {
            words.add(word);
        }

        public boolean search(String word) {
            return words.contains(word);
        }

        public boolean startsWith(String prefix) {
            for (String w : words) {
                if (w.startsWith(prefix)) {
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
