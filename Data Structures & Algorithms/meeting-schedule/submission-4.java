/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        if (intervals.size() == 0 || intervals.size() == 1) return true;
        Interval first;
        Interval second;
        for (int i = 0; i < intervals.size(); i++) {
            for (int b = i + 1; b < intervals.size(); b++) {
                if (intervals.get(i).start < intervals.get(b).start) {
                    first = intervals.get(i);
                    second = intervals.get(b);
                } else {
                    first = intervals.get(b);
                    second = intervals.get(i);
                }
                if (first.end > second.start) {
                    return false;
                }
            }
        }
        return true;
    }
}
