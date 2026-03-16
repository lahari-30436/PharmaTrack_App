


package com.pharmatrack.inventory;

public class BatchManager {

    int codes[] = new int[20];
    String batch[] = new String[20];
    int count=0;

    public void addBatch(int code,String b){

        codes[count]=code;
        batch[count]=b;
        count++;

    }

    public void showBatch(int code){

        for(int i=0;i<count;i++){

            if(codes[i]==code){

                System.out.println("Batch: "+batch[i]);
                return;

            }

        }

        System.out.println("Batch not found");

    }

}