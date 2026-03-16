package com.pharmatrack.model;

public class Medicine {

    public int code;
    public String name;
    public int quantity;
    public int expiryYear;
    public boolean emergency;

    public Medicine(int code,String name,int quantity,int expiryYear,boolean emergency){

        this.code=code;
        this.name=name;
        this.quantity=quantity;
        this.expiryYear=expiryYear;
        this.emergency=emergency;

    }

    public void display(){

        //System.out.println(code+"  "+name+"  "+quantity+"  "+expiryYear+"  "+emergency);
    

    	    System.out.printf("%-10d %-15s %-10d %-10d %-10s\n",
    	            code,name,quantity,expiryYear,
    	            (emergency ? "YES" : "NO"));

    	}

    }