# 📊 LeetCode #4: Median of Two Sorted Arrays

## 🎯 Problem Statement

Given two sorted arrays `nums1` and `nums2` of size `m` and `n` respectively, return **the median** of the two sorted arrays.

The overall run time complexity should be **O(log(m+n))**.

---

## 📥 Examples

### Example 1:
```
Input: nums1 = [1,3], nums2 = [2]
Output: 2.00000
Explanation: merged array = [1,2,3] and median is 2.
```

### Example 2:
```
Input: nums1 = [1,2], nums2 = [3,4]
Output: 2.50000
Explanation: merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.
```

---

## 📋 Constraints

| Constraint | Value |
|------------|-------|
| `nums1.length` | `m` |
| `nums2.length` | `n` |
| `m` range | `0 <= m <= 1000` |
| `n` range | `0 <= n <= 1000` |
| Combined length | `1 <= m + n <= 2000` |
| Element range | `-10^6 <= nums1[i], nums2[i] <= 10^6` |

---

## 💡 Solution Approach

### Binary Search Partition Method

Instead of merging the arrays (which takes O(m+n)), we use **binary search** to find the correct partition point.

#### Key Insight:
- The median divides the combined array into two equal halves
- We need to find partition points in both arrays such that:
  - All elements in left partitions ≤ All elements in right partitions

#### Visual Representation:
```
nums1:  [1, 3 | 5, 7]       ← partitionX = 2
             ↑
nums2:  [2 | 4, 6, 8]       ← partitionY = 1
           ↑

Left Partition:  {1, 3, 2}      Right Partition: {5, 7, 4, 6, 8}

Valid partition if: max(leftX, leftY) ≤ min(rightX, rightY)
                    max(3, 2) ≤ min(5, 4)
                    3 ≤ 4 ✅
```

---

## 🔄 Algorithm Steps

```
1. Ensure nums1 is the smaller array (swap if needed)
2. Binary search on nums1 to find partition point
3. Calculate corresponding partition in nums2
4. Get 4 boundary elements:
   - maxLeftX, minRightX (from nums1)
   - maxLeftY, minRightY (from nums2)
5. Check if partition is valid:
   - If maxLeftX ≤ minRightY AND maxLeftY ≤ minRightX → Found!
   - If maxLeftX > minRightY → Move partition left
   - Else → Move partition right
6. Calculate median:
   - Odd length: max(maxLeftX, maxLeftY)
   - Even length: (max(left) + min(right)) / 2
```

---

## ⏱️ Complexity Analysis

| Metric | Complexity | Explanation |
|--------|------------|-------------|
| **Time** | O(log(min(m,n))) | Binary search on smaller array |
| **Space** | O(1) | Only constant extra variables |

---

## 🌍 Real-Time Applications

### 1. 💼 Corporate Salary Analysis
**Scenario:** Two companies merge and HR needs the median salary.
```
Company A salaries: [30K, 50K, 70K, 90K]
Company B salaries: [40K, 60K, 80K]
Median salary of merged company = 60K
```

### 2. 🌡️ IoT Sensor Data Fusion
**Scenario:** Smart home with multiple temperature sensors.
```
Sensor 1 readings: [20.1°C, 21.5°C, 22.3°C]
Sensor 2 readings: [20.8°C, 21.2°C, 22.0°C, 22.5°C]
Median temperature = 21.5°C
```

### 3. 📈 Stock Market Analysis
**Scenario:** Financial analyst finding median stock price.
```
Morning prices:   [$100, $102, $105]
Afternoon prices: [$101, $103, $106, $108]
Median daily price = $103
```

### 4. 🗄️ Distributed Database Queries
**Scenario:** Finding median from sharded database results.
```
Shard A results: [10, 20, 30, 40]
Shard B results: [15, 25, 35]
Median without full merge = 25
```

### 5. ⚡ Load Balancer Performance
**Scenario:** Monitoring server response times.
```
Cluster A times: [10ms, 15ms, 20ms]
Cluster B times: [12ms, 18ms, 25ms, 30ms]
Median response time = 18ms
```

### 6. 🏥 Medical Data Analysis
**Scenario:** Combining patient test results from two labs.
```
Lab A blood pressure: [110, 115, 120]
Lab B blood pressure: [112, 118, 125, 130]
Median reading = 118
```

---

## 🧪 Test Cases

| # | nums1 | nums2 | Expected | Explanation |
|---|-------|-------|----------|-------------|
| 1 | `[1,3]` | `[2]` | `2.0` | Odd length, middle element |
| 2 | `[1,2]` | `[3,4]` | `2.5` | Even length, average of middle two |
| 3 | `[]` | `[1]` | `1.0` | One empty array |
| 4 | `[-5,-3,-1]` | `[-2,0,2,4]` | `-1.0` | Negative numbers |
| 5 | `[1,1,1]` | `[1,1,1]` | `1.0` | All same elements |
| 6 | `[1,2,3]` | `[4,5,6]` | `3.5` | Non-overlapping arrays |

---

## 🔗 Related Problems

- [LeetCode #215](https://leetcode.com/problems/kth-largest-element-in-an-array/) - Kth Largest Element in an Array
- [LeetCode #378](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/) - Kth Smallest Element in a Sorted Matrix
- [LeetCode #88](https://leetcode.com/problems/merge-sorted-array/) - Merge Sorted Array

---

## 📚 Key Takeaways

1. **Binary search** can solve problems beyond simple element finding
2. **Partition-based thinking** is powerful for median problems
3. **Always search on smaller array** for optimal time complexity
4. **Edge cases** (empty arrays, single elements) need special handling with MIN/MAX values

---

## 🏷️ Tags

`Binary Search` `Array` `Divide and Conquer` `Hard`
