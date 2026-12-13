# 16 · Trie与设计

> 阶段：强化期 ｜ 旧周次（仅对照）：W23 ｜ 必做 5 道 / 选做 1 道

## 这个模块在练什么

Trie 用公共前缀压缩查询；设计题先列操作和时间要求，再选数据结构。位运算记住三个套路：XOR 消对、n&(n-1) 消最低位 1（也用于统计 1 的个数）、n&-n 取最低位。

## 识别信号

前缀、单词搜索、O(1) 随机、缓存、只出现一次、1 的个数、缺失数。

## 必会模板

TrieNode；swap-remove 随机集合；XOR；lowbit；popcount（`n & (n-1)`）。

## 常见坑

Trie 子节点数组；设计题重复插入/容量 0；位运算优先级。

## 术语

> 本模块常用术语；跨模块缩写速查见根目录 `术语表.md`。

| 中文 | 英文（缩写） | 解释 |
|---|---|---|
| 字典树 | Trie / Prefix Tree | 按字符逐层存公共前缀；查询 O(L)，L 为单词长度；208、211。 |
| 前缀 | Prefix | 字符串开头的一段；Trie 的核心。 |
| 位运算 | Bit Manipulation | 直接操作二进制位：按位与、按位或、异或、取反、移位。 |
| 异或 | Exclusive OR（XOR） | 相同为 0、不同为 1；`a ^ a = 0`；136。 |
| lowbit | Lowbit / Lowest Set Bit | `n & -n` 取出最低位的 1。 |
| popcount | Population Count / Hamming Weight | 二进制中 1 的个数；`n &= n - 1` 每次消掉最低位的 1；191。 |
| 补码 | Two's Complement | 有符号整数的表示方式；`-n = ~n + 1`。 |
| 随机集合 | Randomized Set | O(1) 插入/删除/随机取；380。 |
| 交换删除 | Swap-remove | 与末尾交换再删除，O(1)，但会打乱顺序；380。 |
| 设计题 | Design Problem | 先列操作和时间要求，再选数据结构；146、155、380。 |

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 208 | [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Trie · 前缀树 | 必做 |
| ☐ | 211 | [Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Trie · 通配符搜索 | 必做 |
| ☐ | 380 | [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) | Medium | 设计 · O(1) 随机 | 必做 |
| ☐ | 136 | [Single Number](https://leetcode.com/problems/single-number/) | Easy | 位运算 · XOR | 必做 |
| ☐ | 191 | [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | Easy | 位运算 · popcount | 必做 |
| ☐ | 268 | [Missing Number](https://leetcode.com/problems/missing-number/) | Easy | 位运算 · XOR/求和 | 选做 |

> 工作迁移：208/211 对应自动补全、前缀索引与敏感词搜索；380 对应 O(1) 随机抽样；136/191/268 对应权限位、特征标记、缺失 ID/校验和。

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本模块的必会模板（需要时对照 `模板库说明.md` 里的 `Template_*.java`）默写一遍核心框架。
