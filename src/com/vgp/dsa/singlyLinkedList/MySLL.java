package com.vgp.dsa.singlyLinkedList;

import java.awt.*;

public class MySLL {
    private Node head;
    private Node tail;
    private int length;

    //Constructor for Singly linked list
    public MySLL(int value){
        Node newNode = new Node(value);
        this.head = newNode;
        this.tail = newNode;
        length = 1;
    }

    //to Print the linked list
    public void printList(){
        Node temp = head;
        if(head == null){
            System.out.println("there are no nodes in the list");
        }else {
            while (temp!= null) {
                System.out.println(temp.value);
                temp = temp.next;
            }
        }
    }

    //to append a new node to a list
    public void append(int value){
        Node newNode = new Node(value);
        if(length == 0){
            head = newNode;
            tail = newNode;
        }else{
            tail.next = newNode;
            tail = newNode;
        }
        length +=1;
    }

    public void prepend(int value){
        Node newNode = new Node(value);
        if(length == 0){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        length +=1;
    }

    public Node removeLast(){
        Node temp = head;
        Node prev = head;
        if(length == 0){
            System.out.println("there are no nodes available to remove");
            return temp;
        }
        while(temp.next!=null){
            prev = temp;
            temp = temp.next;
        }
        tail = prev;
        tail.next = null;
        length-=1;
        if(length == 0){
            head = null;
            tail = null;
        }
        return temp;
    }

    public Node removeFirst(){
        Node temp = head;
        if(length == 0){
            System.out.println("there are no nodes available to remove");
            return temp;
        }
        head = head.next;
        temp.next=null;
        length-=1;
        if(length == 0){
            head = null;
            tail = null;
        }
        return temp;
    }


}
