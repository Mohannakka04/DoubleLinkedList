package DoubleLinkedList;

import java.util.Scanner;

public class Delection {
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
    static Node deleteNode(Node head,int value)
    {
        if(head==null)
        {
            return null;
        }
        
        // delete head
        if(head.data==value)
        {
            head = head.next;
            if(head!=null)
            {
                head.prev = null;
            }
            return head;
        }
        
        Node temp = head;
        while(temp!=null && temp.data!=value)
        {
            temp = temp.next;
        }
        
        if(temp==null)
        {
            return head;
        }
        
        if(temp.next!=null)
        {
            temp.next.prev = temp.prev;
        }
        
        if(temp.prev!=null)
        {
            temp.prev.next = temp.next;
        }
        
        return head;
        
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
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
		
		int deletevalue = sc.nextInt();
		
		head = deleteNode(head,deletevalue);
		
		System.out.println("Forward Tracking");
		temp = head;
		Node tail = head;
		while(temp!=null)
		{
		    System.out.print(temp.data);
		    tail = temp;
		    if(temp.next!=null)
		    {
		        System.out.print(" <-> ");
		    }
		    temp = temp.next;
		}
        System.out.println("");
		System.out.println("Backward Tracking");
		temp = tail;
		while(temp!=null)
		{
		    System.out.print(temp.data);
		    if(temp.prev!=null)
		    {
		        System.out.print(" <-> ");
		    }
		    temp = temp.prev;
		}
        sc.close();
    }
}
