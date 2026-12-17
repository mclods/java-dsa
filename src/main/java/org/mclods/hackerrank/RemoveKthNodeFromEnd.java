package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/one-pass-removal-kth-from-end/problem?isFullScreen=true
public class RemoveKthNodeFromEnd {
    public static class SinglyLinkedListNode {
        int data;
        SinglyLinkedListNode next;

        SinglyLinkedListNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private static SinglyLinkedListNode insertLL(SinglyLinkedListNode head, int data) {
        if (head == null) {
            head = new SinglyLinkedListNode(data);
        } else {
            SinglyLinkedListNode end = head;

            while (end.next != null) {
                end = end.next;
            }
            end.next = new SinglyLinkedListNode(data);
        }

        return head;
    }

    private static void printLL(SinglyLinkedListNode head) {
        SinglyLinkedListNode end = head;

        while (end != null) {
            System.out.print(end.data + (end.next != null ? " -> " : ""));
            end = end.next;
        }
        System.out.println();
    }

    public static SinglyLinkedListNode removeKthNodeFromEnd(SinglyLinkedListNode head, int k) {
        if (head == null) {
            return null;
        }

        // Using fast & slow pointers
        SinglyLinkedListNode fast = head, slow = head, slowPrev = null;

        // The gap between fast and slow pointer should be k+1 (as k starts from 0)
        int gap = 0;
        while (gap <= k && fast != null) {
            gap++;
            fast = fast.next;
        }

        if (gap > k) {
            if (fast == null) {
                head = head.next;
            } else {
                while (fast != null) {
                    slowPrev = slow;
                    slow = slow.next;
                    fast = fast.next;
                }

                slowPrev.next = slow.next;
            }
        }

        return head;
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        SinglyLinkedListNode head = null;

        for (int i = 0; i < n; ++i) {
            head = insertLL(head, Integer.parseInt(br.readLine()));
        }

        int k = Integer.parseInt(br.readLine());

        head = removeKthNodeFromEnd(head, k);
        printLL(head);
    }
}
