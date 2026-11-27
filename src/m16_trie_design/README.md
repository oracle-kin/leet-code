# 16 · Trie与设计

> 阶段：强化期 ｜ 旧周次（仅对照）：W23 ｜ 必做 5 道 / 选做 0 道

## 这个模块在练什么

Trie 用公共前缀压缩查询；设计题先列操作和时间要求，再选数据结构。位运算记住三个套路：XOR 消对、n&(n-1) 消最低位 1、n&-n 取最低位。

## 识别信号

前缀、单词搜索、O(1) 随机、缓存、只出现一次、二进制计数。

## 必会模板

TrieNode；swap-remove 随机集合；XOR；lowbit。

## 常见坑

Trie 子节点数组；设计题重复插入/容量 0；位运算优先级。

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 208 | [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Trie · 前缀树 | 必做 |
| ☐ | 211 | [Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Trie · 通配符搜索 | 必做 |
| ☐ | 380 | [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) | Medium | 设计 · O(1) 随机 | 必做 |
| ☐ | 136 | [Single Number](https://leetcode.com/problems/single-number/) | Easy | 位运算 · XOR | 必做 |
| ☐ | 338 | [Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | 位运算/DP · 计数 | 必做 |

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用相关模块目录里的 `Template_*.java`（索引见 `模板库说明.md`）默写一遍核心框架。
