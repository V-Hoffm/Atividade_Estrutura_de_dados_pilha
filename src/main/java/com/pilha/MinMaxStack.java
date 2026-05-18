package com.pilha;

import java.util.Stack;

public class MinMaxStack {

    private final Stack<Integer> dataStack = new Stack<>();

    private final Stack<Integer> minStack = new Stack<>();

    private final Stack<Integer> maxStack = new Stack<>();

    public void push(int value) {
        dataStack.push(value);


        if (minStack.isEmpty() || value <= minStack.peek()) {
            minStack.push(value);
        } else {
            minStack.push(minStack.peek());
        }


        if (maxStack.isEmpty() || value >= maxStack.peek()) {
            maxStack.push(value);
        } else {
            maxStack.push(maxStack.peek());
        }
    }

    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Pilha vazia!");
        }
        minStack.pop();
        maxStack.pop();
        return dataStack.pop();
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Pilha vazia!");
        }
        return dataStack.peek();
    }

    public int min() {
        if (isEmpty()) {
            throw new RuntimeException("Pilha vazia!");
        }
        return minStack.peek();
    }

    public int max() {
        if (isEmpty()) {
            throw new RuntimeException("Pilha vazia!");
        }
        return maxStack.peek();
    }

    public boolean isEmpty() {
        return dataStack.isEmpty();
    }

    public int size() {
        return dataStack.size();
    }

    @Override
    public String toString() {
        return dataStack.toString();
    }
}
