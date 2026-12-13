# 05 · 栈与队列

> 阶段：筑基期 ｜ 旧周次（仅对照）：W5 ｜ 必做 6 道 / 选做 1 道

## 这个模块在练什么

栈解决“最近相关”的问题：括号、表达式、嵌套、路径；单调栈解决“下一个更大/更小”。队列主要服务 BFS 和层序。嵌套结构（JSON、配置、表达式）优先想“栈 + 惰性展开”，不要一上来递归展开全部。

## 识别信号

括号匹配、表达式求值、嵌套解码、每日温度、柱状图、下一个更大。

## 必会模板

括号栈；表达式双栈；单调递减栈存下标；Deque 当栈/队列。

## 常见坑

栈空；弹栈时计算宽度；Deque 方法混用；负数/多位数解析。

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | 栈 · 括号匹配 | 必做 |
| ☐ | 155 | [Min Stack](https://leetcode.com/problems/min-stack/) | Medium | 设计 · 辅助栈 | 必做 |
| ☐ | 150 | [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Medium | 栈 · 表达式求值 | 必做 |
| ☐ | 394 | [Decode String](https://leetcode.com/problems/decode-string/) | Medium | 栈 · 嵌套解码 | 必做 |
| ☐ | 739 | [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | Medium | 单调栈 · 下一个更大 | 必做 |
| ☐ | 341 | [Flatten Nested List Iterator](https://leetcode.com/problems/flatten-nested-list-iterator/) | Medium | 栈 · 嵌套结构展开 · 设计 | 必做 |
| ☐ | 71 | [Simplify Path](https://leetcode.com/problems/simplify-path/) | Medium | 栈 · 路径简化 | 选做 |

> 工作迁移：341 对应 JSON/配置等嵌套结构的惰性展开；150/394 对应表达式与模板解析；71 对应路径规范化；739 对应“下一个更大值”的监控告警。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
