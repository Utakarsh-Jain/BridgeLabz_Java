package Java_AnnotationsAndThirdPartyLibrary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/*

Type Annotation Demo
Problem Statement: Demonstrate type annotations on type usage declarations.
Approach: Define a custom annotation targeting ElementType.TYPE_USE and apply it to a type.

*/

@Target(ElementType.TYPE_USE)
@interface NonNull {
}

public class TypeAnnotationDemo {

    public void process(@NonNull String text) {
        System.out.println("Processing: " + text);
    }

    public static void main(String[] args) {
        TypeAnnotationDemo demo = new TypeAnnotationDemo();
        demo.process("Hello with Type Annotation");
    }
}
