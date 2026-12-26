/*
 * ============================================================
 * [必做] 0380. Insert Delete GetRandom O(1)
 * 难度：Medium
 * 链接：https://leetcode.com/problems/insert-delete-getrandom-o1/
 * 模块：16 Trie与设计
 * 题型标签：设计 · O(1) 随机
 * ============================================================
 *
 * 做题前先写 3 行：
 * 1) 暴力：HashSet 存元素；getRandom 时把 set 转数组随机取 → O(n) 每次随机。
 * 2) 优化：ArrayList 紧凑存元素支持按下标 O(1) 随机访问，HashMap 记录「值 -> 下标」；
 *          删除时把末尾元素换到待删下标，再删末尾，保证数组无空洞且 O(1)。
 * 3) 复杂度：insert/remove/getRandom 平均时间 O(1)，空间 O(n)。
 *
 * 不变量：map 中每个 key 都对应 list 中唯一且正确的下标；list 中无重复、无空洞。
 * 坑：删除的正好是末尾元素时不要把自己再写回 map；先记录 lastVal 再删除/覆盖；
 *     getRandom 用 [0, list.size()) 的随机下标，调用前提是集合非空。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m16_trie_design;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class Q03_LeetCode_0380_Insert_Delete_GetRandom_O_1 {

    public static void main(String[] args) {
        // LeetCode 示例
        RandomizedSet rs = new RandomizedSet();
        check(rs.insert(1), true, "示例 insert(1)");
        check(rs.remove(2), false, "示例 remove(2) 不存在");
        check(rs.insert(2), true, "示例 insert(2)");
        int r = rs.getRandom();
        check(r == 1 || r == 2, true, "示例 getRandom in {1,2}");
        check(rs.remove(1), true, "示例 remove(1)");
        check(rs.insert(2), false, "示例 重复 insert(2)");
        check(rs.getRandom() == 2, true, "示例 仅剩 2 -> getRandom==2");

        // 删除末尾 / 删除中间 / 删除后随机只返回仍在集合中的值
        RandomizedSet rs2 = new RandomizedSet();
        check(rs2.remove(5), false, "空集合 remove(5)");
        check(rs2.insert(10), true, "insert(10)");
        check(rs2.insert(20), true, "insert(20)");
        check(rs2.insert(30), true, "insert(30)");
        check(rs2.remove(30), true, "删除末尾 remove(30)");
        Set<Integer> alive = new HashSet<>(List.of(10, 20));
        boolean allAlive = true;
        for (int i = 0; i < 300; i++) {
            if (!alive.contains(rs2.getRandom())) {
                allAlive = false;
                break;
            }
        }
        check(allAlive, true, "300 次 getRandom 只返回 {10,20}");
        check(rs2.remove(10), true, "删除头部 remove(10)");
        check(rs2.getRandom() == 20, true, "仅剩 20 -> getRandom==20");
        check(rs2.remove(10), false, "重复 remove(10)");

        // 删空过程中间删除与随机覆盖
        RandomizedSet rs3 = new RandomizedSet();
        for (int v = 0; v < 20; v++) {
            rs3.insert(v);
        }
        Set<Integer> set3 = new HashSet<>();
        for (int v = 0; v < 20; v++) {
            set3.add(v);
        }
        boolean randomOk = true;
        for (int v = 0; v < 20; v += 2) { // 删偶数：中途删中间元素
            if (!rs3.remove(v)) {
                randomOk = false;
            }
            set3.remove(v);
            for (int k = 0; k < 30; k++) {
                if (!set3.contains(rs3.getRandom())) {
                    randomOk = false;
                    break;
                }
            }
        }
        check(randomOk, true, "删偶数过程中随机值始终合法");
        for (int v = 1; v < 20; v += 2) {
            rs3.remove(v);
            set3.remove(v);
        }
        check(set3.isEmpty(), true, "全部删除完成");

        // 暴力解法：同一批操作序列在全新实例上重放
        BruteForce brute1 = new BruteForce();
        check(brute1.insert(1), true, "[暴力] 示例 insert(1)");
        check(brute1.remove(2), false, "[暴力] 示例 remove(2) 不存在");
        check(brute1.insert(2), true, "[暴力] 示例 insert(2)");
        int br = brute1.getRandom();
        check(br == 1 || br == 2, true, "[暴力] 示例 getRandom in {1,2}");
        check(brute1.remove(1), true, "[暴力] 示例 remove(1)");
        check(brute1.insert(2), false, "[暴力] 示例 重复 insert(2)");
        check(brute1.getRandom() == 2, true, "[暴力] 示例 仅剩 2 -> getRandom==2");

        BruteForce brute2 = new BruteForce();
        check(brute2.remove(5), false, "[暴力] 空集合 remove(5)");
        check(brute2.insert(10), true, "[暴力] insert(10)");
        check(brute2.insert(20), true, "[暴力] insert(20)");
        check(brute2.insert(30), true, "[暴力] insert(30)");
        check(brute2.remove(30), true, "[暴力] 删除末尾 remove(30)");
        Set<Integer> bruteAlive = new HashSet<>(List.of(10, 20));
        boolean bruteAllAlive = true;
        for (int i = 0; i < 300; i++) {
            if (!bruteAlive.contains(brute2.getRandom())) {
                bruteAllAlive = false;
                break;
            }
        }
        check(bruteAllAlive, true, "[暴力] 300 次 getRandom 只返回 {10,20}");
        check(brute2.remove(10), true, "[暴力] 删除头部 remove(10)");
        check(brute2.getRandom() == 20, true, "[暴力] 仅剩 20 -> getRandom==20");
        check(brute2.remove(10), false, "[暴力] 重复 remove(10)");

        BruteForce brute3 = new BruteForce();
        for (int v = 0; v < 20; v++) {
            brute3.insert(v);
        }
        Set<Integer> bruteSet3 = new HashSet<>();
        for (int v = 0; v < 20; v++) {
            bruteSet3.add(v);
        }
        boolean bruteRandomOk = true;
        for (int v = 0; v < 20; v += 2) { // 删偶数：中途删中间元素
            if (!brute3.remove(v)) {
                bruteRandomOk = false;
            }
            bruteSet3.remove(v);
            for (int k = 0; k < 30; k++) {
                if (!bruteSet3.contains(brute3.getRandom())) {
                    bruteRandomOk = false;
                    break;
                }
            }
        }
        check(bruteRandomOk, true, "[暴力] 删偶数过程中随机值始终合法");
        for (int v = 1; v < 20; v += 2) {
            brute3.remove(v);
            bruteSet3.remove(v);
        }
        check(bruteSet3.isEmpty(), true, "[暴力] 全部删除完成");

        summary();
    }

    // 提交到 LeetCode 时，把 RandomizedSet 类取出并去掉 static；本地调试保留外层包装。
    static class RandomizedSet {
        private final List<Integer> list = new ArrayList<>();
        private final Map<Integer, Integer> indexOf = new HashMap<>();

        public RandomizedSet() {
            // 无需额外初始化
        }

        public boolean insert(int val) {
            if (indexOf.containsKey(val)) {
                return false;
            }
            // 新元素追加到末尾，下标即 list.size()-1
            indexOf.put(val, list.size());
            list.add(val);
            return true;
        }

        public boolean remove(int val) {
            Integer idx = indexOf.get(val);
            if (idx == null) {
                return false;
            }
            int lastIdx = list.size() - 1;
            int lastVal = list.get(lastIdx);
            indexOf.remove(val);
            if (idx != lastIdx) {
                // 用末尾元素填洞，并更新末尾元素的新下标
                list.set(idx, lastVal);
                indexOf.put(lastVal, idx);
            }
            // 删除末尾（此时末尾元素已无引用）
            list.remove(lastIdx);
            return true;
        }

        public int getRandom() {
            int idx = ThreadLocalRandom.current().nextInt(list.size());
            return list.get(idx);
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：ArrayList 存元素，insert/remove 用 contains/indexOf 线性扫描；getRandom 按下标随机取。
    // 时间：insert/remove O(n)，getRandom O(1) / 空间 O(n)。
    static class BruteForce {
        private final List<Integer> list = new ArrayList<>();

        public BruteForce() {
            // 无需额外初始化
        }

        public boolean insert(int val) {
            if (list.contains(val)) {
                return false;
            }
            list.add(val);
            return true;
        }

        public boolean remove(int val) {
            int idx = list.indexOf(val);
            if (idx < 0) {
                return false;
            }
            list.remove(idx);
            return true;
        }

        public int getRandom() {
            int idx = ThreadLocalRandom.current().nextInt(list.size());
            return list.get(idx);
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
