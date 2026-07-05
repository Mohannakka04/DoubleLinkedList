package DoubleLinkedList;

import java.util.Scanner;

public class Insertion {
    static class Node{
        int data;
        Node next;
        Node prev;
        Node(int value)
        {
            data = value;
            next = null;
            prev = null;
        }
    }
    static Node insertAtBeginning(Node head,int value)
    {
        Node newNode = new Node(value);
        if(head!=null)
        {
            newNode.next = head;
            head.prev = newNode;
        }
        head = newNode;

        return newNode;
    }
    static Node insertAtEnd(Node head,int value)
    {
        Node newNode = new Node(value);

        if(head==null)
            return newNode;

        Node temp = head;
        while(temp.next!=null)
            temp = temp.next;

        newNode.prev = temp;
        temp.next = newNode;

        return head;
    }
    static Node insertAtPosition(Node head,int value,int pos)
    {
        if(pos==1)
            return insertAtBeginning(head, value);
        
        Node temp = head;
        
        for(int i=1;i<pos-1 && temp!=null;i++)
        {
            temp = temp.next;
        }
        if(temp==null)
            return head;
        
        Node newNode = new Node(value);

        newNode.prev = temp;
        newNode.next = temp.next;

        if(temp.next!=null)
            temp.next.prev = newNode;
        
        temp.next = newNode;

        return head;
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

        int pos = sc.nextInt();
        int newValue = sc.nextInt();

        head = insertAtPosition(head, newValue, pos);

        System.out.println("Forward Tracking");
        temp = head;
        Node tail = head;
        while(temp!=null)
        {
            System.out.print(temp.data+" <-> ");
            tail = temp;
            temp = temp.next;
        }
        System.out.println("null");

        System.out.println("BackWard Tracking");
        temp = tail;
        while (temp!=null) {
            System.out.print(temp.data+"<->");
            temp = temp.prev;
        }
        System.out.println("null");

        sc.close();
    }
}
