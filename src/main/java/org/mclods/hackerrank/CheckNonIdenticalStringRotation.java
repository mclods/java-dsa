package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/check-non-identical-string-rotation/problem?isFullScreen=true
public class CheckNonIdenticalStringRotation {
    public static boolean isNonTrivialRotation(String s1, String s2) {
        if(s1.equals(s2) || s1.length() != s2.length()) {
            return false;
        }

        String s3 = s2 + s2;
        return s3.contains(s1);
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String s1 = br.readLine();
        String s2 = br.readLine();

        System.out.println(isNonTrivialRotation(s1, s2));
    }
}
