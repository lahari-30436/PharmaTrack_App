

package com.pharmatrack.hashing;

import com.pharmatrack.model.Medicine;

public class MedicineHashTable {

    Medicine table[]=new Medicine[10];

    int hash(int key){

        return key%10;

    }

    public void add(Medicine m){

        int i=hash(m.code);

        table[i]=m;

    }

    public Medicine search(int code){

        int i=hash(code);

        return table[i];

    }

}