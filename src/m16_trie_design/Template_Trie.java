package m16_trie_design;

public class Template_Trie {

    static class TrieNode {
        TrieNode[] next = new TrieNode[26];
        boolean isWord;
    }

    static class Trie {
        private final TrieNode root = new TrieNode();

        public void insert(String word) {
            TrieNode cur = root;
            for (char ch : word.toCharArray()) {
                int i = ch - 'a';
                if (cur.next[i] == null) cur.next[i] = new TrieNode();
                cur = cur.next[i];
            }
            cur.isWord = true;
        }

        public boolean search(String word) {
            TrieNode cur = root;
            for (char ch : word.toCharArray()) {
                int i = ch - 'a';
                if (cur.next[i] == null) return false;
                cur = cur.next[i];
            }
            return cur.isWord;
        }

        public boolean startsWith(String prefix) {
            TrieNode cur = root;
            for (char ch : prefix.toCharArray()) {
                int i = ch - 'a';
                if (cur.next[i] == null) return false;
                cur = cur.next[i];
            }
            return true;
        }
    }
}
