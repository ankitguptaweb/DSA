

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> res = new ArrayList<>();

        int start = newInterval[0];
        int end = newInterval[1];

        boolean insert = false;
int n = intervals.length;

        for (int i = 0; i < n; i++) {
// Case 1: Current interval comes before newInterval
            if (intervals[i][1] < start) {

                res.add(intervals[i]);}
// Case 2: Current interval comes after newInterval
            else if (intervals[i][0] > end) {

                if (insert == false) {
                    res.add(new int[]{start, end});
                    insert = true;
                }

                res.add(intervals[i]);

            }

            // Case 3: Overlapping intervals
            else {

                start = Math.min(start, intervals[i][0]);
                end = Math.max(end, intervals[i][1]);

            }
        }

        // If newInterval was not inserted yet
        if (insert == false) {
            res.add(new int[]{start, end});
        }

        return res.toArray(new int[res.size()][]);
    }
}
