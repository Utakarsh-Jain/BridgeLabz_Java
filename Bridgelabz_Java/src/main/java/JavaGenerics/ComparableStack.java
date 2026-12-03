
/*
Generic Stack with Bounded Type Parameter
Concepts: Generic Classes, Bounded Type Parameters, Comparable
Problem Statement: Create a generic stack that only accepts Comparable types, ensuring elements can be compared.
*/

package main.java.JavaGenerics;

import java.util.EmptyStackException;

// Generic stack bounded to Comparable types so elements can be compared for findMax
public class ComparableStack<T extends Comparable<T>> {

    // Internal list storing stack elements
    private java.util.ArrayList<T> elements;

    // Initializes the internal list
    public ComparableStack() {
        elements = new java.util.ArrayList<>();
    }

    // Pushes an element onto the top of the stack
    public void push(T element) {
        elements.add(element);
    }

    // Removes and returns the top element; throws EmptyStackException if empty
    public T pop() {
        if (elements.isEmpty()) {
            throw new EmptyStackException();
        }
        return elements.remove(elements.size() - 1);
    }

    // Returns the top element without removing it; throws EmptyStackException if empty
    public T peek() {
        if (elements.isEmpty()) {
            throw new EmptyStackException();
        }
        return elements.get(elements.size() - 1);
    }

    // Finds and returns the maximum element using compareTo
    public T findMax() {
        if (elements.isEmpty()) {
            throw new EmptyStackException();
        }
        T max = elements.get(0);
        for (T element : elements) {
            if (element.compareTo(max) > 0) {
                max = element;
            }
        }
        return max;
    }

    // Returns true if the stack contains no elements
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    // Returns the number of elements in the stack
    public int size() {
        return elements.size();
    }

    // Demo: demonstrates stack operations with Integer and String elements
    public static void main(String[] args) {
        ComparableStack<Integer> intStack = new ComparableStack<>();
        intStack.push(10);
        intStack.push(5);
        intStack.push(20);
        intStack.push(15);
        System.out.println("Max element: " + intStack.findMax());
        System.out.println("Popped: " + intStack.pop());
        System.out.println("Peek: " + intStack.peek());
        System.out.println("Size: " + intStack.size());

        ComparableStack<String> strStack = new ComparableStack<>();
        strStack.push("Apple");
        strStack.push("Banana");
        strStack.push("Cherry");
        System.out.println("Max string: " + strStack.findMax());
    }
}
