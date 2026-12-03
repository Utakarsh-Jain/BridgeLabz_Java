package main.java.Annotations;

/*
 * Custom Class-Level Annotation Demo
 * Problem Statement:
 * Create a custom annotation targeting classes and read its metadata at runtime
 * using Java Reflection.
 *
 * Approach:
 * 1. Define @ClassInfo with @Retention(RetentionPolicy.RUNTIME) and @Target(ElementType.TYPE).
 * 2. Apply @ClassInfo to AnnotatedClass with author, version, and description.
 * 3. Use Class.isAnnotationPresent() and Class.getAnnotation() to inspect metadata.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Retained at runtime and applicable to classes, interfaces, or enums
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface ClassInfo {
    String author();
    String version() default "1.0";
    String description();
}

// Class decorated with custom class-level metadata
@ClassInfo(
        author = "Utakarsh Jain",
        version = "2.0",
        description = "A sample class with custom class-level annotation"
)
class AnnotatedClass {
    public void display() {
        System.out.println("Inside AnnotatedClass");
    }
}

public class CustomClassAnnotation {

    public static void main(String[] args) {
        Class<?> clazz = AnnotatedClass.class; // obtain Class object for reflection

        // Check if @ClassInfo is present on AnnotatedClass at runtime
        if (clazz.isAnnotationPresent(ClassInfo.class)) {
            ClassInfo info = clazz.getAnnotation(ClassInfo.class);
            System.out.println("Author: " + info.author());
            System.out.println("Version: " + info.version());
            System.out.println("Description: " + info.description());
        }
    }
}
