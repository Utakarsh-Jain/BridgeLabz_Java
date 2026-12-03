
/*
Generic Box Class
Concepts: Generic Classes, Type Parameters
Problem Statement: Create a generic Box class that can hold any type of object with type safety.
*/

package main.java.JavaGenerics;

// Generic class with a single type parameter T that can hold any object type
public class GenericBox<T> {

    // The content stored in the box, typed as T
    private T content;

    // Sets the content of the box
    public void setContent(T content) {
        this.content = content;
    }

    // Returns the content of the box
    public T getContent() {
        return content;
    }

    // Demo: stores and retrieves Integer, String, and Double values in type-safe boxes
    public static void main(String[] args) {
        GenericBox<Integer> intBox = new GenericBox<>();
        intBox.setContent(100);
        System.out.println("Integer Box: " + intBox.getContent());

        GenericBox<String> strBox = new GenericBox<>();
        strBox.setContent("Hello Generics");
        System.out.println("String Box: " + strBox.getContent());

        GenericBox<Double> doubleBox = new GenericBox<>();
        doubleBox.setContent(3.14);
        System.out.println("Double Box: " + doubleBox.getContent());
    }
}
