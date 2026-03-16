package com.pharmatrack.queue;

public class SupplierCircularQueue {

    String suppliers[]={"Apollo","MedPlus","Cipla","SunPharma"};

    int index=0;

    public void nextSupplier(){

        System.out.println("Next Supplier: "+suppliers[index]);

        index=(index+1)%suppliers.length;

    }

}