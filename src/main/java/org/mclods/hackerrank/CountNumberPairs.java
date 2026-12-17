package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CountNumberPairs {
    public static int countAffordablePairs(List<Integer> prices, int budget) {
        if(prices.isEmpty()) {
            return 0;
        }

        int i=0, j=prices.size()-1, affordablePairs=0;

        while(prices.get(j) > budget && i < j) {
            j--;
        }

        while(i < j) {
            if(prices.get(i) + prices.get(j) <= budget) {
                affordablePairs += j-i;
                i++;
            } else {
                j--;
            }
        }

        return affordablePairs;
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        List<Integer> prices = new ArrayList<>(n);

        for(int i=0; i<n; i++) {
            prices.add(Integer.parseInt(br.readLine()));
        }

        int budget = Integer.parseInt(br.readLine());

        System.out.println(countAffordablePairs(prices, budget));
    }
}
