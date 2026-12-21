package com.Constructor;
class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

    // No-argument constructor
    BankAccount() {

        accountNumber = 101103;
        holderName = "Aarish";
        balance = 5000.50;
    }

    // Display method
    void displayAccount() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

public class No_Argument_Constructor {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();
        BankAccount b2 = new BankAccount();

        b1.displayAccount();

        System.out.println("------------------------");

        b2.displayAccount();
    }
}
