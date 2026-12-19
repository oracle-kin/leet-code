# Java 语法速查

> 刷题时容易忘、但高频用到的 Java 写法。只记「怎么写」，不展开原理。

## 字符串与字符

```java
String s = "abc";
s.length();                 // 长度（注意不是 s.length）
s.charAt(i);                // 取第 i 个字符
s.toCharArray();            // 转 char[]
s.indexOf('a');             // 首次出现下标，没有返回 -1
s.indexOf("ab");            // 子串也可以
s.substring(l, r);          // [l, r)，左闭右开
s.contains("ab");           // 是否包含
s.startsWith("a");  s.endsWith("c");
s.trim();                   // 去首尾空白（LeetCode 输入里不常用）
s.toLowerCase(); s.toUpperCase();
s.isEmpty();                // 判空，等价 s.length() == 0
```

### 字符串内字符排序（最常忘）

```java
// 升序
char[] chars = s.toCharArray();
Arrays.sort(chars);
String sorted = new String(chars);

// 降序：char 是基本类型，不能直接 Collections.reverseOrder()
Character[] boxed = new Character[s.length()];
for (int i = 0; i < s.length(); i++) boxed[i] = s.charAt(i);
Arrays.sort(boxed, Collections.reverseOrder());
// 或者先升序再反转
StringBuilder sb = new StringBuilder(new String(chars)).reverse();
```

> 异位词题（242 / 49）里排序只是方案之一；字符集固定时，长度 26 的计数数组更快。

### char 与 int 互转

```java
char c = 'a';
int idx = c - 'a';          // 小写字母下标 0~25；大写用 c - 'A'
char ch = (char) (idx + 'a');  // 下标转回字符
int digit = c - '0';        // 数字字符转数字
Character.isLetter(c); Character.isDigit(c);
Character.isLetterOrDigit(c); Character.toLowerCase(c);
```

## 数组

```java
int[] a = new int[n];             // 默认全 0
int[] a = new int[]{1, 2, 3};
int[][] m = new int[rows][cols];  // 默认全 0
int[][] m = {{1, 2}, {3, 4}};
a.length;                         // 数组是 length（无括号）
Arrays.toString(a);               // 一维数组打印
Arrays.deepToString(m);           // 二维数组打印
Arrays.sort(a);                   // 升序，原地
Arrays.fill(a, -1);               // 全部填 -1
Arrays.copyOf(a, a.length);       // 浅拷贝
int[] b = a.clone();              // 浅拷贝
a = Arrays.copyOf(a, a.length + 1); // 「扩容」只能新建数组
```

### 排序

```java
// 基本类型只能升序：Arrays.sort(a)
// 降序 / 自定义：必须用包装类
Integer[] boxed = {3, 1, 2};
Arrays.sort(boxed, (x, y) -> y - x);              // 降序
Arrays.sort(boxed, Collections.reverseOrder());   // 降序

// 二维数组：按第一列升序，第一列相同按第二列升序
int[][] pairs = {{2, 1}, {1, 3}, {1, 2}};
Arrays.sort(pairs, (p, q) -> p[0] != q[0] ? p[0] - q[0] : p[1] - q[1]);

// 防止减法溢出：用 Integer.compare(x, y)
Arrays.sort(boxed, (x, y) -> Integer.compare(x, y));
```

## List

```java
List<Integer> list = new ArrayList<>();
list.add(1);
list.add(0, 1);         // 头部插入，O(n)
list.get(i);
list.remove(i);         // 按下标删，注意与 remove(Object) 重载
list.remove(Integer.valueOf(1));  // 按值删
list.contains(1);
list.isEmpty();
list.size();
Collections.sort(list);                // 升序
list.sort((x, y) -> y - x);            // 降序
Collections.reverse(list);
// 注意：List<Integer> 调 List.of(1,2,3) 创建后不可修改
```

## Map / Set

```java
Map<Integer, Integer> map = new HashMap<>();
map.put(k, v);
map.get(k);                         // 不存在返回 null
map.getOrDefault(k, 0);             // 高频
map.containsKey(k);
map.remove(k);
map.size();
map.isEmpty();
map.merge(k, 1, Integer::sum);      // 累加计数：等价于“存在则加 1，不存在则放 1”
map.computeIfAbsent(k, key -> new ArrayList<>()).add(x);
for (Map.Entry<Integer, Integer> e : map.entrySet()) {
    e.getKey(); e.getValue();
}
for (int k : map.keySet()) { ... }

Set<Integer> set = new HashSet<>();
set.add(x);
set.contains(x);
set.remove(x);
set.addAll(list);                   // 也常用 set.size() 与 list 去重
```

### computeIfAbsent（分组高频）

```java
// 语义：key 不存在(或值为 null)时，用 lambda 算出 value 放进 map 并返回；已存在则直接返回旧 value
map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
// 等价于：
List<String> list = map.get(key);
if (list == null) { list = new ArrayList<>(); map.put(key, list); }
list.add(s);
```

- `k -> new ArrayList<>()` 是 `Function<K, V>`：`k` 就是传进来的 key（用不上也得占位），`<>` 由 Map 的值类型自动推断。
- 末尾 `.add(s)` 是链式调用：`computeIfAbsent` 返回的就是那个 List，`add` 的 boolean 返回值丢弃即可。
- 变体：`map.computeIfAbsent(k, x -> new HashSet<>()).add(x);`；计数用 `map.merge(k, 1, Integer::sum);`。
- 坑：lambda 里不要改 map 本身；lambda 返回 null 时不会存入。

> 非基本类型 key 一定用 `equals`/`hashCode` 而不是引用；数组不能直接当 key（要用 `Arrays.toString` 或 `List<Integer>`）。

## 栈 / 队列 / 堆

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(x); stack.pop(); stack.peek(); stack.isEmpty();
Deque<Integer> queue = new ArrayDeque<>();
queue.offer(x); queue.poll(); queue.peek();
Deque<Integer> dq = new LinkedList<>();
dq.addFirst(x); dq.addLast(x); dq.pollFirst(); dq.pollLast();

PriorityQueue<Integer> minHeap = new PriorityQueue<>();
PriorityQueue<Integer> maxHeap = new PriorityQueue<>((x, y) -> y - x);
heap.offer(x); heap.poll(); heap.peek();
```

## StringBuilder

```java
StringBuilder sb = new StringBuilder();
sb.append(x);
sb.reverse();
sb.toString();
new StringBuilder(s).reverse().toString();  // 反转字符串
```

## 常用转换

```java
String.valueOf(x);              // int -> String
Integer.parseInt("123");        // String -> int
String.join(",", list);         // 拼接
Arrays.asList(1, 2, 3);         // 固定长度 List，可 set 不可 add/remove
List.of(1, 2, 3);               // 不可变（Java 9+）
new StringBuilder(s).reverse().toString();
```

## 高频小坑

- `int[]` 打印用 `Arrays.toString`，直接 `println` 是地址。
- `Integer` 比较用 `equals`，`==` 只在 -128~127 命中缓存。
- 二维数组长度：行数 `m.length`，列数 `m[0].length`。
- 字符串拼接在循环里用 `StringBuilder`，不要用 `+`。
- 负数 `%` 结果可能是负的（如 `-1 % 3 == -1`）；取模索引用 `(i % n + n) % n`。
- `Math.abs(Integer.MIN_VALUE)` 溢出；排序比较器用 `Integer.compare`。
