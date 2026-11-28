package org.example.hibernatenativeproject;

import org.example.hibernatenativeproject.entities.TransactionItem;

public class Application {
    public static void main(String[] args) {

        try {
            BusinessService.recordTransaction(
                    TransactionItem.builder()
                            .transactionType("CI")
                            .amount(777)
                            .cellphoneNumber("09052845223")
                            .build()
            );
        } catch (Throwable e) {
            e.printStackTrace();
        }

    }
}