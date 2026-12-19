// Problem: Time Based Key-Value Store (LeetCode 981)
// Link: https://leetcode.com/problems/time-based-key-value-store/
// Idea: Map key -> sorted list of (timestamp, value). set() appends (timestamps
// increase). get() binary-searches the largest timestamp <= given. O(log T).

import java.util.*;

public class TimeBasedKeyValueStore {

    static class Pair {
        int time;
        String value;
        Pair(int t, String v) { time = t; value = v; }
    }

    private Map<String, List<Pair>> map;

    public TimeBasedKeyValueStore() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Pair> list = map.get(key);
        if (list == null) return "";
        int lo = 0, hi = list.size() - 1, ans = -1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (list.get(mid).time <= timestamp) {
                ans = mid;
                lo = mid + 1;
            } else hi = mid - 1;
        }
        return ans == -1 ? "" : list.get(ans).value;
    }

    public static void main(String[] args) {
        TimeBasedKeyValueStore tb = new TimeBasedKeyValueStore();
        tb.set("foo", "bar", 1);
        System.out.println(tb.get("foo", 1));  // "bar"
        System.out.println(tb.get("foo", 3));  // "bar"
        tb.set("foo", "bar2", 4);
        System.out.println(tb.get("foo", 4));  // "bar2"
        System.out.println(tb.get("foo", 5));  // "bar2"
    }
}
