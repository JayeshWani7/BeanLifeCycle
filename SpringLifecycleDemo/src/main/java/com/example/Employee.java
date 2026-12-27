package com.example;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

/** Implements several lifecycle interfaces so their execution order can be observed. */
public class Employee implements
        BeanNameAware,
        BeanFactoryAware,
        ApplicationContextAware,
        InitializingBean,
        DisposableBean {

    private double salary;
    private Department department;

    public Employee() {
        System.out.println("Employee: Constructor");
    }

    public void setSalary(double salary) {
        System.out.println("Employee: setSalary(" + salary + ")");
        this.salary = salary;
    }

    public void setDepartment(Department department) {
        System.out.println("Employee: Department injected");
        this.department = department;
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Employee: BeanNameAware");
    }

    @Override
    public void setBeanFactory(BeanFactory factory) {
        System.out.println("Employee: BeanFactoryAware");
    }

    @Override
    public void setApplicationContext(ApplicationContext context) {
        System.out.println("Employee: ApplicationContextAware");
    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("Employee: @PostConstruct");
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("Employee: afterPropertiesSet()");
    }

    public void customInit() {
        System.out.println("Employee: Custom init-method");
    }

    public void display() {
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department.getName());
    }
    @Override
    public void destroy() {
        System.out.println("Employee: DisposableBean.destroy()");
    }

    public void customDestroy() {
        System.out.println("Employee: Custom destroy-method");
    }
    @PreDestroy
    public void preDestroy() {
        System.out.println("Employee: @PreDestroy");
    }

    
}
