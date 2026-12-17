package org.mclods.hackerrank;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/remove-consecutive-duplicates-sorted-list/problem?isFullScreen=true
public class RemoveConsecutiveDuplicatesInSortedLinkedList {
    public static class SinglyLinkedListNode {
        int data;
        SinglyLinkedListNode next;

        SinglyLinkedListNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private static SinglyLinkedListNode insertLL(SinglyLinkedListNode head, int data) {
        if(head == null) {
            head = new SinglyLinkedListNode(data);
        } else {
            SinglyLinkedListNode end = head;

            while(end.next != null) {
                end = end.next;
            }

            end.next = new SinglyLinkedListNode(data);
        }

        return head;
    }

    private static void printLL(SinglyLinkedListNode head) {
        SinglyLinkedListNode current = head;

        while(current != null) {
            System.out.print(current.data + (current.next != null ? " -> " : ""));
            current = current.next;
        }
    }

    public static SinglyLinkedListNode deleteDuplicates(SinglyLinkedListNode head) {
        SinglyLinkedListNode prev = null, current = head;

        while(current != null) {
            if(prev != null && prev.data == current.data) {
                prev.next = current = current.next;
            } else {
                prev = current;
                current = current.next;
            }
        }

        return head;
    }

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        SinglyLinkedListNode head = null;

        for(int i=0; i<n; ++i) {
            head = insertLL(head, Integer.parseInt(br.readLine()));
        }

        head = deleteDuplicates(head);

        printLL(head);
    }
}
