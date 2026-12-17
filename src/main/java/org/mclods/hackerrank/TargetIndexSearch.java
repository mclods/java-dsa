package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class TargetIndexSearch {
    private static int findIndex(List<Integer> nums, int target, int start, int end) {
        if(start > end) {
            return -1;
        }

        int mid = (start + end) / 2;
        if(target == nums.get(mid)) {
            return mid;
        } else if(target < nums.get(mid)) {
            return findIndex(nums, target, start, mid - 1);
        } else {
            return findIndex(nums, target, mid + 1, end);
        }
    }

    public static int binarySearch(List<Integer> nums, int target) {
        return findIndex(nums, target, 0, nums.size() - 1);
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        List<Integer> nums = new ArrayList<>(n);
        for(int i = 0; i < n; i++) {
            nums.add(Integer.parseInt(br.readLine()));
        }

        int target = Integer.parseInt(br.readLine());
        System.out.println(binarySearch(nums, target));
    }
}
