package com.pharmatrack.queue;

import java.util.LinkedList;
import java.util.Queue;
import com.pharmatrack.model.Prescription;

public class PrescriptionQueue {

    Queue<Prescription> q = new LinkedList<>();

    // Add prescription
    public void add(Prescription p){

        q.add(p);

    }

    // Process prescription
    public Prescription process(){

        if(q.isEmpty()){
            System.out.println("No prescriptions");
            return null;
        }

        return q.poll();

    }

}