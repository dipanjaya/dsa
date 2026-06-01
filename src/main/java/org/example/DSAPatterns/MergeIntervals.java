package org.example.DSAPatterns;

import java.util.*;
import java.util.stream.Collectors;

public class MergeIntervals {
    public static void main(String[] args) {
        int[][] intervals = {
                {1, 3},
                {2, 6},
                {8, 10},
                {15, 18}
        };
        mergeIntervals(intervals);

        int[][] arr = {{1, 4}, {5, 6}, {7, 9}};
        System.out.println(conflictingAppointments(arr));

        insertInterval(arr, new int[]{5, 10});

        int[][] A = {{1, 3}, {5, 6}};
        int[][] B = {{2, 3}, {5, 7}};
        findIntervalIntersection(A, B);

        findMinimumMeetingRoomRequires(new int[][]{{1, 4}, {2, 5}, {7, 9}});

/*        int[][][] empsTime = {
                {{1, 3}, {6, 7}},
                {{2, 4}},
                {{2, 5}, {9, 12}}};*/
        List<List<Interval>> empsTime = new ArrayList<>();

        empsTime.add(Arrays.asList(
                new Interval(1, 3),
                new Interval(6, 7)
        ));

        empsTime.add(Arrays.asList(
                new Interval(2, 4)
        ));

        empsTime.add(Arrays.asList(
                new Interval(2, 5),
                new Interval(9, 12)
        ));

        employeesFreeTime(empsTime);
    }

    private static void employeesFreeTime(List<List<Interval>> empsTime) {
        System.out.println("------------->MergeIntervals.employeesFreeTime");
/*        List<List<int[]>> intervals = Arrays.stream(empsTime)
                .map(employee -> Arrays.stream(employee).collect(Collectors.toList()))
                .toList();*/

        /*Phase -1 -> flatten the intervals into one single list - use either addAll() function or use stream */
        List<Interval> allIntervals = empsTime.stream().flatMap(List::stream).toList();

        /*Phase - 2 ->  sort them by their first value below stream or ->  allIntervals.sort((a, b) -> a.start - b.start); */
        allIntervals = allIntervals.stream().sorted(Comparator.comparing(Interval::getStart)).toList();

        /*Phase -3 -> merge the intervals so we will get a finalised overlapped occupied times of employee*/
        List<Interval> merged = new ArrayList<>();

        Interval current = allIntervals.get(0);
        for (int i = 1; i < allIntervals.size(); i++) {
            Interval next = allIntervals.get(i);
            if (next.getStart() <= current.getEnd()){
                int maxEnd = Math.max(current.getEnd(), next.getEnd());
                current.setEnd(maxEnd);
            }else {
                merged.add(current);
                current = next;
            }
        }
        merged.add(current);

        /*Phase - 4 -> now find the gap*/
        List<Interval> freeSlots = new ArrayList<>();
        for (int i = 1; i < merged.size(); i++) {
            int currentStart = merged.get(i).getStart();
            int prevEnd = merged.get(i-1).getEnd();
            if ( currentStart > prevEnd){
                Interval interval = new Interval(prevEnd, currentStart);
                freeSlots.add(interval);
            }
        }

        System.out.println(freeSlots);
    }

    private static void findMinimumMeetingRoomRequires(int[][] intervals) {
        System.out.println("------------------->MergeIntervals.findMinimumMeetingRoomRequires");
        if (intervals.length < 1) System.out.println(1);
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));
        for (int[] interval : intervals) {
            if (!minHeap.isEmpty() && interval[0] >= minHeap.peek()) {
                minHeap.poll();
            }
            minHeap.offer(interval[1]);
        }
        System.out.println(minHeap.size());

        /*Algorithm-> PriorityQueue always stores in ascending/natural, poll ->removes, peek-> gets the top value, offer-> inserts
         * 1. first sort it
         * 2. Then iterate and insert the interval end value, cause we need to check the current mtng start time is more/ahead of last mtng.
         * 3. if yes then remove, we don't need extra room that can be used
         * */
    }

    private static void findIntervalIntersection(int[][] a, int[][] b) {
        System.out.println("-------->MergeIntervals.findIntervalIntersection");
        /*if not sorted then sort each 2-dimensional array*/

        int i = 0, j = 0;
        List<int[]> res = new ArrayList<>();

        //two pointer since we have two arrays as input
        while (i < a.length && j < b.length) {
            int start = Math.max(a[i][0], b[j][0]); //to find the intersection where it started we need to find the max in first element in two array's intervals
            int end = Math.min(a[i][1], b[j][1]); //same here find the min in two ends

            //here if start is less than end then only store them
            if (start <= end) {
                res.add(new int[]{start, end});
            }

            //increment the one interval which is already over -> we can do it by checking both interval's end
            if (a[i][1] < b[j][1]) {
                i++;
            } else {
                j++;
            }
        }

        for (int[] arr : res) {
            System.out.print(Arrays.toString(arr));
        }
        System.out.println();

    }

    private static void insertInterval(int[][] arr, int[] newInterval) {
        System.out.println("MergeIntervals.insertInterval");
        List<int[]> res = new ArrayList<>();
        int i = 0;

        //phase 1- add intervals less than the new interval by checking the last element of last interval with first element of new interval
        while (i < arr.length && arr[i][1] < newInterval[0]) {
            res.add(arr[i++]);
        }

        //phase 2 - merge the intervals -> check starting point of last interval with ending point of new interval whether the next interval is
        //overlapping or not
        while (i < arr.length && arr[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(arr[i][0], newInterval[0]);
            newInterval[1] = Math.max(arr[i][1], newInterval[1]);
            i++;
        }
        res.add(newInterval); //add the new interval in very next index or in list

        //phase 3 - add rest of the element
        while (i < arr.length) {
            res.add(arr[i++]);
        }

        res.forEach(ints -> System.out.print(Arrays.toString(ints)));
        System.out.println();
    }

    private static boolean conflictingAppointments(int[][] arr) {
        if (arr.length <= 1) return false;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i][0] < arr[i - 1][1]) {
                return false;
            }
        }
        return true;
    }

    private static void mergeIntervals(int[][] intervals) {
        if (intervals.length < 1) {
            for (int[] interval : intervals) {
                System.out.println(Arrays.toString(interval));
            }
        }

        Arrays.sort(intervals, Comparator.comparingInt(i->i[0]));
        int[] current = intervals[0];
        List<int[]> res = new ArrayList<>();

        for (int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];

            if (next[0] <= current[1]) {
                current[1] = Math.max(current[1], next[1]);
            } else {
                res.add(current);
                current = next;
            }
        }

        res.add(current);

        for (int[] interval : res) {
            System.out.print(Arrays.toString(interval));
        }
        System.out.println();
    }
}

class Interval {
    int start;
    int end;

    public Interval(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public void setStart(int start) {
        this.start = start;
    }

    public int getEnd() {
        return end;
    }

    public void setEnd(int end) {
        this.end = end;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Interval.class.getSimpleName() + "[", "]")
                .add("start=" + start)
                .add("end=" + end)
                .toString();
    }
}
