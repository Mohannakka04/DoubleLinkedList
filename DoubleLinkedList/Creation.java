package DoubleLinkedList;

import java.util.Scanner;

public class Creation {
    static class Node{
        int data;
        Node prev;
        Node next;
        Node(int value){
            data = value;
            prev = null;
            next = null;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int value = sc.nextInt();
        Node head = new Node(value);
        Node temp = head;
        for(int i=1;i<n;i++)
        {
            value = sc.nextInt();
            Node newNode = new Node(value);
            temp.next = newNode;
            newNode.prev = temp;
            temp = newNode;
        }
        temp = head;
        Node tail = temp;
        System.out.println("Forward link");
        while(temp!=null)
        {
            System.out.print(temp.data+" <-> ");
            tail = temp;
            temp = temp.next;
        }
        System.out.println("null");

        System.out.println("");
        System.out.println("BackTracking");
        temp = tail;
        while (temp!=null) {
            System.out.print(temp.data+" <-> ");
            temp = temp.prev;
        }
        System.out.println("null");

        sc.close();
    }
}