class Twitter {
    // map of user id to set of user ids for follow
    // each user has a max heap of tweets by id
    Map<Integer, Set<Integer>> followerMap;
    // TODO: test heap-per-user
    Map<Integer, List<Integer>> tweets;
    Map<Integer, Integer> tweetIdToCount;
    int tweetCount;

    public Twitter() {
        this.followerMap = new HashMap<>();
        this.tweets = new HashMap<>();
        this.tweetIdToCount = new HashMap<>();
        this.tweetCount = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        if (!tweets.containsKey(userId)) {
            tweets.put(userId, new ArrayList<>());
        }
        tweets.get(userId).add(tweetId);
        this.tweetIdToCount.put(tweetId, ++tweetCount);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        // find all heaps of user and who they are following
        // add to big heap
        // pop off at most 10
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> tweetIdToCount.get(b) - tweetIdToCount.get(a));
        for (int tweetId : tweets.getOrDefault(userId, new ArrayList<>())) {
            pq.add(tweetId);
        }
        for (int followerId : followerMap.getOrDefault(userId, new HashSet<>())) {
        for (int tweetId : tweets.getOrDefault(followerId, new ArrayList<>())) {
            pq.add(tweetId);
        }
        }
        int i = 0;
        List<Integer> result = new ArrayList<>();
        while (!pq.isEmpty() && i < 10) {
            result.add(pq.remove());
            i ++;
        }
        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        if (!followerMap.containsKey(followerId)) {
            followerMap.put(followerId, new HashSet<>());
        }
        followerMap.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (followerMap.containsKey(followerId)) followerMap.get(followerId).remove(followeeId);
    }
}
