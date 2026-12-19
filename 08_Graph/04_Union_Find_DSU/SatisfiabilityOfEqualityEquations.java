// Problem: Satisfiability Of Equality Equations (LeetCode 990)
// Link: https://leetcode.com/problems/satisfiability-of-equality-equations/
// Idea: Union-Find. First union all "a==b" pairs; then check every "a!=b"
// — if endpoints share a root, contradiction. O(E a).

import java.util.*;

public class SatisfiabilityOfEqualityEquations {

    static class DSU {
        int[] parent;
        DSU() { parent = new int[26]; for (int i = 0; i < 26; i++) parent[i] = i; }
        int find(int x) {
            while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; }
            return x;
        }
        void union(int a, int b) { parent[find(b)] = find(a); }
    }

    public static boolean equationsPossible(String[] equations) {
        DSU dsu = new DSU();
        // union equalities first
        for (String eq : equations) {
            if (eq.charAt(1) == '=') dsu.union(eq.charAt(0) - 'a', eq.charAt(3) - 'a');
        }
        // verify disequalities
        for (String eq : equations) {
            if (eq.charAt(1) == '!' && dsu.find(eq.charAt(0) - 'a') == dsu.find(eq.charAt(3) - 'a'))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(equationsPossible(new String[]{"a==b","b!=a"})); // false
        System.out.println(equationsPossible(new String[]{"a==b","b==a"}));   // true
        System.out.println(equationsPossible(new String[]{"a==b","b!=c","c==a"})); // false
        System.out.println(equationsPossible(new String[]{"c==c","b==d","d==c"})); // true
    }
}
