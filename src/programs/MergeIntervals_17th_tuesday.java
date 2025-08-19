package programs;

import java.util.Arrays;
import java.util.LinkedList;

public class MergeIntervals_17th_tuesday {

	 public static int[][] merge(int[][] intervals) {
	        // Sort intervals by their starting points
	        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

	        LinkedList<int[]> merged = new LinkedList<>();

	        for (int[] interval : intervals) {
	            // If the list is empty or if there's no overlap, add the interval
	            if (merged.isEmpty() || merged.getLast()[1] < interval[0]) {
	                merged.add(interval);
	            } else {
	                // If there's overlap, merge the intervals by updating the end time
	                merged.getLast()[1] = Math.max(merged.getLast()[1], interval[1]);
	            }
	        }

	        return merged.toArray(new int[merged.size()][]);
	    }

	    public static void main(String[] args) {
	        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
	        int[][] result = merge(intervals);

	        for (int[] interval : result) {
	            System.out.println("[" + interval[0] + ", " + interval[1] + "]");
	        }
	    }
}
