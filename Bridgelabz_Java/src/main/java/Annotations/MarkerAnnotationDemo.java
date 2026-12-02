package Java_AnnotationsAndThirdPartyLibrary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/*

Marker Annotation Demo
Problem Statement: Demonstrate a marker annotation (an annotation with no elements).
Approach: Define @MarkerAnnotation and check its presence at runtime.

*/

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface MarkerAnnotation {
}

class Processor {

    @MarkerAnnotation
    public void criticalTask() {
        System.out.println("Executing critical task...");
    }

    public void normalTask() {
        System.out.println("Executing normal task...");
    }
}

public class MarkerAnnotationDemo {

    public static void main(String[] args) throws Exception {
        Processor processor = new Processor();
        for (var method : Processor.class.getDeclaredMethods()) {
            if (method.isAnnotationPresent(MarkerAnnotation.class)) {
                System.out.println("Method " + method.getName() + " is marked as critical.");
                method.invoke(processor);
            }
        }
    }
}
