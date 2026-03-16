package com.pharmatrack.linkedlist;

public class PrescriptionHistoryList {

    class Node{

        String data;
        Node next;

        Node(String d){

            data=d;
            next=null;

        }
    }

    Node head;

    public void add(String data){

        Node newNode=new Node(data);

        if(head==null){
            head=newNode;
            return;
        }

        Node curr=head;

        while(curr.next!=null)
            curr=curr.next;

        curr.next=newNode;

    }

    public void display(){

        Node curr=head;

        while(curr!=null){

            System.out.println(curr.data);
            curr=curr.next;

        }

    }
}