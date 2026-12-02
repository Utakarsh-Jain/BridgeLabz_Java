package Java_AnnotationsAndThirdPartyLibrary;

/*

Built-in Annotations Demo
Problem Statement: Demonstrate the use of Java built-in annotations @Override, @Deprecated, and @SuppressWarnings.
Approach: Override a method, mark a method as deprecated, and suppress unchecked warnings.

*/

import java.util.ArrayList;
import java.util.List;

public class BuiltInAnnotationsDemo {

    @Override
    public String toString() {
        return "BuiltInAnnotationsDemo instance";
    }

    @Deprecated
    public void oldMethod() {
        System.out.println("This method is deprecated, use newMethod instead.");
    }

    public void newMethod() {
        System.out.println("This is the new method.");
    }

    @SuppressWarnings("unchecked")
    public void rawTypeDemo() {
        List rawList = new ArrayList();
        rawList.add("item");
        List<String> safeList = (List<String>) rawList;
        System.out.println("Suppressed unchecked warning: " + safeList);
    }

    public static void main(String[] args) {
        BuiltInAnnotationsDemo demo = new BuiltInAnnotationsDemo();
        System.out.println(demo.toString());
        demo.oldMethod();
        demo.newMethod();
        demo.rawTypeDemo();
    }
}
