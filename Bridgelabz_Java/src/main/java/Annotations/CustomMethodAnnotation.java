package Java_AnnotationsAndThirdPartyLibrary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

/*

Custom Method-Level Annotation Demo
Problem Statement: Create a custom annotation targeting methods and log execution details.
Approach: Define @LogExecution annotation and process it via reflection.

*/

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface LogExecution {
    String value() default "";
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

    public void regularMethod() {
        System.out.println("Regular method without annotation.");
    }
}

public class CustomMethodAnnotation {

    public static void main(String[] args) throws Exception {
        Service service = new Service();
        for (Method method : service.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(LogExecution.class)) {
                LogExecution log = method.getAnnotation(LogExecution.class);
                System.out.println("About to execute: " + log.value());
                method.invoke(service);
            }
        }
    }
}
