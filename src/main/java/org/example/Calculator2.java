package org.example;

import java.util.Scanner;

public class Calculator2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How much are you depositing?");
        double initialDeposit = scanner.nextFloat(); // P
        System.out.println("What is the interest rate?");
        double interestRate = (scanner.nextDouble() /100);
        System.out.println("How many years do you want to leave it there for?");
     //   double interestRateDaily = interestRate / 365;
        int numYears = scanner.nextInt();
        double futureValue = initialDeposit* Math.pow(1+(interestRate/365), numYears*365);
        double totalInterest = futureValue - initialDeposit;
        System.out.println("Your total interest is " + futureValue);
        System.out.println("You would have earned "+ (totalInterest)+" in interest");

    }
}
