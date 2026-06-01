package org.example.DSAPatterns;


import org.example.LinkedListCustom;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class SlowAndFastPointers {

    public static void main(String[] args) {
        LinkedListCustom list = new LinkedListCustom();
        list.insert(5);
        list.insert(6);
        list.insert(1);
        list.insert(7);
        list.insert(8);
        list.traverse();
        findMiddleOfLinkedList(list.head);
        System.out.println(palindromeLinkedList(list.head));
//        CompletableFuture<?> fur = CompletableFuture.supplyAsync(()-> palindromeLinkedList(list.head.next)).ex
        isHappyNumber(4);
    }

    private static boolean palindromeLinkedList(LinkedListCustom.Node head) {

        //iterate till middle
        LinkedListCustom.Node slow = head;
        LinkedListCustom.Node fast = head;

        while (fast!=null && fast.next != null){
            slow = slow.next; //reached middle when loop ends
            fast = fast.next.next;
        }

        //reverse the linked list from middle (singly linked list) 1-2-3-2-1

        LinkedListCustom.Node prev = null;

        while (slow !=null){
            LinkedListCustom.Node next = slow;
            slow.next = prev;
            prev = slow;
            slow = next;
        }

        //now check if two address having same values
        LinkedListCustom.Node first = head;
        LinkedListCustom.Node second = prev;

        while (slow!=null){
            if (first.data != second.data){
                return false;
            }

            first = first.next;
            second = second.next;
        }

        return true;
    }

    private static void isHappyNumber(int n) {
        System.out.println("---------isHappyNumber");
        /*Happy Number: Determine if a number is "Happy" (reaches 1 after repeated sum of squares of digits).*/
        Set<Integer> seen = new HashSet<>();

        while (n!=1 && !seen.contains(n)){
            seen.add(n);
            n = getNext(n);
        }

        System.out.println(n == 1 ? "True": "False");
    }

    private static int getNext(int n) {
        int sum = 0;
        while (n!=0){
            int num = n % 10;
            sum += num * num;
            n = n/10;
        }
        return sum;
    }

    private static void findMiddleOfLinkedList(LinkedListCustom.Node head){
        System.out.println("--------SlowAndFastPointers.findMiddleOfLinkedList");
        /*Middle of the LinkedList: Find the middle node of a LinkedList.*/

        LinkedListCustom.Node slow = head;
        LinkedListCustom.Node fast = head;

        while (fast!=null && fast.next!=null){
            slow= fast.next;
            fast= fast.next.next;
        }

        System.out.println("Found mid node :: "+slow.data);
    }



    private static void findLinkedListCycle(LinkedListCustom.Node head){
        System.out.println("SlowAndFastPointers.findLinkedListCycle");
        /*LinkedList Cycle: Determine if a LinkedList has a cycle.*/

        LinkedListCustom.Node slow = head;
        LinkedListCustom.Node fast = head;

        while (fast!=null && fast.next!= null){
            slow = slow.next;
            fast = fast.next.next;

            if (slow==fast){
                System.out.println("TRUE");
                return;
            }
        }
        System.out.println("FALSE");
    }
}
