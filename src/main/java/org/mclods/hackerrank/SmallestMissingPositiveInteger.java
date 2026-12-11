package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/find-smallest-missing-positive-integer/problem?isFullScreen=true
public class SmallestMissingPositiveInteger {
    public static int findSmallestMissingPositive(List<Integer> orderNumbers) {
        int left = Integer.MAX_VALUE, right = Integer.MAX_VALUE;

        for(int i :  orderNumbers) {
            if(i <= 0) {
                continue;
            }

            int iLeft = i - 1, iRight = i + 1;
            if(i == left) {
                left = iLeft;
            } else if(i == right) {
                right = iRight;
            } else {
                left = Math.min(left, iLeft);
                right = Math.min(right, iRight);
            }
        }

        int res = left == 0 ? right : Math.min(left, 1);
        return res == Integer.MAX_VALUE ? 1 : res;
    }

    public static void run() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        List<Integer> orderNumbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            orderNumbers.add(Integer.parseInt(br.readLine()));
        }

        int output = findSmallestMissingPositive(orderNumbers);
        System.out.println(output);
    }
}
