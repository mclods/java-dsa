package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/min-tracking-stack/problem?isFullScreen=true
public class MinTrackingStack {
    private static class Stack {
        // Create 2 Stacks:
        // One For Storing Inputs
        // Another for storing min element indexes (not elements) such that the top of that stack is always the min element index present in the original stack
        private final int[] stack, minIndexStack;
        private final int size;
        private int stackTop, minIndexStackTop;

        Stack(int size) {
            this.size = size;
            stack = new int[size];
            minIndexStack = new int[size];
            stackTop = minIndexStackTop = -1;
        }

        void push(int x) {
            if(stackTop < size-1) {
                stack[++stackTop] = x;
                pushMinIndexStack();
            }
        }

        void pop() {
            if(stackTop > -1) {
                stackTop--;
                popMinIndexStack();
            }
        }

        int top() {
            // No checks are needed as the stack will not overflow or underflow
            return stack[stackTop];
        }

        int getMin() {
            // No checks are needed as the stack will not overflow or underflow
            return stack[minIndexStack[minIndexStackTop]];
        }

        private void pushMinIndexStack() {
            if(minIndexStackTop < size-1) {
                if(minIndexStackTop == -1 || top() < getMin()) {
                    minIndexStack[++minIndexStackTop] = stackTop;
                }
            }
        }

        private void popMinIndexStack() {
            if(minIndexStackTop > -1) {
                if(minIndexStack[minIndexStackTop] == stackTop+1) {
                    --minIndexStackTop;
                }
            }
        }
    }

    public static List<Integer> processCouponStackOperations(List<String> operations) {
        List<Integer> outputs = new ArrayList<>();
        Stack stack = new Stack(operations.size());

        for(String operation : operations) {
            if(operation.startsWith("push")) {
                int  x = Integer.parseInt(operation.substring(5));
                stack.push(x);
            } else if(operation.equals("pop")) {
                stack.pop();
            } else if(operation.equals("top")) {
                outputs.add(stack.top());
            } else {
                outputs.add(stack.getMin());
            }
        }

        return outputs;
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        List<String> operations = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            operations.add(br.readLine());
        }

        List<Integer> outputs = processCouponStackOperations(operations);
        for(int i : outputs) {
            System.out.println(i);
        }
    }
}
