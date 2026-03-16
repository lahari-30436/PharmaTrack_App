package com.pharmatrack.stack;

import java.util.Stack;

public class WorkflowStack {

    Stack<String> actions=new Stack<>();

    public void record(String a){

        actions.push(a);

    }

    public void show(){

        for(int i=actions.size()-1;i>=0;i--){

            System.out.println(actions.get(i));

        }

    }
}