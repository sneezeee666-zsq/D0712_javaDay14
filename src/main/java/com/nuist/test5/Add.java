package com.nuist.test5;

public class Add implements Calculate{
    @Override
    public Double cal(Double numberA, Double numberB) {
        return numberA + numberB;
    }
}
