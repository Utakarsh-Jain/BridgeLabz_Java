package Java_AnnotationsAndThirdPartyLibrary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/*

Custom Class-Level Annotation Demo
Problem Statement: Create a custom annotation targeting classes and process it using reflection.
Approach: Define @ClassInfo annotation and read it via reflection.

*/

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface ClassInfo {
    String author();
    String version() default "1.0";
    String description();
}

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
        Class<?> clazz = AnnotatedClass.class;
        if (clazz.isAnnotationPresent(ClassInfo.class)) {
            ClassInfo info = clazz.getAnnotation(ClassInfo.class);
            System.out.println("Author: " + info.author());
            System.out.println("Version: " + info.version());
            System.out.println("Description: " + info.description());
        }
    }
}
