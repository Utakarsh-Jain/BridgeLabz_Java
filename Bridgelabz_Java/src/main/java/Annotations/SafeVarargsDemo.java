package Java_AnnotationsAndThirdPartyLibrary;

/*

SafeVarargs Annotation Demo
Problem Statement: Demonstrate @SafeVarargs to suppress unchecked warnings for varargs methods.
Approach: Create a method with varargs and annotate it with @SafeVarargs.

*/

import java.util.Arrays;
import java.util.List;

public class SafeVarargsDemo {

    @SafeVarargs
    public static <T> List<T> asList(T... elements) {
        return Arrays.asList(elements);
    }

    public static void main(String[] args) {
        List<String> list = asList("Java", "Annotations", "Demo");
        System.out.println("List: " + list);
    }
}
