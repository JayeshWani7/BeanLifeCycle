package com.example;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== STARTING CONTAINER =====");

        // Creation is separate from refresh() to show when initialization happens.
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext();
        context.setConfigLocation("beans.xml");

        System.out.println("===== REFRESHING CONTAINER =====");

        context.refresh();

        System.out.println("===== CONTAINER READY =====");

        Employee e1 = context.getBean("employee", Employee.class);
        e1.display();

        Employee e2 = context.getBean("employee", Employee.class);
        System.out.println("Same object: " + (e1 == e2));

        System.out.println("===== CLOSING CONTAINER =====");

        context.close();

        System.out.println("===== CONTAINER CLOSED =====");
    }
}
