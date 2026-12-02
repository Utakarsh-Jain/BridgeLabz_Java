package Java_AnnotationsAndThirdPartyLibrary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/*

Repeatable Annotation Demo
Problem Statement: Demonstrate repeatable annotations using @Repeatable.
Approach: Define a container annotation and a repeatable annotation, then apply multiple instances.

*/

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface RolesContainer {
    Role[] value();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(RolesContainer.class)
@interface Role {
    String name();
}

@Role(name = "ADMIN")
@Role(name = "USER")
@Role(name = "GUEST")
class UserRoles {
    public void listRoles() {
        System.out.println("User has multiple roles assigned.");
    }
}

public class RepeatableAnnotationDemo {

    public static void main(String[] args) {
        Class<?> clazz = UserRoles.class;
        if (clazz.isAnnotationPresent(RolesContainer.class)) {
            RolesContainer container = clazz.getAnnotation(RolesContainer.class);
            System.out.println("Roles:");
            for (Role role : container.value()) {
                System.out.println("- " + role.name());
            }
        }
    }
}
