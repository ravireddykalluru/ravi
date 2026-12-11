
package com.mortgage;

public class MortgageApplication {

    public static void main(String[] args) {

        double principal = 250000;
        double annualInterestRate = 6.5;
        int loanTermYears = 30;

        MortgageCalculator calculator =
                new MortgageCalculator();

        double monthlyPayment = calculator.calculate(
                principal,
                annualInterestRate,
                loanTermYears
        );

        System.out.println("Mortgage Application");
        System.out.println("--------------------");
        System.out.println("Loan Amount: $" + principal);
        System.out.println("Interest Rate: " + annualInterestRate + "%");
        System.out.println("Loan Term: " + loanTermYears + " years");
        System.out.printf("Monthly Payment: $%.2f%n", monthlyPayment);
    }
}
