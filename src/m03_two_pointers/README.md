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

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 双指针 | Two Pointers | 两个下标协同扫描，把 O(n²) 的枚举降到 O(n)。 |
| 对撞指针 | Converging Pointers / Opposite-direction Two Pointers | `left`/`right` 从两端向中间走；有序数组两数之和、回文。 |
| 快慢指针 | Fast and Slow Pointers | 一个走一步、一个走两步；判环、找中点。 |
| 同向双指针 | Same-direction Two Pointers | 两个指针同方向走；读写指针是典型。 |
| 中心扩展 | Expand Around Center | 以每个字符或字符间为中心向两边扩，找最长回文。 |
| 回文 | Palindrome | 正着读和反着读相同，如 `"aba"`。 |
| 荷兰国旗问题 | Dutch National Flag Problem | 三指针一趟分成 `<`、`=`、`>` 三段；75。 |

## 题目清单

| 状态 | 题号 | 题目                                                                                                  | 难度   | 题型标签                  | 要求 |
|------|------|-------------------------------------------------------------------------------------------------------|--------|---------------------------|------|
| 🟢   | 125  | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/)                                   | Easy   | 对撞指针 · 跳过非字母     | 必做 |
| 🟢   | 167  | [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | 有序 · 对撞               | 必做 |
| 🟡   | 15   | [3Sum](https://leetcode.com/problems/3sum/)                                                           | Medium | 排序 + 固定 + 对撞 · 去重 | 必做 |
| 🟡   | 11   | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/)                 | Medium | 对撞 · 移动短板           | 必做 |
| 🟢   | 75   | [Sort Colors](https://leetcode.com/problems/sort-colors/)                                             | Medium | 三指针 · 荷兰国旗         | 必做 |
| 🟡   | 5    | [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/)         | Medium | 中心扩展 · 回文           | 必做 |
| 🟢   | 392  | [Is Subsequence](https://leetcode.com/problems/is-subsequence/)                                       | Easy   | 同向双指针 · 子序列       | 选做 |

> 附加练习（不占 150 名额）：[611. Valid Triangle Number](https://leetcode.com/problems/valid-triangle-number/)
> （Medium｜排序 + 固定最大边 + 对撞 · 计数），文件 `Q08_LeetCode_0611_Valid_Triangle_Number.java`；首刷 2026-12-25 · L1；D+1（12-26）未写出对撞 while 循环 → 重置 D+1（12-27）。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
