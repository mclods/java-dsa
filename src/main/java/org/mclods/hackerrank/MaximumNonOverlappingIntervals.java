package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/maximum-non-overlapping-intervals/problem?isFullScreen=true
public class MaximumNonOverlappingIntervals {
    public static int maximizeNonOverlappingMeetings(List<List<Integer>> meetings) {
        if(meetings.isEmpty()) {
            return 0;
        }

        meetings.sort(Comparator
                .comparingInt((List<Integer> meeting) -> meeting.get(1))
                .thenComparingInt(meeting -> meeting.get(0))
        );

        int maxNonOverlappingMeetings = 1, currentEndTime = meetings.get(0).get(1);
        for(int i=1; i<meetings.size(); i++){
            int currMeetingStartTime = meetings.get(i).get(0), currMeetingEndTime = meetings.get(i).get(1);

            if(currMeetingStartTime >= currentEndTime) {
                ++maxNonOverlappingMeetings;
                currentEndTime = currMeetingEndTime;
            }
        }

        return maxNonOverlappingMeetings;
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());

        List<List<Integer>> meetings = new ArrayList<>(n);
        for(int i = 0; i < n; i++) {
            meetings.add(
                    Arrays.stream(br.readLine().split(" "))
                            .map(Integer::parseInt)
                            .toList()
            );
        }

        System.out.println(maximizeNonOverlappingMeetings(meetings));
    }
}
