package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/check-palindrome-filter-non-letters/problem?isFullScreen=true
public class CheckPalindromeFilteringNonLetters {
    static boolean isLetter(char c) {
        return c >= 'a' && c <= 'z' ||  c >= 'A' && c <= 'Z';
    }

    public static boolean isAlphabeticPalindrome(String code) {
        int start = 0, end = code.length() - 1;
        boolean result = true;

        while (start < end) {
            char startChar = code.charAt(start), endChar = code.charAt(end);

            if(!isLetter(startChar)) {
                start++;
            } else if(!isLetter(endChar)) {
                end--;
            } else if(Math.abs(startChar - endChar) == 32 || startChar == endChar) {
                start++;
                end--;
            } else {
                result = false;
                break;
            }
        }

        return result;
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String code = br.readLine();
        boolean output = isAlphabeticPalindrome(code);
        System.out.println(output ? 1 : 0);
    }
}
