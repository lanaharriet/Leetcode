// Last updated: 12/28/2026, 12:06:11 PM
import java.util.*;

class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<Integer> boundaries = new ArrayList<>(buildings.length * 2);
        for (int[] b : buildings) {
            boundaries.add(b[0]);
            boundaries.add(b[1]);
        }
        Collections.sort(boundaries);

        // Max-heap stores pairs: [height, right_endpoint]
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        List<List<Integer>> result = new ArrayList<>();
        
        int bIdx = 0;
        int n = buildings.length;
        int prevMaxHeight = 0;

        for (int i = 0; i < boundaries.size(); i++) {
            int x = boundaries.get(i);
            
            // Skip duplicate x-coordinates
            if (i > 0 && x == boundaries.get(i - 1)) {
                continue;
            }

            // Add all buildings that start at or before x
            while (bIdx < n && buildings[bIdx][0] <= x) {
                maxHeap.offer(new int[]{buildings[bIdx][2], buildings[bIdx][1]});
                bIdx++;
            }

            // Lazy deletion: remove buildings that ended at or before x
            while (!maxHeap.isEmpty() && maxHeap.peek()[1] <= x) {
                maxHeap.poll();
            }

            int currMaxHeight = maxHeap.isEmpty() ? 0 : maxHeap.peek()[0];

            if (currMaxHeight != prevMaxHeight) {
                result.add(Arrays.asList(x, currMaxHeight));
                prevMaxHeight = currMaxHeight;
            }
        }

        return result;
    }
}