package com.pharmatrack.sorting;

import com.pharmatrack.model.Medicine;

public class MedicineSort {

    public static void mergeSortByExpiry(Medicine arr[], int left, int right){

        if(left < right){

            int mid = (left + right) / 2;

            // sort first half
            mergeSortByExpiry(arr, left, mid);

            // sort second half
            mergeSortByExpiry(arr, mid + 1, right);

            // merge both halves
            merge(arr, left, mid, right);

        }

    }

    private static void merge(Medicine arr[], int left, int mid, int right){

        int n1 = mid - left + 1;
        int n2 = right - mid;

        Medicine L[] = new Medicine[n1];
        Medicine R[] = new Medicine[n2];

        for(int i = 0; i < n1; i++)
            L[i] = arr[left + i];

        for(int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0;
        int k = left;

        while(i < n1 && j < n2){

            if(L[i].expiryYear <= R[j].expiryYear){
                arr[k] = L[i];
                i++;
            }
            else{
                arr[k] = R[j];
                j++;
            }

            k++;
        }

        while(i < n1){
            arr[k] = L[i];
            i++;
            k++;
        }

        while(j < n2){
            arr[k] = R[j];
            j++;
            k++;
        }

    }
}






/*package com.pharmatrack.sorting;

import com.pharmatrack.model.Medicine;

public class MedicineSort {

    public static void sortByExpiry(Medicine arr[],int n){

        for(int i=0;i<n-1;i++){

            for(int j=0;j<n-i-1;j++){

                if(arr[j].expiryYear > arr[j+1].expiryYear){

                    Medicine temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                }

            }

        }

    }

} */

/*package com.pharmatrack.sorting;

import com.pharmatrack.model.Medicine;

public class MedicineSort {

    public static void quickSortByName(Medicine arr[], int low, int high){

        if(low < high){

            int pi = partition(arr, low, high);

            quickSortByName(arr, low, pi - 1);
            quickSortByName(arr, pi + 1, high);

        }
    }

    private static int partition(Medicine arr[], int low, int high){

        Medicine pivot = arr[high];
        int i = low - 1;

        for(int j = low; j < high; j++){

            if(arr[j].name.compareToIgnoreCase(pivot.name) < 0){

                i++;

                Medicine temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

            }

        }

        Medicine temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;

        return i+1;

    }

}*/