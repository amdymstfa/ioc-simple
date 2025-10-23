package com.demo.dao ;

public class DaoImpl implements IDao {

    private static final double defaultValue = 100.0 ;

    @Override
    public double getData(){
        return defaultValue ;
    }
}