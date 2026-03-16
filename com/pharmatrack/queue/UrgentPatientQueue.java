package com.pharmatrack.queue;

import java.util.PriorityQueue;

public class UrgentPatientQueue {

    PriorityQueue<String> pq = new PriorityQueue<>();

    public void addPatient(String name){

        pq.add(name);

    }

    public void treatPatient(){

        if(pq.isEmpty()){

            System.out.println("No urgent patients");

        }
        else{

            System.out.println("Treating urgent patient: " + pq.poll());

        }

    }

    public void showPatients(){

        System.out.println("Urgent Patients Queue:");

        for(String p : pq){

            System.out.println(p);

        }

    }

}