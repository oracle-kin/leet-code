/*
 * ============================================================
 * [必做] 0341. Flatten Nested List Iterator
 * 难度：Medium
 * 链接：https://leetcode.com/problems/flatten-nested-list-iterator/
 * 模块：05 栈与队列
 * 题型标签：栈 · 嵌套结构展开 · 设计
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：构造时递归展开所有整数放进 List，next/hasNext 按下标访问；
 *          构造 O(n)，之后 O(1)，但一次性展开全部元素。
 * 2) 优化：栈惰性展开；构造时把顶层元素逆序压栈；hasNext() 时若栈顶是列表就弹出并把子元素逆序压栈，
 *          直到栈顶是整数；next() 弹出栈顶整数；均摊 O(n)。
 * 3) 复杂度：时间 O(n) 总计（每个元素进出栈各一次，均摊 next/hasNext O(1)）/ 空间 O(n)。
 *
 * 不变量：栈从栈顶到栈底的顺序就是尚未输出的元素顺序；
 *         栈顶可能是待展开的列表，hasNext() 负责把它展开到暴露整数或栈空。
 * 坑：
 *  - 构造时和展开列表时都必须“逆序”压栈，才能按原顺序弹出；
 *  - hasNext() 必须用 while 循环展开，可能连续遇到多层嵌套列表；
 *  - next() 调用前应确保 hasNext() 为 true，否则抛 NoSuchElementException；
 *  - 空列表、空嵌套列表 [[[]]] 都应判定为没有元素。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m05_stack_queue;

import java.util.*;

public class Q06_LeetCode_0341_Flatten_Nested_List_Iterator {

    // LeetCode 341 会提供 NestedInteger 接口；本地写一份同样的接口用于调试。
    interface NestedInteger {
        boolean isInteger();
        Integer getInteger();
        List<NestedInteger> getList();
    }

    // 提交到 LeetCode 时，把这个类取出并去掉 static。
    static class NestedIterator implements Iterator<Integer> {
        private final Deque<NestedInteger> stack = new ArrayDeque<>();

        public NestedIterator(List<NestedInteger> nestedList) {
            // 逆序压栈，保证栈顶是最先输出的元素
            if (nestedList != null) {
                for (int i = nestedList.size() - 1; i >= 0; i--) {
                    stack.push(nestedList.get(i));
                }
            }
        }

        @Override
        public boolean hasNext() {
            // 惰性展开：栈顶是列表就弹出，并把其子元素逆序压栈
            while (!stack.isEmpty() && !stack.peek().isInteger()) {
                NestedInteger top = stack.pop();
                List<NestedInteger> children = top.getList();
                if (children != null) {
                    for (int i = children.size() - 1; i >= 0; i--) {
                        stack.push(children.get(i));
                    }
                }
            }
            return !stack.isEmpty();
        }

        @Override
        public Integer next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return stack.pop().getInteger();
        }
    }

    public static void main(String[] args) {
        // 题面示例
        check(list(nested(value(1), value(1)), value(2), nested(value(1), value(1))),
                List.of(1, 1, 2, 1, 1), "题面示例 1");
        check(list(value(1), nested(value(4), nested(value(6)))),
                List.of(1, 4, 6), "题面示例 2");

        // 边界
        check(list(), List.of(), "空列表");
        check(list(nested()), List.of(), "空嵌套列表");
        check(list(nested(nested())), List.of(), "多层空列表");
        check(list(value(1)), List.of(1), "单元素");
        check(list(value(0), value(0), value(0)), List.of(0, 0, 0), "多个 0");
        check(list(nested(value(1), nested(value(2), nested(value(3), nested(value(4))))), value(5)),
                List.of(1, 2, 3, 4, 5), "深层右嵌套");
        check(list(nested(value(1), value(2)), nested(value(3)), nested(value(4), nested(value(5), value(6)))),
                List.of(1, 2, 3, 4, 5, 6), "多个列表混合");
        check(list(nested(nested(nested(value(7))))), List.of(7), "多层单元素");
        check(list(nested(value(-1), value(-2)), value(-3)),
                List.of(-1, -2, -3), "负数");
        check(list(value(1), nested(), value(2)), List.of(1, 2), "中间空列表");
        check(list(nested(value(1), nested()), value(2)), List.of(1, 2), "嵌套空列表");
        check(list(nested(nested(value(1), value(2)), value(3)), nested(value(4))),
                List.of(1, 2, 3, 4), "左右嵌套");

        // 暴力解法：同一批用例在全新的 BruteForce 实例上重放
        checkBrute(list(nested(value(1), value(1)), value(2), nested(value(1), value(1))),
                List.of(1, 1, 2, 1, 1), "[暴力] 题面示例 1");
        checkBrute(list(value(1), nested(value(4), nested(value(6)))),
                List.of(1, 4, 6), "[暴力] 题面示例 2");
        checkBrute(list(), List.of(), "[暴力] 空列表");
        checkBrute(list(nested()), List.of(), "[暴力] 空嵌套列表");
        checkBrute(list(nested(nested())), List.of(), "[暴力] 多层空列表");
        checkBrute(list(value(1)), List.of(1), "[暴力] 单元素");
        checkBrute(list(value(0), value(0), value(0)), List.of(0, 0, 0), "[暴力] 多个 0");
        checkBrute(list(nested(value(1), nested(value(2), nested(value(3), nested(value(4))))), value(5)),
                List.of(1, 2, 3, 4, 5), "[暴力] 深层右嵌套");
        checkBrute(list(nested(value(1), value(2)), nested(value(3)), nested(value(4), nested(value(5), value(6)))),
                List.of(1, 2, 3, 4, 5, 6), "[暴力] 多个列表混合");
        checkBrute(list(nested(nested(nested(value(7))))), List.of(7), "[暴力] 多层单元素");
        checkBrute(list(nested(value(-1), value(-2)), value(-3)),
                List.of(-1, -2, -3), "[暴力] 负数");
        checkBrute(list(value(1), nested(), value(2)), List.of(1, 2), "[暴力] 中间空列表");
        checkBrute(list(nested(value(1), nested()), value(2)), List.of(1, 2), "[暴力] 嵌套空列表");
        checkBrute(list(nested(nested(value(1), value(2)), value(3)), nested(value(4))),
                List.of(1, 2, 3, 4), "[暴力] 左右嵌套");

        summary();
    }

    // 本地测试用的 NestedInteger 实现
    private static class TestNestedInteger implements NestedInteger {
        private final Integer value;
        private final List<NestedInteger> list;

        private TestNestedInteger(Integer value) {
            this.value = value;
            this.list = null;
        }

        private TestNestedInteger(List<NestedInteger> list) {
            this.value = null;
            this.list = list;
        }

        @Override
        public boolean isInteger() {
            return value != null;
        }

        @Override
        public Integer getInteger() {
            return value;
        }

        @Override
        public List<NestedInteger> getList() {
            return list;
        }
    }

    private static NestedInteger value(int v) {
        return new TestNestedInteger(v);
    }

    private static NestedInteger nested(NestedInteger... items) {
        return new TestNestedInteger(new ArrayList<>(Arrays.asList(items)));
    }

    // 顶层列表（NestedIterator 构造函数接收 List<NestedInteger>）
    private static List<NestedInteger> list(NestedInteger... items) {
        return new ArrayList<>(Arrays.asList(items));
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(List<NestedInteger> input, List<Integer> expected, String label) {
        NestedIterator iterator = new NestedIterator(input);
        List<Integer> actual = new ArrayList<>();
        while (iterator.hasNext()) {
            iterator.hasNext(); // 连续调用 hasNext 应幂等
            actual.add(iterator.next());
        }
        boolean drained = !iterator.hasNext() && !iterator.hasNext();
        boolean ok = drained && actual.equals(expected);
        System.out.printf("%-20s actual=%-22s expected=%-22s %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        if (ok) {
            passed++;
        } else {
            failed++;
        }
    }

    private static void checkBrute(List<NestedInteger> input, List<Integer> expected, String label) {
        BruteForce iterator = new BruteForce(input);
        List<Integer> actual = new ArrayList<>();
        while (iterator.hasNext()) {
            iterator.hasNext(); // 连续调用 hasNext 应幂等
            actual.add(iterator.next());
        }
        boolean drained = !iterator.hasNext() && !iterator.hasNext();
        boolean ok = drained && actual.equals(expected);
        System.out.printf("%-20s actual=%-22s expected=%-22s %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        if (ok) {
            passed++;
        } else {
            failed++;
        }
    }

    // 暴力解法：构造时递归展开所有整数放进 List，next/hasNext 按下标访问；
    // 构造 O(n)，之后 O(1)，但一次性展开全部元素。
    static class BruteForce implements Iterator<Integer> {
        private final List<Integer> flattened = new ArrayList<>();
        private int index = 0;

        public BruteForce(List<NestedInteger> nestedList) {
            if (nestedList != null) {
                flatten(nestedList);
            }
        }

        private void flatten(List<NestedInteger> list) {
            for (NestedInteger item : list) {
                if (item.isInteger()) {
                    flattened.add(item.getInteger());
                } else if (item.getList() != null) {
                    flatten(item.getList());
                }
            }
        }

        @Override
        public boolean hasNext() {
            return index < flattened.size();
        }

        @Override
        public Integer next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return flattened.get(index++);
        }
    }

    private static void summary() {
        System.out.println(failed == 0
                ? "ALL PASS (" + passed + " cases)"
                : "FAILED " + failed + " / " + (passed + failed) + " cases");
    }
}
