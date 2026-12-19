// Problem: Accounts Merge (LeetCode 721)
// Link: https://leetcode.com/problems/accounts-merge/
// Idea: Union-Find over email addresses; union emails sharing an account
// name. Then group emails by root, prepend the account name. O(E a).

import java.util.*;

public class AccountsMerge {

    static class DSU {
        Map<String, String> parent = new HashMap<>();
        String find(String x) {
            parent.putIfAbsent(x, x);
            while (!parent.get(x).equals(x)) {
                parent.put(x, parent.get(parent.get(x)));
                x = parent.get(x);
            }
            return x;
        }
        void union(String a, String b) {
            String ra = find(a), rb = find(b);
            if (!ra.equals(rb)) parent.put(ra, rb);
        }
    }

    public static List<List<String>> accountsMerge(List<List<String>> accounts) {
        DSU dsu = new DSU();
        Map<String, String> emailToName = new HashMap<>();
        for (List<String> acc : accounts) {
            String name = acc.get(0);
            for (int i = 1; i < acc.size(); i++) {
                emailToName.put(acc.get(i), name);
                dsu.union(acc.get(1), acc.get(i));
            }
        }
        // group emails by root
        Map<String, List<String>> groups = new HashMap<>();
        for (String email : emailToName.keySet()) {
            groups.computeIfAbsent(dsu.find(email), k -> new ArrayList<>()).add(email);
        }
        List<List<String>> res = new ArrayList<>();
        for (List<String> emails : groups.values()) {
            emails.sort(String::compareTo); // deterministic
            List<String> group = new ArrayList<>();
            group.add(emailToName.get(emails.get(0)));
            group.addAll(emails);
            res.add(group);
        }
        return res;
    }

    public static void main(String[] args) {
        List<List<String>> accounts = Arrays.asList(
            Arrays.asList("John","john96@mail.com","john32@mail.com"),
            Arrays.asList("John","john16@mail.com"),
            Arrays.asList("John","john24@mail.com","john16@mail.com"),
            Arrays.asList("Mary","mary@mail.com"),
            Arrays.asList("John","john@mail.com","john16@mail.com")
        );
        System.out.println(accountsMerge(accounts));
        // [[John, john, john16, john24, john32, john96], [Mary, mary]]
    }
}
