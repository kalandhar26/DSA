// Problem: Reconstruct Itinerary (LeetCode 332)
// Link: https://leetcode.com/problems/reconstruct-itinerary/
// Idea: Eulerian path in a directed multigraph. Hierholzer's algorithm:
// DFS each airport; when stuck, prepend it to the answer — produces the
// itinerary in reverse. Sort adjacency lists so "JFK" comes first on ties.
// O(E log E).

import java.util.*;

public class ReconstructItinerary {

    public static List<String> findItinerary(List<List<String>> tickets) {
        Map<String, List<String>> graph = new HashMap<>();
        for (List<String> t : tickets) {
            graph.computeIfAbsent(t.get(0), k -> new ArrayList<>()).add(t.get(1));
        }
        for (List<String> dests : graph.values()) Collections.sort(dests);
        LinkedList<String> res = new LinkedList<>();
        dfs("JFK", graph, res);
        return res;
    }

    private static void dfs(String airport, Map<String, List<String>> graph,
                            LinkedList<String> res) {
        List<String> dests = graph.get(airport);
        while (dests != null && !dests.isEmpty()) {
            dfs(dests.remove(0), graph, res);
        }
        res.addFirst(airport);
    }

    public static void main(String[] args) {
        List<List<String>> tickets = Arrays.asList(
            Arrays.asList("MUC","LHR"),
            Arrays.asList("JFK","MUC"),
            Arrays.asList("SFO","SJC"),
            Arrays.asList("LHR","SFO")
        );
        System.out.println(findItinerary(tickets));
        // [JFK, MUC, LHR, SFO, SJC]
    }
}
