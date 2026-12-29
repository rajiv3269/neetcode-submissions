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
    public int minMeetingRooms(List<Interval> intervals) {
        // intuitive
        // we do not have to bother which meeting starts and ends in particular. think about room
        // perspective self analogy: -> les say I have a meeting room M1 meeting schedule1 -> 9:00
        // to 10:AM meetiing schedule2 -> 11:00 to 12:AM ? can we schedule this in M1? yes because
        // start of one meeting < end of any other means new meeting room the moment start > end
        // this means meeting has already ended so we do not need a room for this schedule this room
        // is free for other schedule
        // get a 2 pointer approach
        int start[] = new int[intervals.size()];
        int end[] = new int[intervals.size()];

        for (int i = 0; i < intervals.size(); i++) {
            start[i] = intervals.get(i).start;
            end[i] = intervals.get(i).end;
        }
        Arrays.sort(start);
        Arrays.sort(end);
        System.out.println(Arrays.toString(start));
        System.out.println(end);
        System.out.println(Arrays.toString(end));

        int l = 0;
        int r = 0;
        int res = 0;
        int roomCount = 0;
        while (l < intervals.size()) {
            if (start[l] < end[r]) {
                // active meeting need a room
                roomCount++;
                l++;
            } else {
                // meeeting invalid or ended
                roomCount--;
                r++;
            }
            res = Math.max(res, roomCount);
        }

        return res;
    }
}
