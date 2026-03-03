package com.example.AOP.Aspect.Oriented.Programming.Service;

import com.example.AOP.Aspect.Oriented.Programming.CustomAnnotation.LogExecutionTime;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public String createUser(String name) {
        System.out.println("Creating user: " + name);
        return "User created: " + name;
    }

    public String deleteUser(Long id) {
        if (id == 0) {
            throw new RuntimeException("Invalid ID");
        }
        System.out.println("Deleting user: " + id);
        return "User deleted: " + id;
    }

    @LogExecutionTime
    public String updateUser(Long id, String name) {
        System.out.println("Updating user...");
        return "Updated";
    }
}
