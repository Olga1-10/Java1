package org.example;

import java.sql.SQLOutput;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main() {

        Check2 receipt = new Check2();


        System.out.println("getTotalCost " + receipt.getTotalCost(25.50, 4));
        System.out.println("getTotalWeight " + receipt.getWeightPerUnit(4, 0.8));
        System.out.println("getDelivery " + receipt.getDelivery(4, 0.8));
        System.out.println("getDiscount " + receipt.getDiscount(25.50, 4, true));
        System.out.println("getTax " + receipt.getTax(25.50, 4, true));
        System.out.println("getTotalDue " + receipt.getTotalDue(25.50, 4, true, 0.8));



        double pricePerUnit = 25.50; // цена одной единицы товара
        double weightPerUnit = 0.8;  // вес одной единицы в килограммах
        int quantity = 4;            // количество единиц
        boolean hasDiscount = true;   // есть ли льгота на пошлину

// расчет стоимости товаров и общего веса;
        double totalCost = pricePerUnit * quantity;
        double totalWeight = quantity * weightPerUnit;

        // стоимость доставки;
        double delivery = 5;
        if (totalWeight >= 2) {
            delivery = 12;
        }

//расчет скидки;
        double discount = 0;
        if (totalCost >= 50 && hasDiscount) {
            discount = totalCost * 0.1;
        }
        // налог;
        double tax = 0;
        if (totalCost >= 100 && !hasDiscount) {
            tax = totalCost * 0.1;
        }

// итоговая стоимость;
        double totalDue = totalCost - discount + delivery + tax;

        System.out.println("Стоимость товаров:" + totalCost);
        System.out.println("Доставка:" + delivery);
        System.out.println("Налог:" + tax);
        System.out.println("Скидка:" + discount);
        System.out.println("Итого к оплате:" + totalDue);


    }


}

