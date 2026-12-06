package org.example;
// Homework 3

public class Check2 {

    public double getTotalCost(double pricePerUnit, int quantity) {
        double totalCost;
        totalCost = pricePerUnit * quantity;
        return totalCost;
    }

    public double getWeightPerUnit(int quantity, double weightPerUnit) {
        double totalWeight;
        totalWeight = quantity * weightPerUnit;
        return totalWeight;
    }

    public double getDelivery(double totalWeight) {

        double delivery = 5;
        if (totalWeight >= 2) {
            delivery = 12;
        }
        return delivery;

    }


    public double getDiscount(double totalCost, boolean hasDiscount) {

        double discount = 0;
        if (totalCost >= 50 && hasDiscount) {
            discount = totalCost * 0.1;
        }
        return discount;
    }

    public double getTax(double totalCost, boolean hasDiscount) {

        double tax = 0;
        if (totalCost >= 100 && !hasDiscount) {
            tax = totalCost * 0.1;
        }
        return tax;
    }

    public double getTotalDue(double totalCost, boolean hasDiscount, double totalWeightUnit) {

        double discount = 0;
        if (totalCost >= 50 && hasDiscount) {
            discount = totalCost * 0.1;
        }

        double delivery = 5;
        if (totalWeightUnit >= 2) {
            delivery = 12;
        }
        double tax = 0;
        if (totalCost >= 100 && !hasDiscount) {
            tax = totalCost * 0.1;
        }
        double totalDue;

        totalDue = totalCost - discount + delivery + tax;

        return totalDue;

    }
}


