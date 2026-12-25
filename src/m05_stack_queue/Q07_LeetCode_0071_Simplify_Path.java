/*
 * ============================================================
 * [选做] 0071. Simplify Path
 * 难度：Medium
 * 链接：https://leetcode.com/problems/simplify-path/
 * 模块：05 栈与队列
 * 题型标签：栈 · 路径简化
 * ============================================================
 *
 * 做题前先写 3 行（写在下面，不要只放在脑子里）：
 * 1) 暴力：反复用字符串替换处理 "/./"、"//" 和 "/../" 直到不再变化；
 *          最坏时间 O(n²) / 空间 O(n)。
 * 2) 优化：按 '/' 切分，用栈保存有效目录；空段和 "." 忽略，".." 弹出栈顶（栈空则忽略），
 *          其余目录入栈；最后用 "/" 拼接；时间 O(n) / 空间 O(n)。
 * 3) 复杂度：时间 O(n) / 空间 O(n)。
 *
 * 不变量：栈中从底到顶保存当前路径的目录序列；".." 只弹出最近一级，根目录处的 ".." 不产生效果。
 * 坑：
 *  - 连续斜杠 split 后会产生空串，必须忽略；
 *  - 根目录再 ".." 仍是根目录，栈空时不要抛异常；
 *  - "." 忽略，但 "..."、".hidden" 是合法目录名；
 *  - 结果为空时返回 "/"，否则每个目录前加一个 "/"。
 *
 * 固定流程：读题 → 识别题型 → 暴力 → 优化 → 边界 → 编码 → 测试 → 复盘
 * 卡住规则：Easy 15 分钟 / Medium 25 分钟独立思考；不到时间不看题解。
 */
package m05_stack_queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class Q07_LeetCode_0071_Simplify_Path {

    // 提交到 LeetCode 时，把 Solution 类取出并去掉 static；本地调试保留外层包装。
    static class Solution {
        public String simplifyPath(String path) {
            if (path == null || path.isEmpty()) {
                return "/";
            }
            Deque<String> stack = new ArrayDeque<>(); // 从底到顶为目录序列

            for (String part : path.split("/")) {
                if (part.isEmpty() || part.equals(".")) {
                    continue; // 连续斜杠产生的空段和 "." 都忽略
                }
                if (part.equals("..")) {
                    if (!stack.isEmpty()) {
                        stack.pollLast(); // 回退一级；已在根目录则忽略
                    }
                } else {
                    stack.offerLast(part);
                }
            }
            if (stack.isEmpty()) {
                return "/";
            }
            StringBuilder result = new StringBuilder();
            for (String dir : stack) {
                result.append('/').append(dir);
            }
            return result.toString();
        }
    }

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        Solution solution = new Solution();

        // 题面示例
        check(solution.simplifyPath("/home/"), "/home", "题面示例 1");
        check(solution.simplifyPath("/../"), "/", "题面示例 2");
        check(solution.simplifyPath("/home//foo/"), "/home/foo", "题面示例 3");

        // 边界
        check(solution.simplifyPath("/"), "/", "根路径");
        check(solution.simplifyPath("/."), "/", "单点");
        check(solution.simplifyPath("/.."), "/", "根目录回退");
        check(solution.simplifyPath("/a/./b/../../c/"), "/c", "多级回退");
        check(solution.simplifyPath("/a/../../b/../c//.//"), "/c", "根以上回退忽略");
        check(solution.simplifyPath("/a//b////c/d//././/.."), "/a/b/c", "大量斜杠与点");
        check(solution.simplifyPath("/..."), "/...", "三点是合法目录");
        check(solution.simplifyPath("/a/.."), "/", "回退到根");
        check(solution.simplifyPath("/a/b/c/../../../.."), "/", "多次越界回退");
        check(solution.simplifyPath("/.../a/../b/c/../d/./"), "/.../b/d", "混合特殊目录名");
        check(solution.simplifyPath("/usr/local/bin/../lib"), "/usr/local/lib", "常见路径");
        check(solution.simplifyPath("/a/.../b"), "/a/.../b", "中间三点目录");
        check(solution.simplifyPath("//"), "/", "全斜杠");
        check(solution.simplifyPath("/a/b/.."), "/a", "末尾回退");
        check(solution.simplifyPath("/a/../b"), "/b", "中间回退");
        check(solution.simplifyPath("/.hidden/a"), "/.hidden/a", "点开头目录");
        check(solution.simplifyPath("/../a"), "/a", "开头越界回退");

        summary();
    }

    private static void check(String actual, String expected, String label) {
        boolean ok = actual.equals(expected);
        System.out.printf("%-24s actual=%-16s expected=%-16s %s%n",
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
