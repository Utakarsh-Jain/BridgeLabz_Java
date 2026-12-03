package main.java.Annotations;

/*
 * Repeatable Annotation Demo
 * Problem Statement:
 * Demonstrate how to apply the same annotation multiple times to a single
 * declaration using @Repeatable (introduced in Java 8).
 *
 * Approach:
 * 1. Define a container annotation @RolesContainer holding a Role[] value().
 * 2. Define @Role annotated with @Repeatable(RolesContainer.class).
 * 3. Apply @Role multiple times to UserRoles.
 * 4. Retrieve @RolesContainer via reflection and print each assigned role.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Container annotation automatically used by compiler to group repeated @Role annotations
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface RolesContainer {
    Role[] value();
}

// Repeatable annotation linked to RolesContainer
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(RolesContainer.class)
@interface Role {
    String name();
}

// Applying @Role multiple times on the same class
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

        // Multiple @Role annotations are stored inside @RolesContainer at runtime
        if (clazz.isAnnotationPresent(RolesContainer.class)) {
            RolesContainer container = clazz.getAnnotation(RolesContainer.class);
            System.out.println("Roles:");
            for (Role role : container.value()) {
                System.out.println("- " + role.name());
            }
        }
    }
}
