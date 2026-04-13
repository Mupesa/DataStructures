
# 📊 NEXT TOPIC: **Complexity Analysis (Big-O)**

This is not just theory — we’ll use it **everywhere** from now on.

---

## 🧠 Why Complexity Analysis Matters

Two algorithms can give the **same output** but behave **very differently** as input grows.

Example:

* Linear Search → O(n)
* Binary Search → O(log n)

Same task, **very different performance**.

---

## 🔹 Step 1: What Is Time Complexity?

Time complexity measures **how runtime grows** as input size `n` increases.

We ignore:

* CPU speed
* Programming language
* Constants

We only care about **growth rate**.

---

## 🔹 Step 2: Common Time Complexities (You MUST know these)

| Big-O          | Name         | Example              |
| -------------- | ------------ | -------------------- |
| **O(1)**       | Constant     | Access array element |
| **O(log n)**   | Logarithmic  | Binary Search        |
| **O(n)**       | Linear       | Linear Search        |
| **O(n log n)** | Linearithmic | Merge Sort           |
| **O(n²)**      | Quadratic    | Nested loops         |
| **O(2ⁿ)**      | Exponential  | Recursive subsets    |

---

## 🔹 Step 3: How to Calculate Big-O (Rules)

### Rule 1: Drop constants

```java
O(2n + 5) → O(n)
```

### Rule 2: Drop lower-order terms

```java
O(n² + n) → O(n²)
```

---

## 🔹 Step 4: Let’s Analyze Code Together

### Example 1

```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}
```

👉 Runs `n` times
✅ **O(n)**

---

### Example 2

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + j);
    }
}
```

👉 Runs `n × n` times
✅ **O(n²)**

---

### Example 3 (Binary Search)

```java
while (low <= high) {
    mid = ...
}
```

👉 Halves the input each time
✅ **O(log n)**

---

## 🔹 Step 5: Space Complexity

Measures **extra memory used**, not input size.

Example:

* Binary Search → O(1)
* Recursive Binary Search → O(log n) (call stack)

---

## ✋ Your Turn (Very Important)

Tell me the **time complexity** of this code:

```java
for (int i = 0; i < n; i++) {
    for (int j = i; j < n; j++) {
        System.out.println(i + j);
    }
}
```