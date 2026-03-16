package com.pharmatrack.queue;

import java.util.PriorityQueue;
import com.pharmatrack.model.Medicine;

public class ExpiryAlertQueue {

    PriorityQueue<Medicine> pq =
            new PriorityQueue<>((a,b) -> a.expiryYear - b.expiryYear);

    int currentYear = 2026;   // system year

    public void addMedicine(Medicine m){

        pq.add(m);

    }

    public void showAlerts(){

        if(pq.isEmpty()){
            System.out.println("No expiry alerts");
            return;
        }

        System.out.println("Expiry Status:");

        PriorityQueue<Medicine> temp = new PriorityQueue<>(pq);

        while(!temp.isEmpty()){

            Medicine m = temp.poll();

            if(m.expiryYear < currentYear){

                System.out.println(m.name + " → Already Expired (" + m.expiryYear + ")");

            }
            else if(m.expiryYear == currentYear){

                System.out.println(m.name + " → Expiring This Year (" + m.expiryYear + ")");

            }
            else{

                System.out.println(m.name + " → Valid till " + m.expiryYear);

            }

        }

    }
}