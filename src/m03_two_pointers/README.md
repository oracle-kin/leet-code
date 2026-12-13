# 03 · 双指针

> 阶段：筑基期 ｜ 旧周次（仅对照）：W3 ｜ 必做 6 道 / 选做 1 道

## 这个模块在练什么

双指针利用有序性或单调性，让两个指针只朝一个方向走，把 O(n²) 降到 O(n)。先学对撞，再学快慢，再学同向读写。

## 识别信号

有序数组、两数/三数、回文、原地删除、分区。

## 必会模板

排序 + 固定 + 对撞；快慢指针；读写指针；中心扩展。

## 常见坑

去重跳过；left/right 移动条件；< 还是 <=；排序改变下标。

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | 对撞指针 · 跳过非字母 | 必做 |
| ☐ | 167 | [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | 有序 · 对撞 | 必做 |
| ☐ | 15 | [3Sum](https://leetcode.com/problems/3sum/) | Medium | 排序 + 固定 + 对撞 · 去重 | 必做 |
| ☐ | 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | 对撞 · 移动短板 | 必做 |
| ☐ | 75 | [Sort Colors](https://leetcode.com/problems/sort-colors/) | Medium | 三指针 · 荷兰国旗 | 必做 |
| ☐ | 5 | [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | Medium | 中心扩展 · 回文 | 必做 |
| ☐ | 392 | [Is Subsequence](https://leetcode.com/problems/is-subsequence/) | Easy | 同向双指针 · 子序列 | 选做 |

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
