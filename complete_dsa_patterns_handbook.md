# Complete DSA Patterns Handbook

## Low-level steps, recognition rules, and pseudocode (Java-oriented)

> **Purpose:** A pattern-first interview reference. Each entry explains
> when to use it, the steps to follow, and language-neutral pseudocode
> that maps cleanly to Java.
>
> **Notation:** `n` = number of elements, `m` = second dimension/string
> length, `V` = vertices, `E` = edges. `INF` means a suitably large
> value. Pseudocode uses zero-based indexing.

------------------------------------------------------------------------

# How to use this handbook

For every problem, follow these steps:

1.  **Identify the input shape:** array, string, linked list, tree,
    graph, grid, intervals, or stream.
2.  **Identify the operation:** find, count, optimize, construct,
    traverse, or maintain.
3.  **Look for constraints:** sorted input, contiguous range,
    duplicates, negative values, in-place requirement, streaming input,
    or weighted edges.
4.  **Choose a pattern** based on the invariant, not the problem title.
5.  **State the invariant** before coding. Examples: "the window
    contains no duplicate characters" or "everything before `left` is
    in its final partition."
6.  **Write the simplest correct version**, then optimize.
7.  **Test boundaries:** empty input, one element, duplicates, all
    equal, negative values, overflow, and no solution.
8.  **Give complexity:** time and auxiliary space.

## Complexity reminders

-   One pass: usually `O(n)`.
-   Sorting: usually `O(n log n)`.
-   Binary search: `O(log n)`.
-   Nested independent loops: often `O(nÂ²)`.
-   BFS/DFS with adjacency lists: `O(V + E)`.
-   A DP table's time is generally the number of states multiplied by
    transitions per state.

------------------------------------------------------------------------

# 1. Arrays and Strings

## 1.1 Two Pointers

Use two indices to reduce repeated work. The array is often sorted, or
the task has a useful left/right boundary invariant.

### A. Opposite Ends

**Typical problems:** pair sum in a sorted array, reverse array/string,
palindrome check, container with most water, three-sum after sorting.

**Steps**

1. Set `left = 0`, `right = n - 1`.
2. Evaluate the pair or boundary condition.
3. If the current pair is too small, move `left` right.
4. If too large, move `right` left.
5. If a match is found, record it and move one or both pointers as
   required.
6. Stop when pointers cross.

**Pseudocode --- pair sum in sorted array**

``` text
function twoSumSorted(a, target):
    left = 0
    right = length(a) - 1

    while left < right:
        sum = a[left] + a[right]

        if sum == target:
            return (left, right)
        else if sum < target:
            left = left + 1
        else:
            right = right - 1

    return NOT_FOUND
```

**Pseudocode --- reverse an array**

``` text
function reverse(a):
    left = 0
    right = length(a) - 1

    while left < right:
        swap(a[left], a[right])
        left = left + 1
        right = right - 1

    return a
```

**Pseudocode --- palindrome check**

``` text
function isPalindrome(s):
    left = 0
    right = length(s) - 1

    while left < right:
        if s[left] != s[right]:
            return false
        left = left + 1
        right = right - 1

    return true
```

**Pseudocode --- container with most water**

``` text
function maxArea(height):
    left = 0
    right = length(height) - 1
    best = 0

    while left < right:
        width = right - left
        area = width * min(height[left], height[right])
        best = max(best, area)

        if height[left] < height[right]:
            left = left + 1
        else:
            right = right - 1

    return best
```

**Pseudocode --- three sum**

``` text
function threeSum(a):
    sort(a)
    result = []

    for i from 0 to length(a) - 3:
        if i > 0 and a[i] == a[i - 1]:
            continue

        left = i + 1
        right = length(a) - 1

        while left < right:
            sum = a[i] + a[left] + a[right]

            if sum == 0:
                append [a[i], a[left], a[right]] to result
                left = left + 1
                right = right - 1

                while left < right and a[left] == a[left - 1]:
                    left = left + 1
                while left < right and a[right] == a[right + 1]:
                    right = right - 1

            else if sum < 0:
                left = left + 1
            else:
                right = right - 1

    return result
```

**Complexity:** pair sum/reverse/palindrome `O(n)`; container `O(n)`;
three-sum `O(nÂ²)` after sorting.

### B. Same Direction (Read/Write or Slow/Fast)

**Typical problems:** remove duplicates in sorted array, remove a value,
move zeroes, compact valid elements, partition by a predicate.

**Invariant:** the region before the write pointer contains the
processed, retained elements.

**Steps**

1. Initialize a read pointer to scan every element.
2. Initialize a write pointer to the next output position.
3. For each read element, decide whether it should be retained.
4. If retained, copy/swap it to the write position.
5. Advance the write pointer only when an output element is written.
6. Return the logical output length or modified array.

**Pseudocode --- remove duplicates from sorted array**

``` text
function removeDuplicates(a):
    if length(a) == 0:
        return 0

    write = 1

    for read from 1 to length(a) - 1:
        if a[read] != a[write - 1]:
            a[write] = a[read]
            write = write + 1

    return write
```

**Pseudocode --- remove all occurrences of a value**

``` text
function removeValue(a, target):
    write = 0

    for read from 0 to length(a) - 1:
        if a[read] != target:
            a[write] = a[read]
            write = write + 1

    return write
```

**Pseudocode --- move zeroes to the end (stable)**

``` text
function moveZeroes(a):
    write = 0

    for read from 0 to length(a) - 1:
        if a[read] != 0:
            swap(a[write], a[read])
            write = write + 1

    return a
```

**Pseudocode --- stable partition by predicate**

``` text
function stablePartition(a, predicate):
    output = new array
    for each x in a:
        if predicate(x):
            append x to output
    for each x in a:
        if not predicate(x):
            append x to output
    return output
```

**Complexity:** usually `O(n)` time and `O(1)` extra space for in-place
variants.

### C. Dutch National Flag / Three-Way Partition

**Typical problems:** sort 0s, 1s, 2s; partition around a pivot; group
low, middle, high values.

**Invariant**

-   `[0, low)` belongs to low group.
-   `[low, mid)` belongs to middle group.
-   `[mid, high]` is unclassified.
-   `(high, n)` belongs to high group.

**Steps**

1. Set `low = 0`, `mid = 0`, `high = n - 1`.
2. If `a[mid]` is low, swap with `a[low]`; increment both.
3. If middle, increment `mid`.
4. If high, swap with `a[high]`; decrement `high` but do not increment
   `mid`, because the incoming value is unclassified.
5. Stop when `mid > high`.

``` text
function dutchFlag(a):
    low = 0
    mid = 0
    high = length(a) - 1

    while mid <= high:
        if a[mid] == 0:
            swap(a[low], a[mid])
            low = low + 1
            mid = mid + 1
        else if a[mid] == 1:
            mid = mid + 1
        else:
            swap(a[mid], a[high])
            high = high - 1

    return a
```

**Complexity:** `O(n)` time, `O(1)` extra space.

------------------------------------------------------------------------

## 1.2 Sliding Window

Use when the question concerns a **contiguous** subarray or substring.
The window is `[left, right]`.

### A. Fixed-Size Window

**Typical problems:** maximum/minimum sum of size `k`, average of each
size-`k` window, count of a condition in each window.

**Steps**

1. Build the first window of size `k`.
2. Compute its metric.
3. Move right by one: add the entering item.
4. Remove the leaving item at `right - k`.
5. Update the answer.
6. Handle `k <= 0` and `k > n`.

``` text
function maxSumFixedWindow(a, k):
    if k <= 0 or k > length(a):
        return INVALID

    windowSum = 0
    for i from 0 to k - 1:
        windowSum = windowSum + a[i]

    best = windowSum

    for right from k to length(a) - 1:
        windowSum = windowSum + a[right]
        windowSum = windowSum - a[right - k]
        best = max(best, windowSum)

    return best
```

### B. Variable-Size Window

**Typical problems:** smallest subarray with sum at least target
(positive values), longest substring without repeating characters,
longest window satisfying a constraint.

**Steps**

1. Move `right` to include a new element.
2. Update window state (sum, counts, distinct count).
3. While the window violates the condition, move `left` and remove
   outgoing state.
4. Once valid, update the best answer.
5. Be careful: sum-based shrinking is not generally valid with negative
   numbers.

**Pseudocode --- smallest subarray length with sum at least target
(positive values)**

``` text
function minLengthAtLeastTarget(a, target):
    left = 0
    sum = 0
    best = INFINITY

    for right from 0 to length(a) - 1:
        sum = sum + a[right]

        while sum >= target:
            best = min(best, right - left + 1)
            sum = sum - a[left]
            left = left + 1

    if best == INFINITY:
        return 0
    return best
```

**Pseudocode --- longest substring without repeating characters**

``` text
function longestUniqueSubstring(s):
    lastSeen = empty map
    left = 0
    best = 0

    for right from 0 to length(s) - 1:
        ch = s[right]

        if ch exists in lastSeen:
            left = max(left, lastSeen[ch] + 1)

        lastSeen[ch] = right
        best = max(best, right - left + 1)

    return best
```

### C. Frequency-Map Window

**Typical problems:** permutation in string, anagram windows, at most
`k` distinct characters, character replacement.

**Steps**

1. Maintain counts for the current window.
2. Add the incoming character.
3. If the constraint is broken, remove characters from the left until
   valid.
4. Compare current counts or update the best length.
5. Avoid comparing full maps on every iteration if a maintained match
   counter can do it.

**Pseudocode --- find all anagram start positions**

``` text
function findAnagrams(s, p):
    need = frequencyMap(p)
    have = empty map
    result = []
    left = 0

    for right from 0 to length(s) - 1:
        have[s[right]] += 1

        if right - left + 1 > length(p):
            have[s[left]] -= 1
            if have[s[left]] == 0:
                remove s[left] from have
            left = left + 1

        if right - left + 1 == length(p) and have == need:
            append left to result

    return result
```

**Pseudocode --- longest substring with at most K distinct characters**

``` text
function longestAtMostKDistinct(s, k):
    if k < 0:
        return 0

    count = empty map
    left = 0
    best = 0

    for right from 0 to length(s) - 1:
        count[s[right]] += 1

        while size(count) > k:
            count[s[left]] -= 1
            if count[s[left]] == 0:
                remove s[left] from count
            left = left + 1

        best = max(best, right - left + 1)

    return best
```

**Important:** Standard variable windows often rely on monotonicity. For
arrays with negative values, use prefix sums + a monotonic deque or
another appropriate technique instead of blindly shrinking.

------------------------------------------------------------------------

## 1.3 Prefix Sum and Suffix Sum

### A. Prefix Sum

**Use:** repeated range-sum queries, subarray sums, cumulative totals.

**Steps**

1. Create `prefix` of length `n + 1`.
2. Set `prefix[0] = 0`.
3. Set `prefix[i + 1] = prefix[i] + a[i]`.
4. Range sum `[l, r]` is `prefix[r + 1] - prefix[l]`.

``` text
function buildPrefix(a):
    prefix = array(length(a) + 1)
    prefix[0] = 0

    for i from 0 to length(a) - 1:
        prefix[i + 1] = prefix[i] + a[i]

    return prefix

function rangeSum(prefix, left, right):
    return prefix[right + 1] - prefix[left]
```

### B. Suffix Sum

**Use:** right-side totals, suffix contribution, pivot-index problems.

``` text
function buildSuffix(a):
    suffix = array(length(a) + 1)
    suffix[length(a)] = 0

    for i from length(a) - 1 down to 0:
        suffix[i] = suffix[i + 1] + a[i]

    return suffix
```

### C. Prefix Sum + HashMap

**Typical problems:** count subarrays with sum `k`, longest subarray
with sum `k` (works with negative values), equal 0/1 counts after
mapping.

**Key equation:** if `prefixNow - oldPrefix = k`, then
`oldPrefix = prefixNow - k`.

**Pseudocode --- count subarrays with sum K**

``` text
function countSubarraysSumK(a, k):
    frequency = map with frequency[0] = 1
    prefix = 0
    answer = 0

    for x in a:
        prefix = prefix + x
        answer = answer + frequency[prefix - k]
        frequency[prefix] += 1

    return answer
```

**Pseudocode --- longest subarray with sum K**

``` text
function longestSubarraySumK(a, k):
    firstIndex = map
    firstIndex[0] = -1
    prefix = 0
    best = 0

    for i from 0 to length(a) - 1:
        prefix = prefix + a[i]
        if prefix - k exists in firstIndex:
            best = max(best, i - firstIndex[prefix - k])

        if prefix not in firstIndex:
            firstIndex[prefix] = i

    return best
```

### D. 2D Prefix Sum

**Use:** repeated rectangle-sum queries in a matrix.

``` text
function build2DPrefix(matrix):
    rows = number of rows
    cols = number of columns
    p = zero matrix(rows + 1, cols + 1)

    for r from 0 to rows - 1:
        for c from 0 to cols - 1:
            p[r + 1][c + 1] =
                matrix[r][c] + p[r][c + 1] + p[r + 1][c] - p[r][c]

    return p

function rectangleSum(p, r1, c1, r2, c2):
    return p[r2 + 1][c2 + 1] - p[r1][c2 + 1]
           - p[r2 + 1][c1] + p[r1][c1]
```

------------------------------------------------------------------------

## 1.4 Difference Array

**Use:** many range updates, where each operation adds a value to
`[l, r]`.

**Steps**

1. Create `diff` length `n + 1`, initially zero.
2. For update `(l, r, x)`, add `x` at `diff[l]`.
3. Subtract `x` at `diff[r + 1]` if in range.
4. Prefix-scan `diff` to recover final values.

``` text
function applyRangeUpdates(n, updates):
    diff = zero array(n + 1)

    for each (left, right, value) in updates:
        diff[left] += value
        if right + 1 < n:
            diff[right + 1] -= value

    result = array(n)
    running = 0

    for i from 0 to n - 1:
        running += diff[i]
        result[i] = running

    return result
```

**2D difference array outline**

``` text
for each rectangle update (r1, c1, r2, c2, x):
    d[r1][c1] += x
    d[r2 + 1][c1] -= x
    d[r1][c2 + 1] -= x
    d[r2 + 1][c2 + 1] += x

take 2D prefix sums over d to obtain the updated matrix
```

------------------------------------------------------------------------

## 1.5 Kadane's Algorithm

### A. Maximum Subarray Sum

**Idea:** at each index, either extend the previous subarray or start
fresh.

``` text
function maxSubarray(a):
    current = a[0]
    best = a[0]

    for i from 1 to length(a) - 1:
        current = max(a[i], current + a[i])
        best = max(best, current)

    return best
```

### B. Circular Maximum Subarray

**Idea:** answer is maximum of ordinary maximum subarray and total sum
minus minimum subarray. Handle all-negative input separately.

``` text
function maxCircularSubarray(a):
    total = 0
    maxEnding = a[0]
    maxBest = a[0]
    minEnding = a[0]
    minBest = a[0]

    for i from 0 to length(a) - 1:
        total += a[i]
        if i > 0:
            maxEnding = max(a[i], maxEnding + a[i])
            maxBest = max(maxBest, maxEnding)
            minEnding = min(a[i], minEnding + a[i])
            minBest = min(minBest, minEnding)

    if maxBest < 0:
        return maxBest
    return max(maxBest, total - minBest)
```

### C. Maximum Product Subarray

**Why track two values:** a negative value can turn the smallest product
into the largest.

``` text
function maxProductSubarray(a):
    maxEnding = a[0]
    minEnding = a[0]
    best = a[0]

    for i from 1 to length(a) - 1:
        x = a[i]
        if x < 0:
            swap(maxEnding, minEnding)

        maxEnding = max(x, maxEnding * x)
        minEnding = min(x, minEnding * x)
        best = max(best, maxEnding)

    return best
```

------------------------------------------------------------------------

## 1.6 Cyclic Sort / Index Placement

**Use:** values are in a known bounded range such as `1..n` or `0..n-1`;
place each value at its target index.

**Steps**

1. At index `i`, calculate target index for `a[i]`.
2. If current value is already in the correct place, increment `i`.
3. Otherwise swap it into its target position.
4. Do not increment `i` after a swap; inspect the new value.
5. Guard duplicates to avoid infinite loops.

``` text
function cyclicSort1ToN(a):
    i = 0
    while i < length(a):
        correct = a[i] - 1
        if a[i] >= 1 and a[i] <= length(a) and a[i] != a[correct]:
            swap(a[i], a[correct])
        else:
            i = i + 1
    return a
```

**Missing number (`0..n`)**

``` text
function missingNumber(a):
    i = 0
    while i < length(a):
        correct = a[i]
        if a[i] < length(a) and a[i] != a[correct]:
            swap(a[i], a[correct])
        else:
            i += 1

    for i from 0 to length(a) - 1:
        if a[i] != i:
            return i
    return length(a)
```

**Find duplicates:** after placement, values whose current index does
not match their target indicate duplicate/missing placement. For inputs
where duplicates exist, use a duplicate-safe condition and report values
without looping forever.

------------------------------------------------------------------------

## 1.7 Merge Intervals

**Typical problems:** merge overlaps, insert interval, interval
intersection, meeting rooms.

**Common steps**

1. Sort intervals by start.
2. Keep a current merged interval.
3. If next start is at or before current end, extend current end.
4. Otherwise emit current and start a new one.
5. Emit the final interval.

**Merge overlapping intervals**

``` text
function mergeIntervals(intervals):
    if intervals is empty:
        return []

    sort intervals by start ascending
    result = []
    current = copy(intervals[0])

    for i from 1 to length(intervals) - 1:
        next = intervals[i]

        if next.start <= current.end:
            current.end = max(current.end, next.end)
        else:
            append current to result
            current = copy(next)

    append current to result
    return result
```

**Insert interval**

``` text
function insertInterval(intervals, newInterval):
    result = []
    i = 0

    while i < length(intervals) and intervals[i].end < newInterval.start:
        append intervals[i] to result
        i += 1

    while i < length(intervals) and intervals[i].start <= newInterval.end:
        newInterval.start = min(newInterval.start, intervals[i].start)
        newInterval.end = max(newInterval.end, intervals[i].end)
        i += 1

    append newInterval to result

    while i < length(intervals):
        append intervals[i] to result
        i += 1

    return result
```

**Meeting rooms --- minimum rooms**

``` text
function minMeetingRooms(intervals):
    sort intervals by start
    minHeap = empty min-heap of end times
    best = 0

    for interval in intervals:
        while minHeap not empty and minHeap.min <= interval.start:
            heapPop(minHeap)

        heapPush(minHeap, interval.end)
        best = max(best, size(minHeap))

    return best
```

**Interval intersection**

``` text
function intersect(A, B):
    i = 0
    j = 0
    result = []

    while i < length(A) and j < length(B):
        start = max(A[i].start, B[j].start)
        end = min(A[i].end, B[j].end)

        if start <= end:
            append [start, end] to result

        if A[i].end < B[j].end:
            i += 1
        else:
            j += 1

    return result
```

------------------------------------------------------------------------

## 1.8 Monotonic Stack

A stack whose values or indices remain increasing or decreasing. Each
index is pushed and popped at most once.

### A. Next Greater Element

``` text
function nextGreater(a):
    answer = array(length(a), default = -1)
    stack = empty stack of indices

    for i from 0 to length(a) - 1:
        while stack not empty and a[i] > a[stack.top]:
            j = stack.pop()
            answer[j] = a[i]

        stack.push(i)

    return answer
```

### B. Next Smaller Element

``` text
function nextSmaller(a):
    answer = array(length(a), default = -1)
    stack = empty stack of indices

    for i from 0 to length(a) - 1:
        while stack not empty and a[i] < a[stack.top]:
            j = stack.pop()
            answer[j] = a[i]
        stack.push(i)

    return answer
```

### C. Previous Greater / Previous Smaller

Scan left-to-right. Before answering for `i`, pop stack entries that
fail the required relation. The top then represents the nearest valid
previous index.

``` text
function previousSmaller(a):
    answer = array(length(a), default = -1)
    stack = empty stack of indices

    for i from 0 to length(a) - 1:
        while stack not empty and a[stack.top] >= a[i]:
            stack.pop()

        if stack not empty:
            answer[i] = a[stack.top]

        stack.push(i)

    return answer
```

### D. Largest Rectangle in Histogram

``` text
function largestRectangle(h):
    stack = empty stack of indices
    best = 0

    for i from 0 to length(h):   // sentinel height 0 at end
        current = 0 if i == length(h) else h[i]

        while stack not empty and h[stack.top] > current:
            height = h[stack.pop()]
            leftSmaller = -1 if stack empty else stack.top
            width = i - leftSmaller - 1
            best = max(best, height * width)

        stack.push(i)

    return best
```

------------------------------------------------------------------------

## 1.9 Monotonic Queue

**Use:** sliding-window maximum/minimum in linear time.

**Steps**

1. Store indices in a deque.
2. Remove indices that have left the window.
3. Remove dominated values from the back.
4. Add the current index.
5. Once the first full window exists, the front is the answer.

``` text
function slidingWindowMaximum(a, k):
    deque = empty deque of indices
    result = []

    for i from 0 to length(a) - 1:
        while deque not empty and deque.front <= i - k:
            popFront(deque)

        while deque not empty and a[deque.back] <= a[i]:
            popBack(deque)

        pushBack(deque, i)

        if i >= k - 1:
            append a[deque.front] to result

    return result
```

For minimum, reverse the comparison in the back-pop condition.

------------------------------------------------------------------------

## 1.10 String Matching

### A. KMP

**Use:** find a pattern in text in `O(n + m)` by reusing matched-prefix
information.

**Steps**

1. Build the LPS array (longest proper prefix that is also suffix).
2. Compare text and pattern.
3. On match, advance both.
4. On mismatch with `j > 0`, set `j = lps[j - 1]`; do not move text
   index.
5. On mismatch with `j = 0`, advance text index.

``` text
function buildLPS(pattern):
    lps = zero array(length(pattern))
    lengthMatched = 0
    i = 1

    while i < length(pattern):
        if pattern[i] == pattern[lengthMatched]:
            lengthMatched += 1
            lps[i] = lengthMatched
            i += 1
        else if lengthMatched > 0:
            lengthMatched = lps[lengthMatched - 1]
        else:
            lps[i] = 0
            i += 1

    return lps

function kmpSearch(text, pattern):
    if pattern is empty:
        return 0

    lps = buildLPS(pattern)
    i = 0
    j = 0

    while i < length(text):
        if text[i] == pattern[j]:
            i += 1
            j += 1

            if j == length(pattern):
                return i - j
        else if j > 0:
            j = lps[j - 1]
        else:
            i += 1

    return -1
```

### B. Rabin--Karp

**Use:** rolling hash for substring matching; verify characters after
hash equality to avoid collision errors.

``` text
function rabinKarp(text, pattern):
    n = length(text)
    m = length(pattern)
    if m > n:
        return []

    base = chosenBase
    mod = largePrime
    patternHash = 0
    windowHash = 0
    highestPower = base^(m - 1) mod mod
    result = []

    for i from 0 to m - 1:
        patternHash = (patternHash * base + code(pattern[i])) mod mod
        windowHash = (windowHash * base + code(text[i])) mod mod

    for start from 0 to n - m:
        if patternHash == windowHash and text[start..start+m) == pattern:
            append start to result

        if start < n - m:
            windowHash = (windowHash - code(text[start]) * highestPower) mod mod
            windowHash = (windowHash * base + code(text[start + m])) mod mod
            normalize windowHash to nonnegative

    return result
```

### C. Z Algorithm

**Use:** `Z[i]` is the length of the longest substring starting at `i`
that matches the string prefix.

``` text
function zFunction(s):
    z = zero array(length(s))
    left = 0
    right = 0

    for i from 1 to length(s) - 1:
        if i <= right:
            z[i] = min(right - i + 1, z[i - left])

        while i + z[i] < length(s) and s[z[i]] == s[i + z[i]]:
            z[i] += 1

        if i + z[i] - 1 > right:
            left = i
            right = i + z[i] - 1

    return z
```

### D. Boyer--Moore (bad-character outline)

``` text
function boyerMooreSearch(text, pattern):
    build lastOccurrence map for pattern characters
    shift = 0

    while shift <= length(text) - length(pattern):
        j = length(pattern) - 1

        while j >= 0 and pattern[j] == text[shift + j]:
            j -= 1

        if j < 0:
            report shift
            shift += safeMatchShift
        else:
            bad = text[shift + j]
            shift += max(1, j - lastOccurrence.get(bad, -1))
```

------------------------------------------------------------------------

# 2. Searching Patterns

## 2.1 Standard Binary Search

**Precondition:** sorted search space and a monotonic decision.

``` text
function binarySearch(a, target):
    left = 0
    right = length(a) - 1

    while left <= right:
        mid = left + (right - left) / 2

        if a[mid] == target:
            return mid
        else if a[mid] < target:
            left = mid + 1
        else:
            right = mid - 1

    return -1
```

## 2.2 Lower Bound and Upper Bound

``` text
function lowerBound(a, target):
    left = 0
    right = length(a)   // half-open [left, right)

    while left < right:
        mid = left + (right - left) / 2
        if a[mid] < target:
            left = mid + 1
        else:
            right = mid

    return left   // first index with a[i] >= target
```

``` text
function upperBound(a, target):
    left = 0
    right = length(a)

    while left < right:
        mid = left + (right - left) / 2
        if a[mid] <= target:
            left = mid + 1
        else:
            right = mid

    return left   // first index with a[i] > target
```

**First/last occurrence:** first = `lowerBound(target)`; last =
`upperBound(target) - 1`, after checking the target exists.

## 2.3 Binary Search on Answer

**Use:** minimize/maximize a numeric answer where feasibility is
monotonic.

**Steps**

1. Define `feasible(x)` precisely.
2. Establish low/high bounds.
3. Verify feasibility changes in one direction.
4. Binary-search the first true (minimize) or last true (maximize).
5. Make the feasibility test correct before optimizing it.

``` text
function minimumFeasible(low, high):
    while low < high:
        mid = low + (high - low) / 2

        if feasible(mid):
            high = mid
        else:
            low = mid + 1

    return low
```

**Example --- minimum capacity to ship within D days**

``` text
function feasibleCapacity(weights, days, capacity):
    usedDays = 1
    load = 0

    for w in weights:
        if load + w > capacity:
            usedDays += 1
            load = 0
        load += w

    return usedDays <= days

function shipCapacity(weights, days):
    low = max(weights)
    high = sum(weights)

    while low < high:
        mid = low + (high - low) / 2
        if feasibleCapacity(weights, days, mid):
            high = mid
        else:
            low = mid + 1

    return low
```

## 2.4 Rotated Sorted Array Search

``` text
function searchRotated(a, target):
    left = 0
    right = length(a) - 1

    while left <= right:
        mid = left + (right - left) / 2

        if a[mid] == target:
            return mid

        if a[left] <= a[mid]:  // left half sorted
            if a[left] <= target and target < a[mid]:
                right = mid - 1
            else:
                left = mid + 1
        else:                  // right half sorted
            if a[mid] < target and target <= a[right]:
                left = mid + 1
            else:
                right = mid - 1

    return -1
```

**With duplicates:** if `a[left] == a[mid] == a[right]`, shrink both
ends; worst case can degrade to `O(n)`.

## 2.5 Search in a 2D Matrix

**Matrix globally sorted as a flattened array**

``` text
function searchMatrix(matrix, target):
    rows = rowCount(matrix)
    cols = colCount(matrix)
    left = 0
    right = rows * cols - 1

    while left <= right:
        mid = left + (right - left) / 2
        value = matrix[mid / cols][mid % cols]

        if value == target: return true
        if value < target: left = mid + 1
        else: right = mid - 1

    return false
```

**Rows and columns independently sorted**

``` text
function searchSortedRowsColumns(matrix, target):
    r = 0
    c = colCount(matrix) - 1

    while r < rowCount(matrix) and c >= 0:
        if matrix[r][c] == target: return true
        if matrix[r][c] > target: c -= 1
        else: r += 1

    return false
```

## 2.6 Ternary Search

**Use:** unimodal function (one peak or one valley); not a replacement
for binary search on ordinary sorted arrays.

``` text
function ternaryMaximize(left, right):
    while right - left > precision:
        m1 = left + (right - left) / 3
        m2 = right - (right - left) / 3

        if f(m1) < f(m2):
            left = m1
        else:
            right = m2

    return (left + right) / 2
```

## 2.7 Exponential Search

**Use:** sorted array with unknown/unbounded upper bound, or to bracket
a target.

``` text
function exponentialSearch(a, target):
    if length(a) == 0: return -1
    if a[0] == target: return 0

    bound = 1
    while bound < length(a) and a[bound] < target:
        bound = bound * 2

    return binarySearchRange(a, target, bound / 2,
                             min(bound, length(a) - 1))
```

## 2.8 Quick Select

**Use:** kth smallest/largest without fully sorting.

``` text
function quickSelect(a, kIndex):
    left = 0
    right = length(a) - 1

    while true:
        pivotIndex = partition(a, left, right)

        if pivotIndex == kIndex:
            return a[pivotIndex]
        else if pivotIndex < kIndex:
            left = pivotIndex + 1
        else:
            right = pivotIndex - 1
```

Expected `O(n)`; worst-case `O(nÂ²)`. Randomized pivot reduces bad-case
likelihood.

------------------------------------------------------------------------

# 3. Linked List Patterns

## 3.1 Fast and Slow Pointers

### A. Cycle Detection (Floyd)

``` text
function hasCycle(head):
    slow = head
    fast = head

    while fast != null and fast.next != null:
        slow = slow.next
        fast = fast.next.next
        if slow == fast:
            return true

    return false
```

### B. Find Middle

``` text
function middleNode(head):
    slow = head
    fast = head

    while fast != null and fast.next != null:
        slow = slow.next
        fast = fast.next.next

    return slow
```

### C. Cycle Entry

``` text
function cycleEntry(head):
    slow = head
    fast = head

    while fast != null and fast.next != null:
        slow = slow.next
        fast = fast.next.next
        if slow == fast:
            pointer = head
            while pointer != slow:
                pointer = pointer.next
                slow = slow.next
            return pointer

    return null
```

## 3.2 Reversal

### A. Full List Reversal

``` text
function reverseList(head):
    previous = null
    current = head

    while current != null:
        nextNode = current.next
        current.next = previous
        previous = current
        current = nextNode

    return previous
```

### B. Reverse a Sublist from L to R (1-based)

``` text
function reverseBetween(head, left, right):
    if head == null or left == right: return head

    dummy = Node(0, head)
    before = dummy

    repeat left - 1 times:
        before = before.next

    current = before.next

    repeat right - left times:
        node = current.next
        current.next = node.next
        node.next = before.next
        before.next = node

    return dummy.next
```

### C. Reverse in K-Groups

``` text
function reverseKGroup(head, k):
    dummy = Node(0, head)
    groupBefore = dummy

    while true:
        kth = getKth(groupBefore, k)
        if kth == null: break

        groupAfter = kth.next
        previous = groupAfter
        current = groupBefore.next

        while current != groupAfter:
            nextNode = current.next
            current.next = previous
            previous = current
            current = nextNode

        oldGroupHead = groupBefore.next
        groupBefore.next = kth
        groupBefore = oldGroupHead

    return dummy.next
```

## 3.3 Merge Lists

### A. Merge Two Sorted Lists

``` text
function mergeTwoLists(a, b):
    dummy = Node(0)
    tail = dummy

    while a != null and b != null:
        if a.value <= b.value:
            tail.next = a
            a = a.next
        else:
            tail.next = b
            b = b.next
        tail = tail.next

    if a != null: tail.next = a
    else: tail.next = b

    return dummy.next
```

### B. Merge K Sorted Lists

``` text
function mergeKLists(lists):
    minHeap = empty heap ordered by node.value

    for node in lists:
        if node != null:
            heapPush(minHeap, node)

    dummy = Node(0)
    tail = dummy

    while minHeap not empty:
        node = heapPop(minHeap)
        tail.next = node
        tail = tail.next

        if node.next != null:
            heapPush(minHeap, node.next)

    tail.next = null
    return dummy.next
```

## 3.4 Dummy Node

Use a dummy head when deleting/inserting near the head so that head
changes need no special branch.

**Remove all nodes equal to target**

``` text
function removeElements(head, target):
    dummy = Node(0, head)
    previous = dummy
    current = head

    while current != null:
        if current.value == target:
            previous.next = current.next
        else:
            previous = current

        current = current.next

    return dummy.next
```

**Partition list around x (stable)**

``` text
function partitionList(head, x):
    smallDummy = Node(0)
    largeDummy = Node(0)
    smallTail = smallDummy
    largeTail = largeDummy

    current = head
    while current != null:
        nextNode = current.next
        current.next = null

        if current.value < x:
            smallTail.next = current
            smallTail = current
        else:
            largeTail.next = current
            largeTail = current

        current = nextNode

    smallTail.next = largeDummy.next
    return smallDummy.next
```

## 3.5 Nth Node from End

``` text
function removeNthFromEnd(head, n):
    dummy = Node(0, head)
    fast = dummy
    slow = dummy

    repeat n times:
        fast = fast.next

    while fast.next != null:
        fast = fast.next
        slow = slow.next

    slow.next = slow.next.next
    return dummy.next
```

## 3.6 Intersection of Two Linked Lists

``` text
function intersection(a, b):
    p = a
    q = b

    while p != q:
        if p == null: p = b
        else: p = p.next

        if q == null: q = a
        else: q = q.next

    return p
```

## 3.7 LRU Cache

**Data structures:** HashMap key â†’ doubly linked-list node; doubly
linked list ordered most-recent at front, least-recent at back.

``` text
function get(key):
    if key not in map: return -1
    node = map[key]
    removeNode(node)
    addAfterHead(node)
    return node.value

function put(key, value):
    if key in map:
        node = map[key]
        node.value = value
        removeNode(node)
        addAfterHead(node)
    else:
        node = new Node(key, value)
        map[key] = node
        addAfterHead(node)

        if map.size > capacity:
            victim = tail.previous
            removeNode(victim)
            remove map[victim.key]
```

## 3.8 LFU Cache

**Data structures:** key â†’ node; frequency â†’ ordered list;
`minFrequency`.

``` text
function get(key):
    if key not in keyMap: return -1
    node = keyMap[key]
    oldFreq = node.frequency
    remove node from freqList[oldFreq]

    if freqList[oldFreq] is empty:
        remove freqList[oldFreq]
        if minFrequency == oldFreq:
            minFrequency += 1

    node.frequency += 1
    add node to front of freqList[node.frequency]
    return node.value

function put(key, value):
    if capacity == 0: return

    if key exists:
        update value
        get(key)       // promote frequency
        return

    if keyMap.size == capacity:
        victim = least-recent node at back of freqList[minFrequency]
        remove victim from both maps

    node = new Node(key, value, frequency = 1)
    add node to front of freqList[1]
    keyMap[key] = node
    minFrequency = 1
```

------------------------------------------------------------------------

# 4. Stack and Queue Patterns

## 4.1 Parentheses Matching

``` text
function isValidParentheses(s):
    stack = empty stack

    for ch in s:
        if ch is opening bracket:
            stack.push(ch)
        else:
            if stack is empty: return false
            open = stack.pop()
            if open does not match ch: return false

    return stack is empty
```

## 4.2 Expression Evaluation

**Postfix**

``` text
function evaluatePostfix(tokens):
    stack = empty stack

    for token in tokens:
        if token is number:
            stack.push(number(token))
        else:
            right = stack.pop()
            left = stack.pop()
            stack.push(apply(token, left, right))

    return stack.pop()
```

**Infix outline:** tokenize; use an operator stack and output
stack/queue. Push operands to output; push `(`; on `)`, pop until `(`;
for an operator, pop higher-precedence (and equal-precedence
left-associative) operators before pushing it; finally pop remaining
operators.

**Prefix:** scan tokens right-to-left; push operands; on operator, pop
left and right operands in correct order, evaluate, push result.

## 4.3 Queue Using Two Stacks

``` text
function enqueue(x):
    inputStack.push(x)

function dequeue():
    if outputStack is empty:
        while inputStack not empty:
            outputStack.push(inputStack.pop())

    if outputStack is empty: throw EMPTY
    return outputStack.pop()
```

## 4.4 Stack Using Queues

``` text
function push(x):
    q.enqueue(x)
    repeat q.size - 1 times:
        q.enqueue(q.dequeue())

function pop():
    if q is empty: throw EMPTY
    return q.dequeue()
```

## 4.5 Min Stack

``` text
function push(x):
    data.push(x)
    if minStack empty:
        minStack.push(x)
    else:
        minStack.push(min(x, minStack.top))

function pop():
    minStack.pop()
    return data.pop()

function getMin():
    return minStack.top
```

## 4.6 Circular Queue

``` text
function enqueue(x):
    if size == capacity: return false
    data[tail] = x
    tail = (tail + 1) mod capacity
    size += 1
    return true

function dequeue():
    if size == 0: return EMPTY
    x = data[head]
    head = (head + 1) mod capacity
    size -= 1
    return x
```

## 4.7 Browser History

``` text
function visit(url):
    delete all forward history after current
    append url
    currentIndex = last index

function back(steps):
    currentIndex = max(0, currentIndex - steps)
    return history[currentIndex]

function forward(steps):
    currentIndex = min(lastIndex, currentIndex + steps)
    return history[currentIndex]
```

------------------------------------------------------------------------

# 5. Hashing Patterns

## 5.1 Frequency Counting

``` text
function frequencies(items):
    count = empty map
    for item in items:
        count[item] += 1
    return count
```

**Character frequency:** same algorithm over characters; use an integer
array for a small fixed alphabet.

## 5.2 Duplicate Detection

``` text
function containsDuplicate(a):
    seen = empty set

    for x in a:
        if x in seen: return true
        add x to seen

    return false
```

## 5.3 Complement Lookup (Two Sum)

``` text
function twoSum(a, target):
    indexByValue = empty map

    for i from 0 to length(a) - 1:
        needed = target - a[i]
        if needed in indexByValue:
            return [indexByValue[needed], i]
        indexByValue[a[i]] = i

    return NOT_FOUND
```

## 5.4 Group Anagrams

``` text
function groupAnagrams(words):
    groups = map from signature to list

    for word in words:
        signature = sortedCharacters(word)  // or 26-count signature
        append word to groups[signature]

    return values(groups)
```

## 5.5 Index Mapping / First and Last Occurrence

``` text
function firstLastPositions(a):
    positions = map from value to [first, last]

    for i from 0 to length(a) - 1:
        if a[i] not in positions:
            positions[a[i]] = [i, i]
        else:
            positions[a[i]].last = i

    return positions
```

## 5.6 Custom Composite Keys

``` text
function makeKey(a, b):
    return immutablePair(a, b)  // use a value object with equals and hashCode in Java
```

Do not concatenate arbitrary values without delimiters or lengths:
`(12, 3)` and `(1, 23)` can collide as the same string.

------------------------------------------------------------------------

# 6. Trees and Binary Search Trees

## 6.1 DFS Traversals

``` text
function preorder(node):
    if node == null: return
    visit(node)
    preorder(node.left)
    preorder(node.right)

function inorder(node):
    if node == null: return
    inorder(node.left)
    visit(node)
    inorder(node.right)

function postorder(node):
    if node == null: return
    postorder(node.left)
    postorder(node.right)
    visit(node)
```

**Iterative inorder**

``` text
function inorderIterative(root):
    stack = empty stack
    current = root
    result = []

    while current != null or stack not empty:
        while current != null:
            stack.push(current)
            current = current.left

        current = stack.pop()
        append current.value to result
        current = current.right

    return result
```

## 6.2 BFS / Level Order

``` text
function levelOrder(root):
    if root == null: return []

    q = queue(root)
    result = []

    while q not empty:
        levelSize = q.size
        level = []

        repeat levelSize times:
            node = q.dequeue()
            append node.value to level

            if node.left != null: q.enqueue(node.left)
            if node.right != null: q.enqueue(node.right)

        append level to result

    return result
```

**Zigzag:** same BFS; reverse every alternate level or append values
into a deque from alternating ends.

## 6.3 Height, Depth, and Balanced Tree

``` text
function height(node):
    if node == null: return 0
    return 1 + max(height(node.left), height(node.right))
```

**Balanced tree in O(n)**

``` text
function checkHeight(node):
    if node == null: return 0

    leftHeight = checkHeight(node.left)
    if leftHeight == FAILURE: return FAILURE

    rightHeight = checkHeight(node.right)
    if rightHeight == FAILURE: return FAILURE

    if abs(leftHeight - rightHeight) > 1:
        return FAILURE

    return 1 + max(leftHeight, rightHeight)

function isBalanced(root):
    return checkHeight(root) != FAILURE
```

## 6.4 Diameter

``` text
function diameter(root):
    bestEdges = 0

    function height(node):
        if node == null: return 0
        left = height(node.left)
        right = height(node.right)
        bestEdges = max(bestEdges, left + right)
        return 1 + max(left, right)

    height(root)
    return bestEdges
```

## 6.5 Root-to-Leaf Paths and Path Sum

``` text
function collectPaths(node, path, result):
    if node == null: return

    append node.value to path

    if node.left == null and node.right == null:
        append copy(path) to result
    else:
        collectPaths(node.left, path, result)
        collectPaths(node.right, path, result)

    remove last element from path
```

``` text
function hasRootToLeafSum(node, target):
    if node == null: return false

    remaining = target - node.value
    if node.left == null and node.right == null:
        return remaining == 0

    return hasRootToLeafSum(node.left, remaining)
           or hasRootToLeafSum(node.right, remaining)
```

## 6.6 Maximum Path Sum

``` text
function maxPathSum(root):
    best = -INFINITY

    function gain(node):
        if node == null: return 0

        left = max(0, gain(node.left))
        right = max(0, gain(node.right))

        best = max(best, node.value + left + right)
        return node.value + max(left, right)

    gain(root)
    return best
```

## 6.7 Build Tree from Traversals

**Preorder + inorder**

``` text
function build(preorder, inorder):
    map each inorder value to its index
    preIndex = 0

    function helper(inLeft, inRight):
        if inLeft > inRight: return null

        value = preorder[preIndex]
        preIndex += 1
        root = Node(value)
        split = inorderIndex[value]

        root.left = helper(inLeft, split - 1)
        root.right = helper(split + 1, inRight)
        return root

    return helper(0, length(inorder) - 1)
```

**Inorder + postorder:** start from the last postorder element, build
root, then build **right before left**.

## 6.8 BST Operations

**Search**

``` text
function searchBST(root, target):
    current = root
    while current != null:
        if current.value == target: return current
        if target < current.value: current = current.left
        else: current = current.right
    return null
```

**Insert**

``` text
function insertBST(root, value):
    if root == null: return Node(value)

    if value < root.value:
        root.left = insertBST(root.left, value)
    else if value > root.value:
        root.right = insertBST(root.right, value)

    return root
```

**Delete**

``` text
function deleteBST(root, key):
    if root == null: return null

    if key < root.value:
        root.left = deleteBST(root.left, key)
    else if key > root.value:
        root.right = deleteBST(root.right, key)
    else:
        if root.left == null: return root.right
        if root.right == null: return root.left

        successor = minimumNode(root.right)
        root.value = successor.value
        root.right = deleteBST(root.right, successor.value)

    return root
```

**Validate BST**

``` text
function validate(node, low, high):
    if node == null: return true
    if node.value <= low or node.value >= high: return false

    return validate(node.left, low, node.value)
           and validate(node.right, node.value, high)
```

**Kth smallest:** inorder traversal; count visited nodes and return the
kth.

**LCA in BST**

``` text
function lcaBST(root, a, b):
    current = root
    while current != null:
        if a.value < current.value and b.value < current.value:
            current = current.left
        else if a.value > current.value and b.value > current.value:
            current = current.right
        else:
            return current
```

## 6.9 Tree Views

**Right view:** BFS; record last node at each level. **Left view:**
record first node at each level.

**Top/bottom view**

``` text
function verticalBoundaryView(root):
    queue contains (root, horizontalDistance = 0)
    top = map
    bottom = map
    minHD = 0
    maxHD = 0

    while queue not empty:
        (node, hd) = dequeue
        if hd not in top: top[hd] = node.value
        bottom[hd] = node.value

        if node.left: enqueue(node.left, hd - 1)
        if node.right: enqueue(node.right, hd + 1)

    return values ordered by hd
```

For top view, first BFS node at each horizontal distance wins. For
bottom view, later/deeper BFS nodes overwrite.

## 6.10 Serialize / Deserialize

``` text
function serialize(node):
    if node == null: return "#"
    return node.value + "," + serialize(node.left) + "," + serialize(node.right)

function deserialize(tokens):
    token = next token
    if token == "#": return null

    node = Node(parse(token))
    node.left = deserialize(tokens)
    node.right = deserialize(tokens)
    return node
```

## 6.11 Morris Inorder Traversal

``` text
function morrisInorder(root):
    current = root

    while current != null:
        if current.left == null:
            visit(current)
            current = current.right
        else:
            predecessor = current.left
            while predecessor.right != null and predecessor.right != current:
                predecessor = predecessor.right

            if predecessor.right == null:
                predecessor.right = current
                current = current.left
            else:
                predecessor.right = null
                visit(current)
                current = current.right
```

------------------------------------------------------------------------

# 7. Graph Patterns

Use adjacency lists for sparse graphs. Decide whether the graph is
directed/undirected and weighted/unweighted first.

## 7.1 BFS

``` text
function bfs(graph, start):
    visited = set(start)
    q = queue(start)
    order = []

    while q not empty:
        node = q.dequeue()
        append node to order

        for neighbor in graph[node]:
            if neighbor not in visited:
                add neighbor to visited
                q.enqueue(neighbor)

    return order
```

## 7.2 DFS

``` text
function dfs(graph, node, visited):
    add node to visited
    visit(node)

    for neighbor in graph[node]:
        if neighbor not in visited:
            dfs(graph, neighbor, visited)
```

## 7.3 Connected Components

``` text
function countComponents(graph):
    visited = empty set
    count = 0

    for node in all vertices:
        if node not in visited:
            count += 1
            dfs(graph, node, visited)

    return count
```

## 7.4 Flood Fill

``` text
function floodFill(grid, startRow, startCol, newColor):
    oldColor = grid[startRow][startCol]
    if oldColor == newColor: return grid

    q = queue((startRow, startCol))
    grid[startRow][startCol] = newColor

    while q not empty:
        (r, c) = q.dequeue()

        for each valid neighbor (nr, nc):
            if grid[nr][nc] == oldColor:
                grid[nr][nc] = newColor
                q.enqueue((nr, nc))

    return grid
```

## 7.5 Cycle Detection

**Undirected DFS:** pass parent; a visited neighbor different from
parent indicates cycle.

``` text
function hasCycleUndirected(node, parent):
    mark node visited

    for neighbor in graph[node]:
        if neighbor not visited:
            if hasCycleUndirected(neighbor, node): return true
        else if neighbor != parent:
            return true

    return false
```

**Directed DFS:** use states `0=unvisited`, `1=visiting`, `2=done`; an
edge to state 1 is a cycle.

``` text
function directedCycle(node):
    state[node] = VISITING

    for neighbor in graph[node]:
        if state[neighbor] == VISITING: return true
        if state[neighbor] == UNVISITED and directedCycle(neighbor):
            return true

    state[node] = DONE
    return false
```

## 7.6 Topological Sort

**Kahn's algorithm**

``` text
function topologicalSort(graph):
    indegree = zero array(V)

    for u in vertices:
        for v in graph[u]:
            indegree[v] += 1

    q = all vertices with indegree 0
    order = []

    while q not empty:
        u = q.dequeue()
        append u to order

        for v in graph[u]:
            indegree[v] -= 1
            if indegree[v] == 0:
                q.enqueue(v)

    if length(order) != V:
        return CYCLE_EXISTS
    return order
```

**DFS-based:** DFS each unvisited vertex; append after exploring all
outgoing neighbors; reverse the finishing-order list. Detect back edges
using visiting/done states.

## 7.7 Shortest Path

### A. BFS (Unweighted)

``` text
function shortestUnweighted(graph, source):
    dist = array(V, INF)
    dist[source] = 0
    q = queue(source)

    while q not empty:
        u = q.dequeue()
        for v in graph[u]:
            if dist[v] == INF:
                dist[v] = dist[u] + 1
                q.enqueue(v)

    return dist
```

### B. Dijkstra (Nonnegative Weights)

``` text
function dijkstra(graph, source):
    dist = array(V, INF)
    dist[source] = 0
    minHeap = [(0, source)]

    while minHeap not empty:
        (d, u) = heapPop(minHeap)
        if d != dist[u]: continue

        for each edge (u, v, weight):
            candidate = d + weight
            if candidate < dist[v]:
                dist[v] = candidate
                heapPush(minHeap, (candidate, v))

    return dist
```

### C. Bellman-Ford

``` text
function bellmanFord(edges, V, source):
    dist = array(V, INF)
    dist[source] = 0

    repeat V - 1 times:
        changed = false
        for (u, v, w) in edges:
            if dist[u] != INF and dist[u] + w < dist[v]:
                dist[v] = dist[u] + w
                changed = true
        if not changed: break

    for (u, v, w) in edges:
        if dist[u] != INF and dist[u] + w < dist[v]:
            return NEGATIVE_CYCLE

    return dist
```

### D. Floyd-Warshall

``` text
function floydWarshall(dist):
    for k from 0 to V - 1:
        for i from 0 to V - 1:
            for j from 0 to V - 1:
                if dist[i][k] != INF and dist[k][j] != INF:
                    dist[i][j] = min(dist[i][j],
                                     dist[i][k] + dist[k][j])
    return dist
```

## 7.8 Minimum Spanning Tree

### A. Prim's Algorithm

``` text
function prim(graph, start):
    minHeap = [(0, start)]
    visited = empty set
    total = 0
    chosenEdges = []

    while minHeap not empty and size(visited) < V:
        (weight, node, parent) = heapPop(minHeap)
        if node in visited: continue

        add node to visited
        total += weight
        if parent exists: append (parent, node, weight) to chosenEdges

        for (neighbor, w) in graph[node]:
            if neighbor not in visited:
                heapPush(minHeap, (w, neighbor, node))

    if size(visited) != V: return DISCONNECTED
    return (total, chosenEdges)
```

### B. Kruskal's Algorithm

``` text
function kruskal(edges, V):
    sort edges by weight ascending
    dsu = DisjointSet(V)
    total = 0
    chosen = []

    for (u, v, w) in edges:
        if dsu.find(u) != dsu.find(v):
            dsu.union(u, v)
            total += w
            append edge to chosen
            if length(chosen) == V - 1: break

    if length(chosen) != V - 1: return DISCONNECTED
    return (total, chosen)
```

## 7.9 Disjoint Set Union (Union-Find)

``` text
function find(x):
    if parent[x] != x:
        parent[x] = find(parent[x])   // path compression
    return parent[x]

function union(a, b):
    rootA = find(a)
    rootB = find(b)

    if rootA == rootB: return false

    if size[rootA] < size[rootB]:
        swap(rootA, rootB)

    parent[rootB] = rootA
    size[rootA] += size[rootB]
    return true
```

## 7.10 Grid Graph Patterns

**Number of islands**

``` text
function countIslands(grid):
    count = 0

    for each cell (r, c):
        if grid[r][c] == LAND:
            count += 1
            BFS or DFS from (r, c), marking all connected land as visited

    return count
```

**Rotten oranges**

``` text
function rottenOranges(grid):
    q = all initially rotten cells
    fresh = count fresh cells
    minutes = 0

    while q not empty and fresh > 0:
        repeat current q size times:
            cell = q.dequeue()
            for each valid fresh neighbor:
                mark neighbor rotten
                fresh -= 1
                q.enqueue(neighbor)
        minutes += 1

    if fresh > 0: return -1
    return minutes
```

**Surrounded regions**

``` text
function solve(board):
    start DFS/BFS from every border cell containing 'O'
    mark all reachable border-connected 'O' as SAFE

    for each cell:
        if cell == 'O': change to 'X'
        if cell == SAFE: change back to 'O'
```

## 7.11 Bipartite Graph

``` text
function isBipartite(graph):
    color = array(V, UNCOLORED)

    for start in vertices:
        if color[start] != UNCOLORED: continue

        q = queue(start)
        color[start] = 0

        while q not empty:
            u = q.dequeue()
            for v in graph[u]:
                if color[v] == UNCOLORED:
                    color[v] = 1 - color[u]
                    q.enqueue(v)
                else if color[v] == color[u]:
                    return false

    return true
```

## 7.12 Strongly Connected Components (Kosaraju)

``` text
function kosaraju(graph):
    visited = empty set
    finishOrder = []

    for node in vertices:
        if node not visited:
            dfs and append node after exploring all outgoing edges

    reversedGraph = reverse every directed edge
    clear visited
    components = []

    for node in reverse(finishOrder):
        if node not visited:
            component = DFS on reversedGraph from node
            append component to components

    return components
```

## 7.13 Bridges and Articulation Points (Tarjan)

``` text
timer = 0

function dfs(u, parent):
    visited[u] = true
    discovery[u] = low[u] = timer
    timer += 1
    childCount = 0

    for v in graph[u]:
        if v == parent: continue

        if visited[v]:
            low[u] = min(low[u], discovery[v])
        else:
            dfs(v, u)
            childCount += 1
            low[u] = min(low[u], low[v])

            if low[v] > discovery[u]:
                report edge (u, v) as bridge

            if parent != NONE and low[v] >= discovery[u]:
                report u as articulation point

    if parent == NONE and childCount > 1:
        report u as articulation point
```

## 7.14 Eulerian Path / Circuit (Hierholzer)

``` text
function eulerTrail(start):
    stack = [start]
    path = []

    while stack not empty:
        u = stack.top

        if u has unused outgoing edge (u, v):
            mark that edge used
            stack.push(v)
        else:
            append stack.pop() to path

    reverse(path)

    if path does not use every edge:
        return NO_EULER_TRAIL
    return path
```

------------------------------------------------------------------------

# 8. Recursion and Backtracking

## 8.1 Basic Recursion

**Linear recursion**

``` text
function factorial(n):
    if n <= 1: return 1
    return n * factorial(n - 1)
```

**Multiple recursion**

``` text
function fibonacci(n):
    if n <= 1: return n
    return fibonacci(n - 1) + fibonacci(n - 2)
```

This naive Fibonacci is exponential; use DP or iteration for
production-quality performance.

## 8.2 Subsets

``` text
function subsets(a):
    result = []

    function backtrack(index, path):
        if index == length(a):
            append copy(path) to result
            return

        backtrack(index + 1, path)  // exclude

        append a[index] to path
        backtrack(index + 1, path)  // include
        remove last from path

    backtrack(0, [])
    return result
```

**Subsets with duplicates**

``` text
sort(a)

function backtrack(start, path):
    append copy(path) to result

    for i from start to length(a) - 1:
        if i > start and a[i] == a[i - 1]: continue
        append a[i]
        backtrack(i + 1, path)
        remove last
```

## 8.3 Subsequences

``` text
function generateSubsequences(s):
    result = []

    function backtrack(i, path):
        if i == length(s):
            append copy(path) to result
            return

        backtrack(i + 1, path)       // skip character
        append s[i] to path
        backtrack(i + 1, path)       // take character
        remove last from path

    backtrack(0, empty)
    return result
```

## 8.4 Permutations

``` text
function permutations(a):
    result = []
    used = boolean array(length(a), false)

    function backtrack(path):
        if length(path) == length(a):
            append copy(path) to result
            return

        for i from 0 to length(a) - 1:
            if used[i]: continue
            used[i] = true
            append a[i] to path
            backtrack(path)
            remove last from path
            used[i] = false

    backtrack([])
    return result
```

**Unique permutations:** sort first; skip `i` when `i > 0`,
`a[i] == a[i-1]`, and the previous equal item has not been used in the
current path.

## 8.5 Combination Sum

**Unlimited reuse**

``` text
function combinationSum(a, target):
    sort(a)
    result = []

    function backtrack(start, remaining, path):
        if remaining == 0:
            append copy(path)
            return

        for i from start to length(a) - 1:
            if a[i] > remaining: break
            append a[i]
            backtrack(i, remaining - a[i], path)  // reuse same index
            remove last

    backtrack(0, target, [])
    return result
```

**Combination Sum II (each item once)**

``` text
sort(a)

function backtrack(start, remaining, path):
    if remaining == 0:
        append copy(path)
        return

    for i from start to length(a) - 1:
        if i > start and a[i] == a[i - 1]: continue
        if a[i] > remaining: break

        append a[i]
        backtrack(i + 1, remaining - a[i], path)
        remove last
```

## 8.6 N-Queens

``` text
function solveNQueens(n):
    result = []
    columns = set()
    diagDown = set()   // row - col
    diagUp = set()     // row + col
    board = empty board

    function place(row):
        if row == n:
            append copy(board) to result
            return

        for col from 0 to n - 1:
            if col in columns or row-col in diagDown or row+col in diagUp:
                continue

            place queen at (row, col)
            add col, row-col, row+col to sets
            place(row + 1)
            remove queen and remove values from sets

    place(0)
    return result
```

## 8.7 Sudoku Solver

``` text
function solveSudoku(board):
    function backtrack():
        cell = find next empty cell
        if no empty cell: return true

        (r, c) = cell

        for digit from 1 to 9:
            if digit is valid in row, column, and 3x3 box:
                board[r][c] = digit
                if backtrack(): return true
                board[r][c] = EMPTY

        return false

    return backtrack()
```

## 8.8 Word Search

``` text
function exists(board, word):
    for each cell (r, c):
        if dfs(r, c, 0): return true
    return false

function dfs(r, c, index):
    if index == length(word): return true
    if out of bounds or board[r][c] != word[index]: return false

    save character
    mark cell visited
    found = dfs(each of 4 neighbors, index + 1)
    restore character

    return found
```

## 8.9 Palindrome Partitioning

``` text
function partitionPalindromes(s):
    result = []

    function backtrack(start, path):
        if start == length(s):
            append copy(path)
            return

        for end from start to length(s) - 1:
            if s[start..end] is palindrome:
                append s[start..end] to path
                backtrack(end + 1, path)
                remove last

    backtrack(0, [])
    return result
```

## 8.10 Rat in a Maze

``` text
function solveMaze(grid):
    visited = set
    path = []

    function dfs(r, c):
        if destination reached:
            record path
            return

        if invalid, blocked, or visited: return

        mark visited
        for each allowed direction:
            append direction to path
            dfs(next cell)
            remove last direction
        unmark visited

    dfs(start)
    return paths
```

## 8.11 Unique Paths with Obstacles (Backtracking reference)

For large grids, use DP rather than enumerating every path:

``` text
dp[0][0] = 1 if start is open else 0
for each cell in row-major order:
    if cell blocked: dp[r][c] = 0
    else:
        dp[r][c] += dp[r-1][c] if r > 0
        dp[r][c] += dp[r][c-1] if c > 0
return dp[lastRow][lastCol]
```

------------------------------------------------------------------------

# 9. Dynamic Programming

## DP problem-solving checklist

1.  Define the **state** in words.
2.  Define the **transition** from smaller states.
3.  Define base cases.
4.  Choose top-down memoization or bottom-up tabulation.
5.  Determine iteration order.
6.  Return the target state.
7.  Optimize space only after the full recurrence is correct.

## 9.1 1D DP

**Fibonacci**

``` text
function fib(n):
    if n <= 1: return n
    prev2 = 0
    prev1 = 1

    for i from 2 to n:
        current = prev1 + prev2
        prev2 = prev1
        prev1 = current

    return prev1
```

**Climbing stairs**

``` text
function climbStairs(n):
    if n <= 1: return 1
    dp0 = 1
    dp1 = 1

    for i from 2 to n:
        current = dp0 + dp1
        dp0 = dp1
        dp1 = current

    return dp1
```

**House robber**

``` text
function rob(a):
    twoBack = 0
    oneBack = 0

    for money in a:
        current = max(oneBack, twoBack + money)
        twoBack = oneBack
        oneBack = current

    return oneBack
```

## 9.2 Grid DP

**Unique paths**

``` text
function uniquePaths(rows, cols):
    dp = matrix(rows, cols, 1)

    for r from 1 to rows - 1:
        for c from 1 to cols - 1:
            dp[r][c] = dp[r - 1][c] + dp[r][c - 1]

    return dp[rows - 1][cols - 1]
```

**Minimum path sum**

``` text
function minPathSum(grid):
    dp = matrix(rows, cols)

    dp[0][0] = grid[0][0]
    fill first row using left neighbor
    fill first column using upper neighbor

    for r from 1 to rows - 1:
        for c from 1 to cols - 1:
            dp[r][c] = grid[r][c] + min(dp[r - 1][c], dp[r][c - 1])

    return dp[rows - 1][cols - 1]
```

**Triangle minimum path**

``` text
dp = copy(last row of triangle)

for r from second-last row down to 0:
    for c from 0 to r:
        dp[c] = triangle[r][c] + min(dp[c], dp[c + 1])

return dp[0]
```

## 9.3 Knapsack DP

**0/1 Knapsack**

``` text
function knapsack01(weight, value, capacity):
    dp = zero array(capacity + 1)

    for i from 0 to itemCount - 1:
        for c from capacity down to weight[i]:
            dp[c] = max(dp[c], value[i] + dp[c - weight[i]])

    return dp[capacity]
```

**Unbounded Knapsack:** iterate capacity **ascending** for each item so
the same item can be reused.

``` text
for each item i:
    for c from weight[i] to capacity:
        dp[c] = max(dp[c], value[i] + dp[c - weight[i]])
```

**Subset sum**

``` text
function subsetSum(a, target):
    dp = boolean array(target + 1, false)
    dp[0] = true

    for x in a:
        for sum from target down to x:
            dp[sum] = dp[sum] OR dp[sum - x]

    return dp[target]
```

**Partition equal subset sum**

``` text
total = sum(a)
if total is odd: return false
return subsetSum(a, total / 2)
```

## 9.4 Coin Change

**Minimum number of coins**

``` text
function minCoins(coins, amount):
    dp = array(amount + 1, INF)
    dp[0] = 0

    for value from 1 to amount:
        for coin in coins:
            if coin <= value and dp[value - coin] != INF:
                dp[value] = min(dp[value], 1 + dp[value - coin])

    return -1 if dp[amount] == INF else dp[amount]
```

**Number of combinations (order does not matter)**

``` text
dp[0] = 1
for coin in coins:
    for amount from coin to target:
        dp[amount] += dp[amount - coin]
return dp[target]
```

**Number of ordered sequences:** reverse the loops: amount outer, coin
inner.

## 9.5 Subsequence DP

**Longest Increasing Subsequence --- O(nÂ²)**

``` text
function lis(a):
    dp = array(length(a), 1)
    best = 0

    for i from 0 to length(a) - 1:
        for j from 0 to i - 1:
            if a[j] < a[i]:
                dp[i] = max(dp[i], dp[j] + 1)
        best = max(best, dp[i])

    return best
```

**LIS --- O(n log n)**

``` text
function lisFast(a):
    tails = []

    for x in a:
        i = lowerBound(tails, x)
        if i == length(tails):
            append x to tails
        else:
            tails[i] = x

    return length(tails)
```

**Longest Common Subsequence**

``` text
function lcs(a, b):
    dp = zero matrix(length(a) + 1, length(b) + 1)

    for i from 1 to length(a):
        for j from 1 to length(b):
            if a[i - 1] == b[j - 1]:
                dp[i][j] = 1 + dp[i - 1][j - 1]
            else:
                dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])

    return dp[length(a)][length(b)]
```

## 9.6 String DP

**Edit distance**

``` text
function editDistance(a, b):
    dp[i][0] = i for all i
    dp[0][j] = j for all j

    for i from 1 to length(a):
        for j from 1 to length(b):
            if a[i - 1] == b[j - 1]:
                dp[i][j] = dp[i - 1][j - 1]
            else:
                dp[i][j] = 1 + min(
                    dp[i - 1][j],     // delete
                    dp[i][j - 1],     // insert
                    dp[i - 1][j - 1]  // replace
                )

    return dp[n][m]
```

**Longest palindromic subsequence**

``` text
dp[i][i] = 1
for i from n - 1 down to 0:
    for j from i + 1 to n - 1:
        if s[i] == s[j]:
            dp[i][j] = 2 + dp[i + 1][j - 1]
        else:
            dp[i][j] = max(dp[i + 1][j], dp[i][j - 1])
return dp[0][n - 1]
```

**Distinct subsequences**

``` text
dp[0][0] = 1
dp[i][0] = 1

for i from 1 to length(source):
    for j from 1 to length(target):
        dp[i][j] = dp[i - 1][j]
        if source[i - 1] == target[j - 1]:
            dp[i][j] += dp[i - 1][j - 1]

return dp[n][m]
```

## 9.7 Interval DP

**General shape:** choose the last split/operation inside interval
`[l, r]`.

``` text
for length from 1 to n:
    for left from 0 to n - length:
        right = left + length - 1
        dp[left][right] = best over split positions k:
            combine(dp[left][k], dp[k+1][right], interval data)
```

**Matrix Chain Multiplication**

``` text
for length from 2 to numberOfMatrices:
    for i:
        j = i + length - 1
        dp[i][j] = INF
        for k from i to j - 1:
            cost = dp[i][k] + dp[k + 1][j]
                   + dims[i] * dims[k + 1] * dims[j + 1]
            dp[i][j] = min(dp[i][j], cost)
```

**Burst Balloons**

``` text
add boundary values 1 at both ends
for interval length from 1 to n:
    for each interval [left, right]:
        for k from left to right:  // k is last balloon burst
            score = dp[left][k-1] + dp[k+1][right]
                    + value[left-1] * value[k] * value[right+1]
            dp[left][right] = max(dp[left][right], score)
```

## 9.8 DP on Trees

**Tree independent set / maximum sum with no adjacent selected nodes**

``` text
function solve(node):
    if node == null: return (take = 0, skip = 0)

    (leftTake, leftSkip) = solve(node.left)
    (rightTake, rightSkip) = solve(node.right)

    take = node.value + leftSkip + rightSkip
    skip = max(leftTake, leftSkip) + max(rightTake, rightSkip)

    return (take, skip)

answer = max(solve(root).take, solve(root).skip)
```

Tree diameter can also be solved by returning subtree height while
updating the best path through each node.

## 9.9 DP on DAG

``` text
order = topologicalSort(graph)
dp[source] = initialValue

for u in order:
    for each edge u -> v:
        dp[v] = best(dp[v], transition(dp[u], edge))

return target state
```

## 9.10 Bitmask DP / TSP

``` text
dp[mask][last] = minimum cost to visit vertices in mask and finish at last
initialize dp[1 << start][start] = 0

for each mask containing start:
    for each last in mask:
        for each next not in mask:
            newMask = mask OR (1 << next)
            dp[newMask][next] = min(
                dp[newMask][next],
                dp[mask][last] + cost[last][next]
            )

answer = min over last of dp[allVisited][last] + cost[last][start]
```

## 9.11 State Machine DP --- Stock Buy/Sell

**One transaction**

``` text
minPrice = INF
bestProfit = 0

for price in prices:
    minPrice = min(minPrice, price)
    bestProfit = max(bestProfit, price - minPrice)

return bestProfit
```

**Unlimited transactions**

``` text
profit = 0
for i from 1 to n - 1:
    if prices[i] > prices[i - 1]:
        profit += prices[i] - prices[i - 1]
return profit
```

**At most K transactions --- state DP**

``` text
buy[t] = best balance after buying in transaction slot t
sell[t] = best profit after selling in transaction slot t

initialize buy to -INF and sell to 0

for price in prices:
    for t from 1 to K:
        buy[t] = max(buy[t], sell[t - 1] - price)
        sell[t] = max(sell[t], buy[t] + price)

return sell[K]
```

Use carefully ordered updates or previous-day copies depending on the
exact transaction rules.

## 9.12 Digit DP

**Use:** count integers in a range whose digits satisfy constraints.

``` text
function countUpTo(bound):
    digits = decimal digits of bound
    memo = map

    function dp(position, tight, started, state):
        if position == numberOfDigits:
            return 1 if final state is accepted else 0

        if state cached for non-tight state:
            return memo[state]

        limit = digits[position] if tight else 9
        total = 0

        for digit from 0 to limit:
            nextTight = tight AND (digit == limitDigit)
            nextStarted = started OR (digit != 0)
            nextState = update state using digit
            total += dp(position + 1, nextTight, nextStarted, nextState)

        cache when allowed
        return total

    return dp(0, true, false, initialState)

countInRange(L, R) = countUpTo(R) - countUpTo(L - 1)
```

------------------------------------------------------------------------

# 10. Greedy Patterns

## 10.1 Activity Selection / Interval Scheduling

**Goal:** maximum number of non-overlapping intervals.

``` text
function maxActivities(intervals):
    sort intervals by end ascending
    count = 0
    lastEnd = -INF

    for interval in intervals:
        if interval.start >= lastEnd:
            count += 1
            lastEnd = interval.end

    return count
```

## 10.2 Job Sequencing with Deadlines

``` text
function jobSequencing(jobs):
    sort jobs by profit descending
    slots = empty array up to maximum deadline
    totalProfit = 0

    for job in jobs:
        for t from min(job.deadline, maxDeadline) down to 1:
            if slots[t] is empty:
                slots[t] = job
                totalProfit += job.profit
                break

    return totalProfit
```

## 10.3 Minimum Platforms

``` text
function minPlatforms(arrivals, departures):
    sort arrivals
    sort departures
    i = 0
    j = 0
    current = 0
    best = 0

    while i < n:
        if arrivals[i] <= departures[j]:
            current += 1
            best = max(best, current)
            i += 1
        else:
            current -= 1
            j += 1

    return best
```

Tie handling (`<=` or `<`) depends on whether a train departing at the
same time frees a platform for an arriving train.

## 10.4 Jump Game

``` text
function canReachEnd(a):
    farthest = 0

    for i from 0 to length(a) - 1:
        if i > farthest: return false
        farthest = max(farthest, i + a[i])
        if farthest >= length(a) - 1: return true

    return true
```

## 10.5 Gas Station

``` text
function gasStation(gas, cost):
    total = 0
    tank = 0
    start = 0

    for i from 0 to n - 1:
        diff = gas[i] - cost[i]
        total += diff
        tank += diff

        if tank < 0:
            start = i + 1
            tank = 0

    return start if total >= 0 else -1
```

## 10.6 Assign Cookies

``` text
sort greed factors
sort cookie sizes
i = 0
j = 0
satisfied = 0

while i < numberOfChildren and j < numberOfCookies:
    if cookie[j] >= greed[i]:
        satisfied += 1
        i += 1
    j += 1

return satisfied
```

## 10.7 Candy Distribution

``` text
function candy(ratings):
    candies = array(n, 1)

    for i from 1 to n - 1:
        if ratings[i] > ratings[i - 1]:
            candies[i] = candies[i - 1] + 1

    for i from n - 2 down to 0:
        if ratings[i] > ratings[i + 1]:
            candies[i] = max(candies[i], candies[i + 1] + 1)

    return sum(candies)
```

## 10.8 Huffman / Optimal Merge Pattern

``` text
function optimalMerge(files):
    minHeap = all file sizes

    totalCost = 0
    while size(minHeap) > 1:
        a = heapPop(minHeap)
        b = heapPop(minHeap)
        merged = a + b
        totalCost += merged
        heapPush(minHeap, merged)

    return totalCost
```

## 10.9 Fractional Knapsack

``` text
sort items by value / weight descending
remaining = capacity
profit = 0

for item in sorted items:
    takeWeight = min(remaining, item.weight)
    profit += takeWeight * item.value / item.weight
    remaining -= takeWeight

    if remaining == 0: break

return profit
```

Greedy is valid for fractional knapsack, not general 0/1 knapsack.

------------------------------------------------------------------------

# 11. Heap and Priority Queue Patterns

## 11.1 Top K Largest / Smallest

**K largest:** maintain min-heap of size `k`.

``` text
heap = empty minHeap
for x in a:
    heapPush(heap, x)
    if heap.size > k:
        heapPop(heap)
return heap contents
```

**K smallest:** maintain max-heap of size `k`.

## 11.2 K-Way Merge

``` text
function mergeKSortedArrays(arrays):
    heap = empty minHeap of (value, arrayIndex, elementIndex)

    add first element of each nonempty array

    while heap not empty:
        (value, a, i) = heapPop(heap)
        append value to result

        if i + 1 < length(arrays[a]):
            heapPush(heap, (arrays[a][i + 1], a, i + 1))

    return result
```

## 11.3 Two Heaps --- Running Median

``` text
lower = maxHeap
upper = minHeap

function addNumber(x):
    if lower empty or x <= lower.max:
        lower.push(x)
    else:
        upper.push(x)

    if lower.size > upper.size + 1:
        upper.push(lower.pop())
    else if upper.size > lower.size:
        lower.push(upper.pop())

function median():
    if lower.size > upper.size:
        return lower.max
    return (lower.max + upper.min) / 2
```

## 11.4 Sliding Window Median

``` text
maintain lower max-heap and upper min-heap
also maintain delayed-deletion counts keyed by value

for each incoming value:
    insert into correct heap
    rebalance logical heap sizes

when value leaves window:
    mark it delayed for its heap
    reduce that heap's logical size
    prune delayed elements from heap tops
    rebalance

once window size == k:
    median = top of larger heap, or average of both tops
```

## 11.5 Top K Frequent Elements

``` text
count frequencies
minHeap = empty heap of (frequency, value)

for each (value, frequency):
    push into minHeap
    if heap size > k:
        pop minimum

return heap values
```

## 11.6 Task Scheduler

``` text
count task frequencies
maxHeap = all positive frequencies
time = 0

while maxHeap not empty:
    used = 0
    hold = []

    repeat up to cooldown + 1 times:
        if maxHeap not empty:
            count = pop maxHeap
            count -= 1
            if count > 0: append count to hold
            used += 1

    push all hold counts back
    if maxHeap empty:
        time += used
    else:
        time += cooldown + 1

return time
```

## 11.7 Smallest Range Covering K Lists

``` text
put first element from each list into minHeap
currentMax = maximum of those first elements
bestRange = widest possible

while heap has one item from every list:
    (value, listId, index) = pop minimum
    update bestRange using [value, currentMax]

    if no next item in this list: break

    nextValue = lists[listId][index + 1]
    push next item
    currentMax = max(currentMax, nextValue)

return bestRange
```

------------------------------------------------------------------------

# 12. Bit Manipulation Patterns

## 12.1 Basic Bit Operations

``` text
isSet(x, bit):       return (x AND (1 << bit)) != 0
setBit(x, bit):      return x OR (1 << bit)
clearBit(x, bit):    return x AND NOT(1 << bit)
toggleBit(x, bit):   return x XOR (1 << bit)
```

## 12.2 Count Set Bits --- Brian Kernighan

``` text
function countSetBits(x):
    count = 0
    while x != 0:
        x = x AND (x - 1)
        count += 1
    return count
```

## 12.3 XOR Single Number

``` text
function singleNumber(a):
    answer = 0
    for x in a:
        answer = answer XOR x
    return answer
```

## 12.4 Missing Number with XOR

``` text
function missingNumberXor(a):
    answer = length(a)

    for i from 0 to length(a) - 1:
        answer = answer XOR i XOR a[i]

    return answer
```

## 12.5 Generate All Subsets with Bitmask

``` text
function subsetsBitmask(a):
    result = []
    for mask from 0 to (1 << length(a)) - 1:
        subset = []
        for bit from 0 to length(a) - 1:
            if mask AND (1 << bit) is nonzero:
                append a[bit] to subset
        append subset to result
    return result
```

## 12.6 Power of Two

``` text
function isPowerOfTwo(x):
    return x > 0 AND (x AND (x - 1)) == 0
```

## 12.7 Maximum XOR with Bitwise Trie

``` text
insert each number into binary trie from highest bit to lowest

function maxXor(x):
    node = trie.root
    answer = 0

    for bit from highest down to 0:
        preferred = opposite bit of x
        if preferred child exists:
            answer = answer OR (1 << bit)
            node = preferred child
        else:
            node = same-bit child

    return answer
```

------------------------------------------------------------------------

# 13. Trie Patterns

## 13.1 Basic Trie --- Insert and Search

``` text
function insert(word):
    node = root
    for ch in word:
        if node.child[ch] does not exist:
            node.child[ch] = new TrieNode
        node = node.child[ch]
    node.isWord = true

function search(word):
    node = root
    for ch in word:
        if node.child[ch] does not exist: return false
        node = node.child[ch]
    return node.isWord

function startsWith(prefix):
    node = root
    for ch in prefix:
        if node.child[ch] does not exist: return false
        node = node.child[ch]
    return true
```

## 13.2 Trie Delete

``` text
function delete(node, word, index):
    if node == null: return false

    if index == length(word):
        if not node.isWord: return false
        node.isWord = false
        return node has no children

    ch = word[index]
    shouldDeleteChild = delete(node.child[ch], word, index + 1)

    if shouldDeleteChild:
        remove node.child[ch]

    return not node.isWord AND node has no children
```

## 13.3 Word Search with Trie

``` text
build trie from dictionary
for each board cell:
    DFS using trie node for the current prefix
    if trie node marks a complete word:
        report word
        optionally clear terminal marker to avoid duplicates
    explore unvisited neighboring cells whose character is a trie child
    backtrack visited mark
```

## 13.4 Wildcard Search

``` text
function searchPattern(node, pattern, index):
    if index == length(pattern):
        return node.isWord

    ch = pattern[index]

    if ch != '.':
        if ch not in node.children: return false
        return searchPattern(node.children[ch], pattern, index + 1)

    for child in node.children:
        if searchPattern(child, pattern, index + 1):
            return true

    return false
```

## 13.5 Autocomplete

``` text
function autocomplete(prefix, limit):
    node = traverse trie to prefix
    if node does not exist: return []

    result = []
    DFS from node, maintaining current word
    whenever node.isWord:
        append current word
        stop when result size == limit

    return result
```

------------------------------------------------------------------------

# 14. Matrix Patterns

## 14.1 Spiral Traversal

``` text
top = 0
bottom = rows - 1
left = 0
right = cols - 1
result = []

while top <= bottom and left <= right:
    traverse left to right across top
    top += 1

    traverse top to bottom down right
    right -= 1

    if top <= bottom:
        traverse right to left across bottom
        bottom -= 1

    if left <= right:
        traverse bottom to top up left
        left += 1

return result
```

## 14.2 Diagonal Traversal

``` text
for each diagonal identified by row + col:
    collect cells on that diagonal
    reverse alternating diagonals if zigzag order is required
    append to result
```

## 14.3 Rotate 90 Degrees Clockwise (Square Matrix)

``` text
transpose matrix across main diagonal
for each row:
    reverse the row
return matrix
```

For rectangular matrices, create a new matrix with dimensions
`cols Ã— rows`.

## 14.4 Transpose

``` text
for r from 0 to rows - 1:
    for c from r + 1 to cols - 1:
        swap(matrix[r][c], matrix[c][r])
```

In-place form above requires a square matrix.

## 14.5 Set Matrix Zeroes (O(1) extra space)

``` text
firstRowZero = any zero in first row
firstColZero = any zero in first column

for r from 1 to rows - 1:
    for c from 1 to cols - 1:
        if matrix[r][c] == 0:
            matrix[r][0] = 0
            matrix[0][c] = 0

for r from 1 to rows - 1:
    for c from 1 to cols - 1:
        if matrix[r][0] == 0 or matrix[0][c] == 0:
            matrix[r][c] = 0

if firstRowZero: set first row to zero
if firstColZero: set first column to zero
```

## 14.6 Grid BFS / DFS

Use the graph section's grid traversal templates. Always check row and
column bounds, check blocked/visited state, mark visited before
enqueueing, and use four or eight directions as the problem specifies.

``` text
function gridBFS(grid, startRow, startCol):
    rows = number of rows
    cols = number of columns
    visited = 2D boolean array(rows, cols), all false
    queue = empty queue

    queue.enqueue((startRow, startCol))
    visited[startRow][startCol] = true

    while queue not empty:
        (r, c) = queue.dequeue()
        visit(r, c)

        for each (nr, nc) in neighbors of (r, c):
            if nr, nc in bounds and not visited[nr][nc] and grid[nr][nc] is open:
                visited[nr][nc] = true      // mark BEFORE enqueue
                queue.enqueue((nr, nc))

function gridDFS(grid, r, c):
    if r, c out of bounds or visited[r][c] or grid[r][c] blocked:
        return
    visited[r][c] = true
    visit(r, c)
    for each (nr, nc) in neighbors of (r, c):
        gridDFS(grid, nr, nc)
```

------------------------------------------------------------------------

# 15. Advanced Data Structures

## 15.1 Segment Tree --- Range Sum

**Build**

``` text
function build(node, start, end):
    if start == end:
        tree[node] = a[start]
        return

    mid = (start + end) / 2
    build(leftChild, start, mid)
    build(rightChild, mid + 1, end)
    tree[node] = tree[leftChild] + tree[rightChild]
```

**Query**

``` text
function query(node, start, end, ql, qr):
    if qr < start or end < ql:
        return 0

    if ql <= start and end <= qr:
        return tree[node]

    mid = (start + end) / 2
    return query(leftChild, start, mid, ql, qr)
           + query(rightChild, mid + 1, end, ql, qr)
```

**Point update**

``` text
function update(node, start, end, index, value):
    if start == end:
        tree[node] = value
        return

    mid = (start + end) / 2
    if index <= mid:
        update(leftChild, start, mid, index, value)
    else:
        update(rightChild, mid + 1, end, index, value)

    tree[node] = tree[leftChild] + tree[rightChild]
```

Range minimum/maximum uses `min`/`max` as the combine operation and an
appropriate identity value.

## 15.2 Lazy Propagation

**Range add update**

``` text
function apply(node, start, end, delta):
    tree[node] += delta * (end - start + 1)
    lazy[node] += delta

function push(node, start, end):
    if lazy[node] != 0 and start != end:
        mid = (start + end) / 2
        apply(leftChild, start, mid, lazy[node])
        apply(rightChild, mid + 1, end, lazy[node])
        lazy[node] = 0

function rangeAdd(node, start, end, ql, qr, delta):
    if disjoint: return
    if fully covered:
        apply(node, start, end, delta)
        return

    push(node, start, end)
    recurse into both children
    tree[node] = tree[leftChild] + tree[rightChild]
```

## 15.3 Fenwick Tree / Binary Indexed Tree

**Point add, prefix sum**

``` text
function add(index, delta):       // convert to 1-based index
    i = index + 1
    while i <= n:
        bit[i] += delta
        i += i AND (-i)

function prefixSum(index):
    i = index + 1
    sum = 0
    while i > 0:
        sum += bit[i]
        i -= i AND (-i)
    return sum

function rangeSum(left, right):
    return prefixSum(right) - prefixSum(left - 1)
```

## 15.4 Sparse Table --- Static Range Minimum Query

**Precondition:** no updates; idempotent operation such as min/max/gcd.

``` text
log[1] = 0
for i from 2 to n:
    log[i] = log[i / 2] + 1

st[0][i] = a[i]

for level from 1 while 2^level <= n:
    for i where i + 2^level <= n:
        st[level][i] = min(
            st[level - 1][i],
            st[level - 1][i + 2^(level - 1)]
        )

function rangeMin(l, r):
    k = log[r - l + 1]
    return min(st[k][l], st[k][r - 2^k + 1])
```

## 15.5 Ordered Set --- Floor and Ceiling

``` text
floor(x) = greatest stored value <= x
ceiling(x) = smallest stored value >= x
lower(x) = smallest stored value > x
higher(x) = greatest stored value < x
```

In Java, `TreeSet.floor`, `ceiling`, `higher`, and `lower` provide these
operations.

## 15.6 AVL / Red-Black Tree

**AVL high-level insertion**

``` text
insert key using ordinary BST insertion
update node height while returning up recursion
balance = height(left) - height(right)

if balance > 1:
    if key < node.left.key: rotateRight(node)             // LL
    else: node.left = rotateLeft(node.left); rotateRight(node) // LR

if balance < -1:
    if key > node.right.key: rotateLeft(node)             // RR
    else: node.right = rotateRight(node.right); rotateLeft(node) // RL

return balanced node
```

**Red-black tree:** use BST insertion, color the new node red, then
repair red-parent violations with recoloring and rotations; root is
black. In Java, prefer `TreeMap`/`TreeSet` unless implementing the data
structure is explicitly required.

## 15.7 Skip List

``` text
function search(target):
    node = head
    for level from highest down to 0:
        while node.next[level] exists and node.next[level].value < target:
            node = node.next[level]
    node = node.next[0]
    return node if node.value == target else NOT_FOUND

function insert(value):
    find predecessor at every level
    choose random height
    splice new node after each predecessor up to chosen height
```

Expected `O(log n)` search/insert/delete.

## 15.8 Dynamic Connectivity --- DSU

Use the Union-Find template in Graphs. For a sequence of edge additions,
union endpoints; `find(a) == find(b)` answers whether two nodes are
connected.

``` text
parent = array where parent[x] = x   // every node is its own set
rank   = array of zeros              // union by rank

function find(x):
    if parent[x] != x:
        parent[x] = find(parent[x])   // path compression
    return parent[x]

function union(a, b):
    ra = find(a)
    rb = find(b)
    if ra == rb: return               // already connected
    if rank[ra] < rank[rb]: swap(ra, rb)
    parent[rb] = ra
    if rank[ra] == rank[rb]: rank[ra] += 1

function connected(a, b):
    return find(a) == find(b)
```

------------------------------------------------------------------------

# 16. Pattern Recognition Quick Reference

| Problem wording / clue                              | Likely pattern                     |
|-----------------------------------------------------|------------------------------------|
| Sorted array, pair from both ends                   | Two pointers (opposite ends)       |
| Remove / compact / filter in-place                  | Two pointers (same direction)      |
| Three categories / pivot partition                  | Dutch National Flag                |
| Contiguous range of fixed length                    | Fixed sliding window               |
| Longest / shortest valid contiguous range           | Variable sliding window            |
| Repeated range sum                                  | Prefix sum                         |
| Count subarrays with target sum (incl. negatives)   | Prefix sum + HashMap               |
| Many range additions                                | Difference array                   |
| Maximum contiguous sum                              | Kadane                             |
| Values in `1..n`, missing / duplicate               | Cyclic sort / index placement      |
| Merge overlapping time ranges                       | Merge intervals                    |
| Nearest greater / smaller element                   | Monotonic stack                    |
| Maximum / minimum for each window                   | Monotonic deque                    |
| Pattern search in string                            | KMP / Rabin-Karp / Z               |
| Sorted search space                                 | Binary search                      |
| Minimum possible capacity / maximum feasible value  | Binary search on answer            |
| Kth smallest / largest                              | Quick select or heap               |
| Linked list cycle / middle                          | Fast and slow                      |
| Reverse list / sublist / groups                     | Linked-list reversal               |
| Nested brackets                                     | Stack                              |
| Tree levels                                         | BFS                                |
| Tree path / subtree property                        | DFS                                |
| Shortest path unweighted                            | BFS                                |
| Shortest path weighted nonnegative                  | Dijkstra                           |
| Negative edge weights                               | Bellman-Ford                       |
| Dependency ordering                                 | Topological sort                   |
| Connect components / MST                            | DSU                                |
| Generate all choices                                | Backtracking                       |
| Optimize overlapping subproblems                    | Dynamic programming                |
| Local choice with proof of optimality                | Greedy                             |
| Top K / streaming median                            | Heap                               |
| Prefix dictionary / word lookup                     | Trie                               |
| Range query + updates                               | Segment tree / Fenwick             |
| Static range min / max                              | Sparse table                       |

------------------------------------------------------------------------

# 17. Java Implementation Notes

1.  Use `long` for sums, products, prefix sums, path costs, and counts
    when `int` may overflow.
2.  Use `ArrayDeque` for stack/queue operations; avoid legacy `Stack` in
    new code.
3.  Use `PriorityQueue` for heaps. Reverse comparator for max-heap.
4.  Use `HashMap`/`HashSet` for expected constant-time lookup; implement
    correct `equals` and `hashCode` for custom keys.
5.  Use `TreeMap`/`TreeSet` for ordered operations such as
    floor/ceiling.
6.  Avoid recursive DFS on very deep graphs/trees if stack overflow is
    possible; use iterative traversal.
7.  For graph algorithms, clarify whether edges are directed,
    undirected, weighted, and whether negative weights exist.
8.  For binary search, calculate midpoint as
    `left + (right - left) / 2`.
9.  For comparator subtraction, use `Integer.compare(a, b)` rather than
    `a - b` to avoid overflow.
10. State whether interval endpoints are inclusive or exclusive.
11. State whether duplicate values are allowed and how ties are handled.
12. For in-place algorithms, specify whether the returned length defines
    the valid prefix.

------------------------------------------------------------------------

# 18. Final Interview Practice Checklist

For each pattern, do not move on until you can:

-   Explain the recognition clue in one sentence.
-   State the invariant.
-   Derive the pseudocode without looking.
-   Implement it in Java.
-   Explain time and space complexity.
-   Test empty, singleton, duplicate, sorted, reverse-sorted, and
    boundary cases.
-   Explain at least one alternative and why you chose this pattern.

**Suggested practice sequence:** arrays/strings â†’ hashing â†’ two pointers
â†’ sliding window â†’ prefix sum â†’ binary search â†’ linked lists â†’
stack/queue â†’ intervals â†’ trees â†’ heaps â†’ greedy â†’ backtracking â†’ graphs
â†’ DP â†’ tries â†’ advanced data structures.

**Important:** This handbook contains pattern templates and
representative problem templates for every named topic in the
classification. Some advanced topics (for example, red-black trees,
digit DP, and Eulerian paths) have multiple variants; learn the
invariant and adapt the template to the exact constraints rather than
treating one pseudocode outline as a universal implementation.
