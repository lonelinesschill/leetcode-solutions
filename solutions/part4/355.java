import java.util.*;

class Twitter {

    private static class Tweet {
        int id;
        int time;

        Tweet(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }

    private int time;
    private Map<Integer, List<Tweet>> tweets;
    private Map<Integer, Set<Integer>> follows;

    public Twitter() {
        time = 0;
        tweets = new HashMap<>();
        follows = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweets.putIfAbsent(userId, new ArrayList<>());
        tweets.get(userId).add(new Tweet(tweetId, time++));
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;

        follows.putIfAbsent(followerId, new HashSet<>());
        follows.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (follows.containsKey(followerId)) {
            follows.get(followerId).remove(followeeId);
        }
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> result = new ArrayList<>();

        Set<Integer> followees = follows.getOrDefault(userId, new HashSet<>());
        followees.add(userId);

        PriorityQueue<Tweet> pq = new PriorityQueue<>(
            (a, b) -> b.time - a.time
        );

        for (int uid : followees) {
            List<Tweet> list = tweets.get(uid);
            if (list != null) {
                pq.addAll(list);
            }
        }

        int count = 0;
        while (!pq.isEmpty() && count < 10) {
            result.add(pq.poll().id);
            count++;
        }

        return result;
    }
}