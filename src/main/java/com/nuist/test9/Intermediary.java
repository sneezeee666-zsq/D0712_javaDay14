package com.nuist.test9;

public class Intermediary implements  Rent{
    private Rent rent;
    public Intermediary(Rent rent) {
        this.rent = rent;
    }
    @Override
    public void rentSth() {
        earnBlackMoney();
        rent.rentSth();
        earnBlackMoney();
    }
    public void earnBlackMoney() {
        System.out.println("中介收黑钱，欺诈租户");
    }
}
