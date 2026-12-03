package main.java.Annotations;

/*
 * Test Annotations Using Reflection Demo
 * Problem Statement:
 * Demonstrate reading built-in (@Override, @Deprecated) and custom (@MethodInfo
 * defined in CreateAnnotations.java) annotations at runtime using Reflection.
 *
 * Approach:
 * 1. Annotate toString() with @Override and @MethodInfo.
 * 2. Annotate oldMethod() with @Deprecated and @MethodInfo.
 * 3. Iterate through declared methods of TestAnnotations using getDeclaredMethods().
 * 4. Check isAnnotationPresent(MethodInfo.class), print metadata fields, and list
 *    all annotations attached to each method.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class TestAnnotations {

    // Combines built-in @Override with custom @MethodInfo metadata
    @Override
    @MethodInfo(author = "Utakarsh", date = "October 27, 2026",
            revision = 1, comments = "Overrides Object.toString()")
    public String toString() {
        return "This method has MethodInfo metadata.";
    }

    // Combines built-in @Deprecated with custom @MethodInfo metadata
    @Deprecated
    @MethodInfo(date = "October 27, 2026", comments = "Use a newer method instead")
    public void oldMethod() {
        System.out.println("This is an old method.");
    }

    public static void main(String[] args) {
        Method[] methods = TestAnnotations.class.getDeclaredMethods();

        // Inspect each declared method for @MethodInfo at runtime
        for (Method method : methods) {
            if (method.isAnnotationPresent(MethodInfo.class)) {
                MethodInfo info = method.getAnnotation(MethodInfo.class);

                System.out.println("Method: " + method.getName());
                System.out.println("Author: " + info.author());
                System.out.println("Date: " + info.date());
                System.out.println("Revision: " + info.revision());
                System.out.println("Comments: " + info.comments());

                // Print every runtime-retained annotation on this method
                for (Annotation annotation : method.getDeclaredAnnotations()) {
                    System.out.println("Annotation: " + annotation);
                }
                System.out.println();
            }
        }
    }
}
