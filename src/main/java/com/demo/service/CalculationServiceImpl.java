package com.demo.service ;

import com.demo.dao.DaoImpl;
import com.demo.dao.IDao;

public class CalculationServiceImpl implements ICalculationService{

    private final IDao dao ;
    private static final int multiplier = 3 ;

    public CalculationServiceImpl(IDao dao){
        if (dao == null){
            throw new IllegalArgumentException("DAO can not be null");
        }
        this.dao = dao ;
    }

    @Override
    public double calculate(){
        double data = dao.getData() ;
        return data*multiplier;
    }
}