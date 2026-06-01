package org.example;

public class LinkedListCustom {

    public Node head;

    public void insert(int data){
        Node newNode = new Node(data);

        if (head==null){
            head=newNode;
            return;
        }

        Node tmp = head ;
        while(tmp.next!=null){
            tmp=tmp.next;
        }
        tmp.next=newNode;
    }

    public void traverse(){
        Node tmp = head;
        while (tmp.next!=null){
            System.out.println(tmp.data + " ");
            tmp = tmp.next;
        }
    }

    Node reverse(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node next = curr.next; // 1. store next
            curr.next = prev;      // 2. reverse link
            prev = curr;           // 3. move prev
            curr = next;           // 4. move curr
        }

        return prev; // new head
    }

    public class Node{
        public int data;
        public Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

}
