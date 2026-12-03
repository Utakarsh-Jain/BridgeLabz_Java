
/*
Generic Pair Class
Concepts: Generic Classes, Multiple Type Parameters
Problem Statement: Create a generic Pair class that holds two related values of potentially different types.
*/

package main.java.JavaGenerics;

// Generic class with two type parameters K (key) and V (value)
public class GenericPair<K, V> {

    // The key and value stored in the pair
    private K key;
    private V value;

    // Constructor initializes both key and value
    public GenericPair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    // Returns the key
    public K getKey() {
        return key;
    }

    // Returns the value
    public V getValue() {
        return value;
    }

    // Updates the key
    public void setKey(K key) {
        this.key = key;
    }

    // Updates the value
    public void setValue(V value) {
        this.value = value;
    }

    // Returns a string representation of the pair
    @Override
    public String toString() {
        return "Pair[" + key + "=" + value + "]";
    }

    // Demo: creates pairs with different type combinations
    public static void main(String[] args) {
        GenericPair<String, Integer> pair1 = new GenericPair<>("Age", 25);
        GenericPair<String, Double> pair2 = new GenericPair<>("Salary", 50000.0);
        GenericPair<Integer, String> pair3 = new GenericPair<>(101, "John");

        System.out.println(pair1);
        System.out.println(pair2);
        System.out.println(pair3);
    }
}
