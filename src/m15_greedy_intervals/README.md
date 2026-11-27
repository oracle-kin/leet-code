# 15 · 贪心与区间

> 阶段：强化期 ｜ 旧周次（仅对照）：W22-W23 ｜ 必做 7 道 / 选做 1 道

## 这个模块在练什么

贪心是每一步取局部最优，并能证明它不劣于全局最优。区间题先排序，再按起点/终点扫描。

## 识别信号

最少/最多、覆盖、区间重叠、按结束时间排序、跳跃、加油站。

## 必会模板

最远覆盖；按结束时间排序；合并区间；插入区间；划分字母。

## 常见坑

排序 key；边界相接算不算重叠；Integer.compare 防溢出；贪心证明。

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 55 | [Jump Game](https://leetcode.com/problems/jump-game/) | Medium | 贪心 · 最远覆盖 | 必做 |
| ☐ | 45 | [Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | 贪心 · 最少步数 | 必做 |
| ☐ | 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | 区间 · 合并 | 必做 |
| ☐ | 57 | [Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | 区间 · 插入 | 必做 |
| ☐ | 435 | [Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) | Medium | 区间 · 最多不重叠 | 必做 |
| ☐ | 452 | [Minimum Number of Arrows to Burst Balloons](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) | Medium | 区间 · 最少箭 | 必做 |
| ☐ | 763 | [Partition Labels](https://leetcode.com/problems/partition-labels/) | Medium | 贪心 · 划分字母 | 必做 |
| ☐ | 134 | [Gas Station](https://leetcode.com/problems/gas-station/) | Medium | 贪心 · 加油站 | 选做 |

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用相关模块目录里的 `Template_*.java`（索引见 `模板库说明.md`）默写一遍核心框架。
