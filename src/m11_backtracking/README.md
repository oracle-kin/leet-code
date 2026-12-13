# 11 · 回溯

> 阶段：强化期 ｜ 旧周次（仅对照）：W14-W15 ｜ 必做 8 道 / 选做 1 道

## 这个模块在练什么

回溯 = 递归 + 选择 + 撤销选择。先画决策树，明确每层选什么、什么时候收集、什么时候剪枝。

## 识别信号

所有方案、组合、排列、切割、棋盘、单词搜索。

## 必会模板

子集；组合（start）；排列（used）；切割；棋盘；排序去重。

## 常见坑

收集时深拷贝；去重先排序；排列用 used；组合用 start；剪枝条件。

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 78 | [Subsets](https://leetcode.com/problems/subsets/) | Medium | 子集 · 选/不选 | 必做 |
| ☐ | 46 | [Permutations](https://leetcode.com/problems/permutations/) | Medium | 排列 · used | 必做 |
| ☐ | 77 | [Combinations](https://leetcode.com/problems/combinations/) | Medium | 组合 · start | 必做 |
| ☐ | 39 | [Combination Sum](https://leetcode.com/problems/combination-sum/) | Medium | 组合和 · 可重复 | 必做 |
| ☐ | 90 | [Subsets II](https://leetcode.com/problems/subsets-ii/) | Medium | 子集 II · 去重 | 必做 |
| ☐ | 17 | [Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) | Medium | 电话号 · 多叉树 | 必做 |
| ☐ | 22 | [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | 括号 · 剪枝 | 必做 |
| ☐ | 79 | [Word Search](https://leetcode.com/problems/word-search/) | Medium | 网格 · 单词搜索 | 必做 |
| ☐ | 131 | [Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) | Medium | 切割 · 回文 | 选做 |

> 工作迁移：回溯主要用于“枚举所有可行方案”——配置组合、权限组合、规则命中路径；79 的网格搜索也对应地图/矩阵中的可达性探索。N-Queens 作为棋盘剪枝变种，需要时再做。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
