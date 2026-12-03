package main.java.Annotations;

/*
 * Marker Annotation Demo
 * Problem Statement:
 * Demonstrate a marker annotation (an annotation with no elements/attributes)
 * and detect it at runtime using Java Reflection.
 *
 * Approach:
 * 1. Define @MarkerAnnotation with @Retention(RetentionPolicy.RUNTIME) and @Target(ElementType.METHOD).
 * 2. Annotate criticalTask() with @MarkerAnnotation while leaving normalTask() unmarked.
 * 3. Iterate over declared methods of Processor and invoke only marked methods.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

// Marker annotation: contains no elements, serves only as a tag
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface MarkerAnnotation {
}

class Processor {

    // Marked as critical so reflection detects and runs it
    @MarkerAnnotation
    public void criticalTask() {
        System.out.println("Executing critical task...");
    }

    // Unmarked method: ignored by marker scan
    public void normalTask() {
        System.out.println("Executing normal task...");
    }
}

public class MarkerAnnotationDemo {

    public static void main(String[] args) throws Exception {
        Processor processor = new Processor();

        // Scan all methods declared in Processor
        for (Method method : Processor.class.getDeclaredMethods()) {
            if (method.isAnnotationPresent(MarkerAnnotation.class)) {
                System.out.println("Method " + method.getName() + " is marked as critical.");
                method.invoke(processor); // invoke tagged method dynamically
            }
        }
    }
}
