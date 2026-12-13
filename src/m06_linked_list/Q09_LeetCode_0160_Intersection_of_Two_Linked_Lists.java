/*
 * ============================================================
 * [选做] 0160. Intersection of Two Linked Lists
 * 难度：Easy
 * 链接：https://leetcode.com/problems/intersection-of-two-linked-lists/
 * 模块：06 链表
 * 题型标签：双指针 · 链表对齐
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
package m06_linked_list;

import java.util.*;

public class Q09_LeetCode_0160_Intersection_of_Two_Linked_Lists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            // TODO 1：先写暴力（哈希集合存 A 的节点），能跑通再优化成双指针
            // TODO 2：补边界与复杂度
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        // TODO: 用题面示例补 2-3 组测试；注意相交按节点引用判断，不按值判断
        System.out.println("TODO: add test cases");
    }
}
