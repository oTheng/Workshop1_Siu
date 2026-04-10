package org.example;

import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How much loan did you take out?");
        float principle = scanner.nextFloat(); // p
        System.out.println(principle);
        System.out.println("What is your interest rate?");
        float interestRate = (scanner.nextFloat()/12)/ 100; // r
        System.out.println(interestRate);
        System.out.println("How many years do you want to finish paying the loan?");
        int loanYearly = (scanner.nextInt() * 12); // n
        double monthlyPayment = principle * (interestRate*(Math.pow((interestRate+1), loanYearly))) / (Math.pow((1+interestRate), loanYearly) - 1); // m
        System.out.println("Your total monthly payment is "+ monthlyPayment);
        double totalInterest = (monthlyPayment * loanYearly) - principle;
        System.out.println("Your total interest is" + totalInterest);



    }
}
