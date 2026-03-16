package com.pharmatrack.stack;

import java.util.Stack;

public class UndoStack {

    Stack<String> stack=new Stack<>();

    public void pushAction(String action){

        stack.push(action);

    }

    public void undo(){

        if(stack.isEmpty())
            System.out.println("Nothing to undo");
        else
            System.out.println("Undo: "+stack.pop());

    }

}