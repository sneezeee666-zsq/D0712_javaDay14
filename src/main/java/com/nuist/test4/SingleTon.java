package com.nuist.test4;

public class SingleTon {
    SingleTon(){}
    public static SingleTon instance = new SingleTon();
    public static SingleTon getInstance(){
        return instance;
    }
    public void run(){
        System.out.println("run");
    }
}
