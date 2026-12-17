package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/count-elements-greater-than-previous-average/problem?isFullScreen=true
public class CountElementsGreaterThanPreviousAverage {
    public static int countResponseTimeRegressions(List<Integer> responseTimes) {
        int count = 0;
        long prevSum = responseTimes.isEmpty() ? 0 : responseTimes.get(0);

        for(int i=1; i<responseTimes.size(); i++){
            if(prevSum < (long) responseTimes.get(i) * i) {
                count++;
            }

            prevSum += responseTimes.get(i);
        }

        return count;
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        List<Integer> responseTimes = new ArrayList<>(n);

        for(int i = 0; i < n; i++) {
            responseTimes.add(Integer.parseInt(br.readLine()));
        }

        int output = countResponseTimeRegressions(responseTimes);
        System.out.println(output);
    }
}
