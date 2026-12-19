// Problem: Find The Town Judge (LeetCode 997)
// Link: https://leetcode.com/problems/find-the-town-judge/
// Idea: Judge trusts nobody and is trusted by everyone else. Track
// trustCount[i] = times i is trusted; also flag who trusts others.
// Judge = node trusted n-1 times who trusts no one. O(n).

public class FindTheTownJudge {

    public static int findJudge(int n, int[][] trust) {
        int[] trusted = new int[n + 1];
        boolean[] trustsSomeone = new boolean[n + 1];
        for (int[] t : trust) {
            trusted[t[1]]++;
            trustsSomeone[t[0]] = true;
        }
        for (int i = 1; i <= n; i++)
            if (trusted[i] == n - 1 && !trustsSomeone[i]) return i;
        return -1;
    }

    public static void main(String[] args) {
        int[][] t = {{1,3},{2,3}};
        System.out.println(findJudge(3, t)); // 3
        int[][] t2 = {{1,3},{2,3},{3,1}};
        System.out.println(findJudge(3, t2)); // -1
    }
}
