package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/first-occurrence-in-event-code-log/problem?isFullScreen=true
public class FindFirstOccurrence {
    private static int firstIndex(List<Integer> nums, int target, int firstIndex, int start, int end) {
        if(start > end) {
            return firstIndex;
        }

        int mid = (start + end) / 2;
        if(target == nums.get(mid)) {
            return firstIndex(nums, target, mid, start, mid-1);
        } else if(target < nums.get(mid)) {
            return firstIndex(nums, target, firstIndex, start, mid-1);
        } else {
            return firstIndex(nums, target, firstIndex, mid+1, end);
        }
    }

    public static int findFirstOccurrence(List<Integer> nums, int target) {
        return firstIndex(nums, target, -1, 0, nums.size()-1);
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        List<Integer> nums = new ArrayList<>(n);
        for(int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(br.readLine()));
        }

        int target = Integer.parseInt(br.readLine());

        System.out.println(findFirstOccurrence(nums, target));
    }
}
