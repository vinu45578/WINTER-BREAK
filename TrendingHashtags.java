
import java.util.*;

class TrendingHashtags {

    static class Post {
        long timestamp;
        String content;

        Post(long timestamp, String content) {
            this.timestamp = timestamp;
            this.content = content;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Queue<Post> posts = new LinkedList<>();
        HashMap<String, Integer> freq = new HashMap<>();

        long window = 60; // 60 minutes

        System.out.print("Enter number of posts: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter timestamp (minutes): ");
            long time = sc.nextLong();
            sc.nextLine();

            System.out.print("Enter post: ");
            String content = sc.nextLine();

            // Remove expired posts
            while (!posts.isEmpty() &&
                   time - posts.peek().timestamp >= window) {

                Post old = posts.poll();

                String[] tags = old.content.split("\\s+");

                for (String tag : tags) {
                    if (tag.startsWith("#")) {
                        freq.put(tag,
                            freq.get(tag) - 1);

                        if (freq.get(tag) == 0) {
                            freq.remove(tag);
                        }
                    }
                }
            }

            // Store new post
            posts.add(new Post(time, content));

            // Extract hashtags
            String[] words = content.split("\\s+");

            for (String word : words) {
                if (word.startsWith("#") && word.length() > 1) {
                    freq.put(word,
                        freq.getOrDefault(word, 0) + 1);
                }
            }

            // Display top 5 trending hashtags
            System.out.println("\nTop Trending Hashtags:");

            freq.entrySet()
                .stream()
                .sorted((a, b) ->
                    b.getValue().compareTo(a.getValue()))
                .limit(5)
                .forEach(e ->
                    System.out.println(
                        e.getKey() + " : " + e.getValue()
                    )
                );

            System.out.println("----------------------");
        }

        sc.close();
    }
}
