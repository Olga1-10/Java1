package org.example;

// Homework 3
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main() {

        Check2 receipt = new Check2();
        double getTotalCost;
        double getTotalWeight;
        double getDiscount;
        double getDelivery;
        double getTax;
        double getTotalDue;

        getTotalCost = receipt.getTotalCost(25.5, 4);
        getTotalWeight = receipt.getWeightPerUnit(4, 0.8);
        getDelivery = receipt.getDelivery(getTotalWeight);
        getDiscount = receipt.getDiscount(getTotalCost, true);
        getTax = receipt.getTax(getTotalCost, true);
        getTotalDue = receipt.getTotalDue(getTotalCost, true, getTotalWeight);


        System.out.println("getTotalCost " + getTotalCost);
        System.out.println("getTotalWeight " + getTotalWeight);
        System.out.println("getDelivery " + getDelivery);
        System.out.println("getDiscount " + getDiscount);
        System.out.println("getTax " + getTax);
        System.out.println("getTotalDue " + getTotalDue);


    }


}

