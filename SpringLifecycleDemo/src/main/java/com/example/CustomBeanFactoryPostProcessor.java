package com.example;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;

/** BFPP: modifies an existing bean definition before the bean is instantiated. */
public class CustomBeanFactoryPostProcessor
        implements BeanFactoryPostProcessor {

    public CustomBeanFactoryPostProcessor() {
        System.out.println("BFPP: Constructor");
    }

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory factory) {
        System.out.println("BFPP: Processing bean factory");

        BeanDefinition definition = factory.getBeanDefinition("employee");

        System.out.println("BFPP: Changing salary metadata");

        // Changes the metadata (50000 -> 75000), not an Employee object.
        definition.getPropertyValues().add("salary", 75000);
    }
}
