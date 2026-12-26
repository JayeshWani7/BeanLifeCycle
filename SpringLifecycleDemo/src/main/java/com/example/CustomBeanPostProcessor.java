package com.example;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.PriorityOrdered;

/**
 * BPP: processes actual bean objects.
 *
 * PriorityOrdered controls the order relative to other custom BPPs. It is not
 * why this runs before @PostConstruct: Spring re-registers its internal
 * processors, including the one that invokes @PostConstruct, at the end of
 * the BPP list, so this would run first even without PriorityOrdered.
 */
public class CustomBeanPostProcessor
        implements BeanPostProcessor, PriorityOrdered {

    public CustomBeanPostProcessor() {
        System.out.println("BPP: Constructor");
    }

    @Override
    public int getOrder() {
        return 0;
    }

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        if (bean instanceof Employee employee) {
            System.out.println("BPP: Before initialization");
            employee.setSalary(90000);
        }
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        if (bean instanceof Employee) {
            System.out.println("BPP: After initialization");
        }
        return bean;
    }
}
