package main.java.Annotations;

/*
 * Type Annotation Demo
 * Problem Statement:
 * Demonstrate Java 8+ type annotations (ElementType.TYPE_USE) applied directly
 * to type usages such as method parameters.
 *
 * Approach:
 * 1. Define @NonNull with @Target(ElementType.TYPE_USE).
 * 2. Annotate the parameter type in process(@NonNull String text).
 * 3. Call process() from main() to verify compilation and execution.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

// ElementType.TYPE_USE allows the annotation wherever a type is used
@Target(ElementType.TYPE_USE)
@interface NonNull {
}

public class TypeAnnotationDemo {

    // Type annotation applied directly to the String parameter type
    public void process(@NonNull String text) {
        System.out.println("Processing: " + text);
    }

    public static void main(String[] args) {
        TypeAnnotationDemo demo = new TypeAnnotationDemo();
        demo.process("Hello with Type Annotation");
    }
}
