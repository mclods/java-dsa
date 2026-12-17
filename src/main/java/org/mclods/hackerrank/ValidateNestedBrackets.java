package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/validate-properly-nested-brackets/problem?isFullScreen=true
public class ValidateNestedBrackets {
    public static boolean areBracketsProperlyMatched(String codeSnippet) {
        boolean result = true;
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> braceMap = new HashMap<>(
                Map.of(
                        '(', ')',
                        '{', '}',
                        '[', ']'
                )
        );

        for(int i=0; i<codeSnippet.length(); i++) {
            char c = codeSnippet.charAt(i);

            if(c == '(' || c == '{' ||  c == '[') {
                stack.push(c);
            } else if(c == ')' || c == '}' || c == ']') {
                if(stack.isEmpty() || braceMap.get(stack.pop()) != c) {
                    result = false;
                    break;
                }
            }
        }

        if(!stack.isEmpty()) {
            result = false;
        }

        return result;
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String codeSnippet = br.readLine();
        System.out.println(areBracketsProperlyMatched(codeSnippet));
    }
}
