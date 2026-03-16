package com.pharmatrack.main;

import java.util.Scanner;

import com.pharmatrack.model.Medicine;
import com.pharmatrack.model.Prescription;

import com.pharmatrack.sorting.MedicineSort;

import com.pharmatrack.stack.*;
import com.pharmatrack.queue.*;
import com.pharmatrack.hashing.*;
import com.pharmatrack.linkedlist.*;

import com.pharmatrack.inventory.BatchManager;
import com.pharmatrack.analytics.UsageAnalytics;
import com.pharmatrack.queue.ExpiryAlertQueue;

public class PharmaTrackApp {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        Medicine medicines[]=new Medicine[20];
        int count=0;

        UndoStack undo=new UndoStack();
        WorkflowStack workflow=new WorkflowStack();
        PrescriptionQueue queue=new PrescriptionQueue();
        SupplierCircularQueue supplier=new SupplierCircularQueue();
        EmergencyPriorityQueue emergency=new EmergencyPriorityQueue();
        MedicineHashTable hash=new MedicineHashTable();
        PrescriptionHistoryList history=new PrescriptionHistoryList();
        UrgentPatientQueue urgent = new UrgentPatientQueue();

        BatchManager batch=new BatchManager();
        UsageAnalytics analytics=new UsageAnalytics();
        ExpiryAlertQueue expiry=new ExpiryAlertQueue();

        // Default medicines
        medicines[count++]=new Medicine(101,"Paracetamol",50,2027,true);
        medicines[count++]=new Medicine(102,"Amoxicillin",30,2026,true);
        medicines[count++]=new Medicine(103,"Ibuprofen",0,2025,true);
        medicines[count++]=new Medicine(104,"Cetirizine",40,2027,false);
        medicines[count++]=new Medicine(105,"Cinnazerine",0,2026,false);
        medicines[count++]=new Medicine(106,"Aspirin",35,2027,true);
        medicines[count++]=new Medicine(107,"Naproxen Sodium",25,2026,true);
        medicines[count++]=new Medicine(108,"Calciferol",0,2028,false);
        medicines[count++]=new Medicine(109,"Lumia D3",18,2028,false);
        medicines[count++]=new Medicine(110,"Neurobion",28,2027,false);

        // Store in hash + expiry queue
        for(int i=0;i<count;i++){
            hash.add(medicines[i]);
            expiry.addMedicine(medicines[i]);
        }

        // Batch numbers
        batch.addBatch(101,"PARA-A1");
        batch.addBatch(102,"AMOX-B2");
        batch.addBatch(103,"IBU-C3");
        batch.addBatch(104,"CET-D4");
        batch.addBatch(105,"CIN-E5");
        batch.addBatch(106,"ASP-F6");
        batch.addBatch(107,"NAP-G7");
        batch.addBatch(108,"CAL-H8");
        batch.addBatch(109,"LUM-I9");
        batch.addBatch(110,"NEU-J10");
        
        
        String legalMedicines[] = {
                "Paracetamol",
                "Amoxicillin",
                "Ibuprofen",
                "Cetirizine",
                "Cinnazerine",
                "Aspirin",
                "Naproxen Sodium",
                "Calciferol",
                "Lumia D3",
                "Neurobion"
        };

        String illegalDrugs[] = {
                "Morphine",
                "Heroin",
                "Cocaine",
                "Methamphetamine",
                "Erythroxin",
                "Nicotine"
        };
 
        int ch;

        do{

        	System.out.println("\n==============================");
        	System.out.println("      PHARMATRACK SYSTEM");
        	System.out.println("==============================");

        	System.out.println("1  Show Medicines");
        	System.out.println("2  Search Medicine");
        	System.out.println("3  Sort by Expiry");
        	System.out.println("4  Add Prescription");
        	System.out.println("5  Process Prescription");
        	System.out.println("6  Show History");
        	System.out.println("7  Emergency Medicines");
        	System.out.println("8  Next Supplier");
        	System.out.println("9  Undo");
        	System.out.println("10 Workflow");
        	System.out.println("11 Expiry Alerts");
        	System.out.println("12 Batch Info");
        	System.out.println("13 Usage Analytics");
        	System.out.println("0  Exit");

            ch=sc.nextInt();

            switch(ch){

                case 1:

                	System.out.println("-------------------------------------------------------------");
                	System.out.printf("%-10s %-15s %-10s %-10s %-10s\n",
                	        "ID","NAME","QTY","EXPIRY","EMERGENCY");
                	System.out.println("-------------------------------------------------------------");

                	for(int i=0;i<count;i++)
                	    medicines[i].display();

                    break;
                    
                case 2:
                    System.out.print("Enter name: ");
                    String searchName = sc.next();

                    // 1. Check physical stock using Linear Search instead of Binary Search
                    Medicine foundMed = null;
                    for(int i = 0; i < count; i++) {
                        if(medicines[i].name.equalsIgnoreCase(searchName)) {
                            foundMed = medicines[i];
                            break;
                        }
                    }

                    if (foundMed != null) {
                        System.out.println("✅ Medicine found in current stock:");
                        foundMed.display();
                 
                    } else {
                        // 2. If not in stock, check if it's in the Illegal Drugs list
                        boolean isIllegal = false;
                        for (String drug : illegalDrugs) {
                            if (searchName.equalsIgnoreCase(drug)) {
                                System.out.println("🛑 SECURITY ALERT: " + searchName.toUpperCase() + " is a highly restricted illegal substance!");
                                System.out.println("❌ This item cannot be stocked or sold.");
                                isIllegal = true;
                                break;
                            }
                        }

                        // 3. If not illegal, check if it's a known Legal Medicine (but currently out of stock)
                        if (!isIllegal) {
                            boolean isKnownLegal = false;
                            for (String drug : legalMedicines) {
                                if (searchName.equalsIgnoreCase(drug)) {
                                    System.out.println("ℹ️ " + searchName + " is a valid medicine, but it is currently OUT OF STOCK.");
                                    isKnownLegal = true;
                                    break;
                                }
                            }

                            // 4. If not found anywhere
                            if (!isKnownLegal) {
                                System.out.println("❓ '" + searchName + "' is not recognized in our database.");
                            }
                        }
                    }
                    break;
                    
                    
                    
                case 3:

                   MedicineSort.mergeSortByExpiry(medicines, 0, count-1); 
                	

                    System.out.println("Sorted by expiry");
                    for(int i=0; i<count; i++) {
                    	medicines[i].display();
                    }

                    break;

                case 4:

                    System.out.print("Prescription ID:");
                    int pid=sc.nextInt();

                    System.out.print("Patient name:");
                    String patient=sc.next();

                    System.out.print("Medicine:");
                    String med=sc.next();

                    Prescription p=new Prescription(pid,patient,med);

                    queue.add(p);

                    workflow.record("Added prescription "+pid);

                    undo.pushAction("Prescription "+pid+" added");

                    break;

                

                case 5:

                    Prescription pr = queue.process();

                    if(pr != null){

                        boolean illegal = false;
                        boolean legal = false;

                        // check illegal drugs
                        for(int i=0;i<illegalDrugs.length;i++){

                            if(pr.medicineName.equalsIgnoreCase(illegalDrugs[i])){
                                System.out.println("❌ INVALID: Illegal drug cannot be sold without prescription");
                                illegal = true;
                                break;
                            }

                        }

                        // check legal medicines
                        if(!illegal){

                            for(int i=0;i<legalMedicines.length;i++){

                                if(pr.medicineName.equalsIgnoreCase(legalMedicines[i])){
                                    legal = true;
                                    break;
                                }

                            }

                        }

                        if(legal){

                            pr.display();

                            history.add("Prescription processed");

                            analytics.recordUsage(pr.medicineName);

                        }
                        else if(!illegal){

                            System.out.println("⚠ Medicine not available in system");

                        }

                    }

                    break;
                    

                case 6:

                    history.display();

                    break;

                case 7:

                    emergency.add("Insulin");
                    emergency.add("Epinephrine");

                    emergency.show();

                    break;

                case 8:

                    supplier.nextSupplier();

                    break;

                case 9:

                    undo.undo();

                    break;

                case 10:

                    workflow.show();

                    break;

                case 11:

                    expiry.showAlerts();

                    break;

                case 12:

                    System.out.print("Enter medicine code:");

                    int code=sc.nextInt();

                    batch.showBatch(code);

                    break;

                case 13:

                    analytics.showUsage();

                    break;
                case 14:

                    System.out.print("Enter patient name:");

                    String pname = sc.next();

                    urgent.addPatient(pname);

                    break;


                case 15:

                    urgent.treatPatient();

                    break;

            }

        }while(ch!=0);

        sc.close();
    }
}
