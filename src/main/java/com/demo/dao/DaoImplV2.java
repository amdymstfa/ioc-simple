package com.demo.dao ;

public class DaoImplV2 implements IDao {

    private static final double defaultValue = 400.0 ;

    @Override
    public double getData(){
        return defaultValue ;
    }
}