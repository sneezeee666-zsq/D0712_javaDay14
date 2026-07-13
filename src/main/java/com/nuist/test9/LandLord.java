package com.nuist.test9;

public class LandLord implements  Rent{
    @Override
    public void rentSth() {
        rentHouse();
    }
    public void rentHouse(){
        System.out.println("房东出租了房子");
    }
}
