# 02 · 哈希表

> 阶段：筑基期 ｜ 旧周次（仅对照）：W2 ｜ 必做 6 道 / 选做 0 道

## 这个模块在练什么

哈希表的核心是空间换时间：把“查找/计数/分组”从 O(n) 降到 O(1)。看到两数之和、去重、出现次数、连续序列、子数组和，第一反应应该是哈希。

## 识别信号

存在性、计数、分组、补数、连续序列、子数组和等于 K。

## 必会模板

HashSet 存在性；HashMap 计数；前缀和 + HashMap。

```java
// 存在性
Set<Integer> seen = new HashSet<>();
if (seen.contains(x)) { /* 已出现 */ }
seen.add(x);

// 计数
Map<Character, Integer> freq = new HashMap<>();
freq.merge(c, 1, Integer::sum);

// 前缀和 + HashMap：统计和为 k 的子数组个数
Map<Integer, Integer> pre = new HashMap<>();
pre.put(0, 1); // 空前缀，处理从下标 0 开始的子数组
int sum = 0, count = 0;
for (int x : nums) {
    sum += x;
    count += pre.getOrDefault(sum - k, 0);
    pre.merge(sum, 1, Integer::sum);
}
```

## 常见坑

先查后存；key 设计；重复元素；只遍历一次时别覆盖。

## 题目清单

| 状态 | 题号 | 题目 | 难度 | 题型标签 | 要求 |
|---|---|---|---|---|---|
| ☐ | 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | HashSet · 存在性 | 必做 |
| ☐ | 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | 计数 · 字符频率 | 必做 |
| ☐ | 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | HashMap · 补数 | 必做 |
| ☐ | 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | HashMap · 分组 key | 必做 |
| ☐ | 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | HashSet · 连续序列 | 必做 |
| ☐ | 560 | [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | Medium | 前缀和 + HashMap | 必做 |

## 刷题顺序

按上表从上到下做：先做必做；模块过关后再做拓展（原选做）。每道题先按 `LeetCode计划.md` 的单题 8 步流程与探究上限处理。

## 复盘

做完一题，用根目录 `复盘模板.md` 写一张卡；本模块结束后，用本 README 的模板骨架（HashSet / HashMap / 前缀和 + HashMap）默写一遍核心框架。
