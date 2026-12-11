
package com.mortgage;

public class MortgageCalculator {

    public double calculate(
            double principal,
            double annualRate,
            int years) {

        if (principal <= 0 || annualRate < 0 || years <= 0) {
            throw new IllegalArgumentException(
                    "Invalid mortgage inputs");
        }

        int months = years * 12;
        double monthlyRate = annualRate / 100 / 12;

        if (monthlyRate == 0) {
            return principal / months;
        }

        double factor = Math.pow(1 + monthlyRate, months);

        return principal * monthlyRate * factor / (factor - 1);
    }
}
