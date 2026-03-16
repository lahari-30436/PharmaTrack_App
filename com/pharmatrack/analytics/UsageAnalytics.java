

package com.pharmatrack.analytics;

public class UsageAnalytics {

    String medicine[] = new String[20];
    int count[] = new int[20];
    int size=0;

    public void recordUsage(String med){

        for(int i=0;i<size;i++){

            if(medicine[i].equals(med)){

                count[i]++;
                return;

            }

        }

        medicine[size]=med;
        count[size]=1;
        size++;

    }

    public void showUsage(){

        System.out.println("Medicine Usage:");

        for(int i=0;i<size;i++){

            System.out.println(medicine[i]+" used "+count[i]+" times");

        }

    }

}