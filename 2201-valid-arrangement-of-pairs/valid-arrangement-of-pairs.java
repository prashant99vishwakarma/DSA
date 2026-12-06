
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).addLast(p[1]);

            outdegree.put(p[0], outdegree.getOrDefault(p[0], 0) + 1);
            indegree.put(p[1], indegree.getOrDefault(p[1], 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {
            if (outdegree.get(node) - indegree.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (adj.containsKey(node) && !adj.get(node).isEmpty()) {
                stack.push(adj.get(node).removeLast());
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}
