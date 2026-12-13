# 04 · 滑动窗口

> 阶段：筑基期 ｜ 旧周次（仅对照）：W4 ｜ 必做 6 道 / 选做 1 道

## 这个模块在练什么

滑动窗口是双指针的升级：维护一个满足条件的窗口，右指针扩张、左指针收缩。每个元素最多进出窗口一次，所以是 O(n)。

## 识别信号

连续子数组/子串、最长/最短、至多/恰好 K、包含/排列。

## 必会模板

定长窗口；变长窗口；至多 K 转化为两个至多；字符计数数组。

## 常见坑

收缩条件写成 if；窗口不合法时忘记更新答案；字符集大小；恰好 K 的转化。

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | 变长窗口 · 无重复 | 必做 |
| ☐ | 209 | [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) | Medium | 变长窗口 · 最短和 | 必做 |
| ☐ | 567 | [Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Medium | 定长窗口 · 字符计数 | 必做 |
| ☐ | 438 | [Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) | Medium | 定长窗口 · 异位词 | 必做 |
| ☐ | 424 | [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Medium | 变长窗口 · 至多替换 K | 必做 |
| ☐ | 1004 | [Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/) | Medium | 变长窗口 · 至多 K 个 0 | 必做 |
| ☐ | 643 | [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) | Easy | 定长窗口 · 最大平均 | 选做 |

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
