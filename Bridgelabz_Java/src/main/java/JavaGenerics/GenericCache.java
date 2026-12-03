
/*
Generic Cache Demo
Concepts: Generic Classes, Generic Methods, Type Safety
Problem Statement: Create a generic cache that stores key-value pairs with type-safe get and put operations.
*/

package main.java.JavaGenerics;

import java.util.HashMap;
import java.util.Map;

// Generic cache with key type K and value type V
public class GenericCache<K, V> {

    // Internal map storing key-value pairs
    private Map<K, V> cache;

    // Initializes the internal map
    public GenericCache() {
        cache = new HashMap<>();
    }

    // Stores a key-value pair in the cache
    public void put(K key, V value) {
        cache.put(key, value);
    }

    // Retrieves the value associated with the given key
    public V get(K key) {
        return cache.get(key);
    }

    // Returns true if the cache contains the given key
    public boolean containsKey(K key) {
        return cache.containsKey(key);
    }

    // Removes and returns the value associated with the given key
    public V remove(K key) {
        return cache.remove(key);
    }

    // Returns the number of entries in the cache
    public int size() {
        return cache.size();
    }

    // Removes all entries from the cache
    public void clear() {
        cache.clear();
    }

    // Demo: stores and retrieves String and Double values with type safety
    public static void main(String[] args) {
        GenericCache<String, String> stringCache = new GenericCache<>();
        stringCache.put("city", "Delhi");
        stringCache.put("country", "India");
        System.out.println("City: " + stringCache.get("city"));
        System.out.println("Contains 'city': " + stringCache.containsKey("city"));

        GenericCache<Integer, Double> priceCache = new GenericCache<>();
        priceCache.put(101, 999.99);
        priceCache.put(102, 1499.50);
        System.out.println("Price of item 101: " + priceCache.get(101));
        System.out.println("Cache size: " + priceCache.size());
    }
}
