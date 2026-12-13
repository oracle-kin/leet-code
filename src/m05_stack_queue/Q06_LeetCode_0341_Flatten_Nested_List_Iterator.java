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
 * 1) 暴力：
 * 2) 优化：
 * 3) 复杂度：时间 O( ) / 空间 O( )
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

        public NestedIterator(List<NestedInteger> nestedList) {
            // TODO 1：构造时把顶层元素逆序压栈，保证弹出顺序与原顺序一致
            // TODO 2：hasNext() 中把栈顶不是整数的列表继续展开
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("TODO");
        }

        @Override
        public Integer next() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；例如 [[1,1],2,[1,1]] → 1,1,2,1,1
        // 本地调试示例：构造 NestedInteger 实现，调用 hasNext()/next()
        System.out.println("TODO: add test cases");
    }
}
