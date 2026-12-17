package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/find-smallest-missing-positive-integer/problem?isFullScreen=true
public class SmallestMissingPositiveInteger {
    public static int findSmallestMissingPositive(List<Integer> orderNumbers) {
        int currIndex =0;
        while(currIndex < orderNumbers.size()) {
            int curr =  orderNumbers.get(currIndex), expectedIndex = curr-1;

            if(currIndex == expectedIndex || expectedIndex < 0 || expectedIndex >= orderNumbers.size()) {
                currIndex++;
            } else {
                orderNumbers.set(currIndex, orderNumbers.get(expectedIndex));
                orderNumbers.set(expectedIndex, curr);
            }
        }

        int minMissingNum = 1;
        for(int i : orderNumbers) {
            if(i == minMissingNum) {
                minMissingNum++;
            } else {
                break;
            }
        }

        return minMissingNum;
    }

    public static void solution() throws IOException {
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
