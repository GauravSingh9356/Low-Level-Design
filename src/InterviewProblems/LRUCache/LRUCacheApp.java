package InterviewProblems.LRUCache;


import java.util.ArrayList;
import java.util.List;

public class LRUCacheApp {

    public static List<Integer> lruCacheDemo(int capacity, List<List<String>>operations) {
        Cache cache = new LRUCache(capacity);
        List<Integer> results = new ArrayList<>();

        for (List<String> op: operations) {
            if (op == null || op.isEmpty()) continue;

            String action = op.get(0);
            if ("get".equals(action) && op.size() >= 2) {
                int key = Integer.parseInt(op.get(1));
                results.add(cache.get(key));
            } else if ("put".equals(action) && op.size() >= 3) {
                int key = Integer.parseInt(op.get(1));
                int value = Integer.parseInt(op.get(2));
                cache.put(key, value);
            }
        }

        return results;
    }
    private static void runLruCacheCaller() {
        List<List<String>> operations = List.of(
                List.of("put", "1", "1"),
                List.of("put", "2", "2"),
                List.of("get", "1"),
                List.of("put", "3", "3"),
                List.of("get", "2"),
                List.of("put", "4", "4"),
                List.of("get", "1"),
                List.of("get", "3"),
                List.of("get", "4")
        );

        List<Integer> results = lruCacheDemo(2, operations);
        for (int val : results) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        runLruCacheCaller();
    }
}
