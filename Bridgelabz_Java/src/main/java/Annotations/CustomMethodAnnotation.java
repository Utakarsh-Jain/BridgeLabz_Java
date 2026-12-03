package main.java.Annotations;
/*
 * Custom Method-Level Annotation Demo
 * Problem Statement:
 * Create a custom annotation targeting methods and dynamically log and invoke
 * annotated methods using Java Reflection.
 *
 * Approach:
 * 1. Define @LogExecution with @Retention(RetentionPolicy.RUNTIME) and @Target(ElementType.METHOD).
 * 2. Annotate selected methods inside Service with descriptive messages.
 * 3. Iterate over Service.class.getDeclaredMethods(), check for @LogExecution,
 *    print its log value, and invoke the method via reflection.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

// Method-level annotation available at runtime
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface LogExecution {
    String value() default ""; // log message describing the method action
}

class Service {

    @LogExecution(value = "Fetching user data")
    public void fetchUser() {
        System.out.println("Fetching user data from database...");
    }

    @LogExecution(value = "Sending email notification")
    public void sendEmail() {
        System.out.println("Sending email notification...");
    }

    // Unannotated method: will be skipped during reflection scan
    public void regularMethod() {
        System.out.println("Regular method without annotation.");
    }
}

public class CustomMethodAnnotation {

    public static void main(String[] args) throws Exception {
        Service service = new Service();

        // Inspect all methods declared in Service
        for (Method method : service.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(LogExecution.class)) {
                LogExecution log = method.getAnnotation(LogExecution.class);
                System.out.println("About to execute: " + log.value());
                method.invoke(service); // dynamically invoke annotated method
            }
        }
    }
}
