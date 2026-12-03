package main.java.Annotations;
/*
 * Create Custom Annotation Demo
 * Problem Statement:
 * Define a custom method-level annotation @MethodInfo with metadata attributes
 * (author, date, revision, comments) and apply it to a method.
 *
 * Approach:
 * 1. Annotate @MethodInfo with meta-annotations:
 *    - @Documented: includes the annotation in Javadoc output.
 *    - @Target(ElementType.METHOD): restricts usage to methods only.
 *    - @Retention(RetentionPolicy.RUNTIME): retains metadata at runtime for reflection.
 *    - @Inherited: applies only to class-level (TYPE) annotations (no effect on METHOD).
 * 2. Provide default values for optional elements and require date().
 * 3. Apply @MethodInfo to sayHello().
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

/*
 * Create Custom Annotation Demo
 * Problem Statement:
 * Define a custom method-level annotation @MethodInfo with metadata attributes
 * (author, date, revision, comments) and apply it to a method.
 *
 * Approach:
 * 1. Annotate @MethodInfo with meta-annotations:
 *    - @Documented: includes the annotation in Javadoc output.
 *    - @Target(ElementType.METHOD): restricts usage to methods only.
 *    - @Retention(RetentionPolicy.RUNTIME): retains metadata at runtime for reflection.
 *    - @Inherited: applies only to class-level (TYPE) annotations (no effect on METHOD).
 * 2. Provide default values for optional elements and require date().
 * 3. Apply @MethodInfo to sayHello().
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Custom annotation definition storing method metadata
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Inherited // Note: @Inherited applies to class annotations; no effect on METHOD targets
@interface MethodInfo {
    String author() default "Utakarsh"; // default author name if omitted
    String date();                      // mandatory element (no default)
    int revision() default 1;           // default revision number
    String comments() default "";       // optional description
}

public class CreateAnnotations {

    // Apply custom @MethodInfo annotation with mandatory date and optional comments
    @MethodInfo(date = "October 27, 2026", comments = "A small annotation example")
    public void sayHello() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {
        CreateAnnotations example = new CreateAnnotations();
        example.sayHello(); // invoke annotated method
    }
}
