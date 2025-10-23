package com.demo.app;

import com.demo.dao.DaoImpl;
import com.demo.dao.IDao;
import com.demo.service.CalculationServiceImpl;
import com.demo.service.ICalculationService;

public class StaticApp {

    public static void main(String[] arg){

        IDao dao = new DaoImpl();
        ICalculationService service = new CalculationServiceImpl(dao);

        System.out.println("Result = " + service.calculate());
    }
}