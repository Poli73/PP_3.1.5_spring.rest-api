package org.example;

import org.example.configuration.MyConfig;
import org.example.configuration.entity.User;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class App {
    private static final String URL = "http://94.198.50.185:7081/api/users";

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
        Communication communication = context.getBean(Communication.class);
        communication.getAllUsers();
        User user = new User();
        user.setId(3L);
        user.setName("James");
        user.setLastName("Brown");
        user.setAge((byte) 30);
        String code1 = communication.createUser(user);
        user.setName("Thomas");
        user.setLastName("Shelby");

        String code2 = communication.updateUser(user);
        String code3 = communication.deteleUser(3L);
        String totalCode = code1 + code2 + code3;
        System.out.println(totalCode);
    }
}