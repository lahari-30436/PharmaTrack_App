package com.pharmatrack.queue;

import java.util.PriorityQueue;

public class EmergencyPriorityQueue {

    PriorityQueue<String> pq=new PriorityQueue<>();

    public void add(String m){

        pq.add(m);

    }

    public void show(){

        System.out.println("Emergency medicines:");

        while(!pq.isEmpty())
            System.out.println(pq.poll());

    }

}