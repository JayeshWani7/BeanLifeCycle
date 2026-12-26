package com.example;

import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.beans.factory.support.RootBeanDefinition;

/** BDRPP: registers new bean definitions (blueprints) before ordinary beans are created. */
public class CustomRegistryPostProcessor
        implements BeanDefinitionRegistryPostProcessor {

    public CustomRegistryPostProcessor() {
        System.out.println("BDRPP: Constructor");
    }

    @Override
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry registry) {
        System.out.println("BDRPP: Registry processing");

        // Only metadata is registered here; no Department object exists yet.
        RootBeanDefinition definition = new RootBeanDefinition(Department.class);
        registry.registerBeanDefinition("department", definition);

        System.out.println("BDRPP: Department definition registered");
    }

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory factory) {
        System.out.println("BDRPP: Factory processing");
    }
}
