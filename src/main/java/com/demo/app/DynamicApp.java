package com.demo.app ;

import com.demo.service.ICalculationService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DynamicApp {
    private static final String config = "applicationContext.xml";
    public static void main(String[] args){

        try(ClassPathXmlApplicationContext context  = new ClassPathXmlApplicationContext(config)){

            ICalculationService service = context.getBean("service", ICalculationService.class);
            System.out.println("Ioc " + service.calculate());
        }
    }
}