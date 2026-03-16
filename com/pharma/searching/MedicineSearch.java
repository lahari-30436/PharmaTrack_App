package com.pharma.searching;

import com.pharmatrack.model.Medicine;

public class MedicineSearch {

   /* public static Medicine linearSearch(Medicine arr[],int n,String name){

        for(int i=0;i<n;i++){

            if(arr[i].name.equalsIgnoreCase(name))
                return arr[i];

        }

        return null;
    } */


	    public static Medicine binarySearch(Medicine arr[], int n, String key){

	        int low = 0;
	        int high = n - 1;

	        while(low <= high){

	            int mid = (low + high) / 2;

	            int cmp = arr[mid].name.compareToIgnoreCase(key);

	            if(cmp == 0)
	                return arr[mid];

	            else if(cmp < 0)
	                low = mid + 1;

	            else
	                high = mid - 1;
	        }

	        return null;
	    }

	}