package org.example;

import java.util.Scanner;

public class Calculator3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What is your annuity value?");
        double PMT = scanner.nextDouble();
        System.out.println("What is your expected interest rate");
        double interestRate = (scanner.nextFloat()/12)/100;
        System.out.println("How many years?");
        int numYears = scanner.nextInt()*12;
        double presentValue = PMT * ((1-(Math.pow((1+interestRate), (numYears*-1))))/ interestRate);
        System.out.println("To fund an annunity that pays $"+PMT+" monthly for "
                + numYears/12
                +" and earns an expected "+ interestRate*12*100
                + " interest, you would need to invest $"+presentValue+" today.");
    }
}
