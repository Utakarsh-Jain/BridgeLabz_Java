package main.java.Annotations;

/*
 * Built-in Annotations Demo
 * Problem Statement:
 * Demonstrate the use of Java built-in annotations: @Override, @Deprecated,
 * and @SuppressWarnings.
 *
 * Approach:
 * 1. Use @Override on toString() so the compiler verifies it overrides Object.toString().
 * 2. Mark oldMethod() with @Deprecated to signal callers to migrate to newMethod().
 * 3. Use @SuppressWarnings("unchecked") on rawTypeDemo() to suppress compiler
 *    unchecked-cast warnings when working with legacy raw collections.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.util.ArrayList;
import java.util.List;

public class BuiltInAnnotationsDemo {

    // Ensures at compile time that this method overrides Object.toString()
    @Override
    public String toString() {
        return "BuiltInAnnotationsDemo instance";
    }

    // Marks this method as outdated and discouraged for new usage
    @Deprecated
    public void oldMethod() {
        System.out.println("This method is deprecated, use newMethod instead.");
    }

    // Recommended replacement method
    public void newMethod() {
        System.out.println("This is the new method.");
    }

    // Suppresses unchecked generic type warnings from raw ArrayList usage
    @SuppressWarnings("unchecked")
    public void rawTypeDemo() {
        List rawList = new ArrayList(); // raw list without type parameter
        rawList.add("item");
        List<String> safeList = (List<String>) rawList; // unchecked cast suppressed
        System.out.println("Suppressed unchecked warning: " + safeList);
    }

    public static void main(String[] args) {
        BuiltInAnnotationsDemo demo = new BuiltInAnnotationsDemo();
        System.out.println(demo.toString()); // calls overridden toString()
        demo.oldMethod();                    // invokes deprecated method
        demo.newMethod();                    // invokes replacement method
        demo.rawTypeDemo();                  // demonstrates @SuppressWarnings
    }
}
