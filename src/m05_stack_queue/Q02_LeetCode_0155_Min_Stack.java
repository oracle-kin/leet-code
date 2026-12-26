/*
 * ============================================================
 * [必做] 0155. Min Stack
 * 难度：Medium
 * 链接：https://leetcode.com/problems/min-stack/
 * 模块：05 栈与队列
 * 题型标签：设计 · 辅助栈
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：主栈保存元素，getMin 时遍历整个主栈取最小值；
 *          push/pop/top O(1)，getMin O(n)；空间 O(n)。
 * 2) 优化：主栈 + 辅助栈同步记录当前最小值；push 时辅助栈压入 min(val, 原最小值)，
 *          pop 时两栈一起弹出；每个操作 O(1)。
 * 3) 复杂度：时间 O(1)（push/pop/top/getMin 均为 O(1)）/ 空间 O(n)。
 *
 * 不变量：mins 与 values 等长，mins 栈顶始终等于当前 values 中所有元素的最小值。
 * 坑：
 *  - 新元素比当前最小值大时，辅助栈也必须压入“当前最小值”，保证两栈等长、弹出后最小值可恢复；
 *  - 最小值重复出现时也要照常压入；
 *  - pop 时两个栈必须同步弹出；
 *  - 题目保证 pop/top/getMin 在栈非空时调用。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m05_stack_queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q02_LeetCode_0155_Min_Stack {

    // 提交到 LeetCode 时，把 MinStack 类取出并去掉 static；本地调试保留外层包装。
    static class MinStack {
        private final Deque<Integer> values; // 主栈
        private final Deque<Integer> mins;   // 辅助栈：对应层的最小值

        public MinStack() {
            values = new ArrayDeque<>();
            mins = new ArrayDeque<>();
        }

        public void push(int val) {
            values.push(val);
            if (mins.isEmpty()) {
                mins.push(val);
            } else {
                mins.push(Math.min(val, mins.peek()));
            }
        }

        public void pop() {
            values.pop();
            mins.pop(); // 与主栈同步弹出
        }

        public int top() {
            return values.peek();
        }

        public int getMin() {
            return mins.peek();
        }
    }

    public static void main(String[] args) {
        // 题面示例
        MinStack ms = new MinStack();
        ms.push(-2);
        ms.push(0);
        ms.push(-3);
        check(ms.getMin(), -3, "示例 getMin");
        ms.pop();
        check(ms.top(), 0, "示例 pop 后 top");
        check(ms.getMin(), -2, "示例 pop 后 getMin");

        // 递增栈：最小值一直在栈底
        MinStack ms2 = new MinStack();
        ms2.push(1);
        ms2.push(2);
        ms2.push(3);
        check(ms2.getMin(), 1, "递增栈 getMin");
        ms2.pop();
        check(ms2.top(), 2, "递增栈 pop 后 top");
        check(ms2.getMin(), 1, "递增栈 pop 后 getMin");
        ms2.pop();
        check(ms2.top(), 1, "递增栈再 pop 后 top");
        check(ms2.getMin(), 1, "递增栈再 pop 后 getMin");
        ms2.pop();
        ms2.push(0);
        check(ms2.getMin(), 0, "清空后 push 0");
        check(ms2.top(), 0, "清空后 top");

        // 重复最小值
        MinStack ms3 = new MinStack();
        ms3.push(0);
        ms3.push(0);
        check(ms3.getMin(), 0, "重复最小值 getMin");
        ms3.pop();
        check(ms3.getMin(), 0, "弹出重复最小值后 getMin");
        ms3.push(-1);
        check(ms3.getMin(), -1, "push 更小值");
        ms3.pop();
        check(ms3.getMin(), 0, "弹出更小值后恢复");
        check(ms3.top(), 0, "弹出更小值后 top");

        // 中间出现最小值
        MinStack ms4 = new MinStack();
        ms4.push(3);
        ms4.push(1);
        ms4.push(2);
        check(ms4.getMin(), 1, "中间最小值 getMin");
        ms4.pop();
        check(ms4.getMin(), 1, "弹出非最小 top 后 getMin");
        check(ms4.top(), 1, "弹出后 top");
        ms4.pop();
        check(ms4.getMin(), 3, "弹出最小值后恢复");
        check(ms4.top(), 3, "弹出最小值后 top");

        // 整型极值
        MinStack ms5 = new MinStack();
        ms5.push(Integer.MAX_VALUE);
        ms5.push(Integer.MIN_VALUE);
        check(ms5.getMin(), Integer.MIN_VALUE, "极值 getMin");
        ms5.pop();
        check(ms5.getMin(), Integer.MAX_VALUE, "极值弹出后 getMin");
        check(ms5.top(), Integer.MAX_VALUE, "极值弹出后 top");

        // 单元素反复操作
        MinStack ms6 = new MinStack();
        ms6.push(5);
        check(ms6.top(), 5, "单元素 top");
        check(ms6.getMin(), 5, "单元素 getMin");
        ms6.pop();
        ms6.push(-5);
        check(ms6.getMin(), -5, "弹出后重新 push getMin");

        // 暴力解法：同一批场景在全新的 BruteForce 实例上重放
        BruteForce b1 = new BruteForce();
        b1.push(-2);
        b1.push(0);
        b1.push(-3);
        check(b1.getMin(), -3, "[暴力] 示例 getMin");
        b1.pop();
        check(b1.top(), 0, "[暴力] 示例 pop 后 top");
        check(b1.getMin(), -2, "[暴力] 示例 pop 后 getMin");

        BruteForce b2 = new BruteForce();
        b2.push(1);
        b2.push(2);
        b2.push(3);
        check(b2.getMin(), 1, "[暴力] 递增栈 getMin");
        b2.pop();
        check(b2.top(), 2, "[暴力] 递增栈 pop 后 top");
        check(b2.getMin(), 1, "[暴力] 递增栈 pop 后 getMin");
        b2.pop();
        check(b2.top(), 1, "[暴力] 递增栈再 pop 后 top");
        check(b2.getMin(), 1, "[暴力] 递增栈再 pop 后 getMin");
        b2.pop();
        b2.push(0);
        check(b2.getMin(), 0, "[暴力] 清空后 push 0");
        check(b2.top(), 0, "[暴力] 清空后 top");

        BruteForce b3 = new BruteForce();
        b3.push(0);
        b3.push(0);
        check(b3.getMin(), 0, "[暴力] 重复最小值 getMin");
        b3.pop();
        check(b3.getMin(), 0, "[暴力] 弹出重复最小值后 getMin");
        b3.push(-1);
        check(b3.getMin(), -1, "[暴力] push 更小值");
        b3.pop();
        check(b3.getMin(), 0, "[暴力] 弹出更小值后恢复");
        check(b3.top(), 0, "[暴力] 弹出更小值后 top");

        BruteForce b4 = new BruteForce();
        b4.push(3);
        b4.push(1);
        b4.push(2);
        check(b4.getMin(), 1, "[暴力] 中间最小值 getMin");
        b4.pop();
        check(b4.getMin(), 1, "[暴力] 弹出非最小 top 后 getMin");
        check(b4.top(), 1, "[暴力] 弹出后 top");
        b4.pop();
        check(b4.getMin(), 3, "[暴力] 弹出最小值后恢复");
        check(b4.top(), 3, "[暴力] 弹出最小值后 top");

        BruteForce b5 = new BruteForce();
        b5.push(Integer.MAX_VALUE);
        b5.push(Integer.MIN_VALUE);
        check(b5.getMin(), Integer.MIN_VALUE, "[暴力] 极值 getMin");
        b5.pop();
        check(b5.getMin(), Integer.MAX_VALUE, "[暴力] 极值弹出后 getMin");
        check(b5.top(), Integer.MAX_VALUE, "[暴力] 极值弹出后 top");

        BruteForce b6 = new BruteForce();
        b6.push(5);
        check(b6.top(), 5, "[暴力] 单元素 top");
        check(b6.getMin(), 5, "[暴力] 单元素 getMin");
        b6.pop();
        b6.push(-5);
        check(b6.getMin(), -5, "[暴力] 弹出后重新 push getMin");

        summary();
    }

    private static int passed = 0;
    private static int failed = 0;

    // 暴力解法：主栈保存元素，getMin 时遍历整个主栈取最小值；
    // push/pop/top O(1)，getMin O(n)；空间 O(n)。
    static class BruteForce {
        private final Deque<Integer> values = new ArrayDeque<>();

        public BruteForce() {
        }

        public void push(int val) {
            values.push(val);
        }

        public void pop() {
            values.pop();
        }

        public int top() {
            return values.peek();
        }

        public int getMin() {
            int min = Integer.MAX_VALUE;
            for (int v : values) {
                min = Math.min(min, v);
            }
            return min;
        }
    }

    private static void check(int actual, int expected, String label) {
        boolean ok = actual == expected;
        System.out.printf("%-24s actual=%-12d expected=%-12d %s%n",
                label, actual, expected, ok ? "PASS" : "FAIL");
        if (ok) {
            passed++;
        } else {
            failed++;
        }
    }

    private static void summary() {
        System.out.println(failed == 0
                ? "ALL PASS (" + passed + " cases)"
                : "FAILED " + failed + " / " + (passed + failed) + " cases");
    }
}
