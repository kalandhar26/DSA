// Problem: Design Twitter (LeetCode 355)
// Link: https://leetcode.com/problems/design-twitter/
// Idea: Each user has a tweet list (newest first, global timestamp order).
// getNewsFeed merges followees' tweets by timestamp, takes 10. postTweet/follow/
// unfollow update maps. O(F log F) per feed with a heap or sort.

import java.util.*;

public class DesignTwitter {

    static class Tweet {
        int id, time;
        Tweet(int id, int time) { this.id = id; this.time = time; }
    }

    private int timestamp = 0;
    private Map<Integer, List<Tweet>> tweets;   // userId -> tweets (newest first)
    private Map<Integer, Set<Integer>> follows; // userId -> followees (incl self)

    public DesignTwitter() {
        tweets = new HashMap<>();
        follows = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<>())
              .add(0, new Tweet(tweetId, timestamp++)); // prepend = newest first
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Tweet> all = new ArrayList<>(tweets.getOrDefault(userId, Collections.emptyList()));
        for (int fid : follows.getOrDefault(userId, Collections.emptySet())) {
            all.addAll(tweets.getOrDefault(fid, Collections.emptyList()));
        }
        all.sort((a, b) -> b.time - a.time);
        List<Integer> feed = new ArrayList<>();
        for (int i = 0; i < Math.min(10, all.size()); i++) feed.add(all.get(i).id);
        return feed;
    }

    public void follow(int followerId, int followeeId) {
        follows.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> s = follows.get(followerId);
        if (s != null) s.remove(followeeId);
    }

    public static void main(String[] args) {
        DesignTwitter t = new DesignTwitter();
        t.postTweet(1, 5);
        System.out.println(t.getNewsFeed(1)); // [5]
        t.follow(1, 2);
        t.postTweet(2, 6);
        System.out.println(t.getNewsFeed(1)); // [6,5]
        t.postTweet(1, 7);
        System.out.println(t.getNewsFeed(1)); // [7,6,5]
        t.unfollow(1, 2);
        System.out.println(t.getNewsFeed(1)); // [7,5]
    }
}
