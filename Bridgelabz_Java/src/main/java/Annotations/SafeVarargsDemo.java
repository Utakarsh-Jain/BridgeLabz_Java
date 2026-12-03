package main.java.Annotations;

/*
 * SafeVarargs Annotation Demo
 * Problem Statement:
 * Demonstrate @SafeVarargs to suppress unchecked generic varargs warnings
 * when the method performs no unsafe operations on the varargs parameter.
 *
 * Approach:
 * 1. Declare a generic static method asList(T... elements).
 * 2. Annotate it with @SafeVarargs (valid on static, final, or private methods).
 * 3. Pass String arguments in main() and print the resulting List.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.util.Arrays;
import java.util.List;

public class SafeVarargsDemo {

    // @SafeVarargs asserts that this method does not misuse the generic varargs array
    @SafeVarargs
    public static <T> List<T> asList(T... elements) {
        return Arrays.asList(elements);
    }

    public static void main(String[] args) {
        List<String> list = asList("Java", "Annotations", "Demo"); // no unchecked warning
        System.out.println("List: " + list);
    }
}
