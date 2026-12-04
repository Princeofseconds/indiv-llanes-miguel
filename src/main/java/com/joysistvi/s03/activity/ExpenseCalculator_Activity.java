package com.joysistvi.s03.activity;

public class ExpenseCalculator_Activity {
    public static void main(String[] args) {
        double income = 50000;
        double foodAllowance = 15000;
        double transportation = 2500;
        double rent = 4500;
        double utilityBill = 3500;

        double expense;
        double percentage;
        double balance;

        String MONTHLY_EXPENSE_BREAKDOWN = "                MONTHLY EXPENSE BREAKDOWN";
        String Design1 = "============================================================";
        String Design2 = "------------------------------------------------------------";

        System.out.println(Design1);
        System.out.println(MONTHLY_EXPENSE_BREAKDOWN);
        System.out.println(Design1);
        expense = (foodAllowance + transportation + rent + utilityBill);
        //System.out.printf("Total expense is %.2f", expense);
        System.out.printf("Total Income         : %.2f", income);
        System.out.println();
        System.out.println(Design2);

        percentage = (foodAllowance / income) * 100;
        System.out.printf("Food Allowance       : %.1f", percentage);
        System.out.println("%");

        percentage = (transportation / income) * 100;
        System.out.printf("Transportation       : %.1f", percentage);
        System.out.println("%");

        percentage = (rent / income) * 100;
        
        System.out.printf("Rent                 : %.1f", percentage);
        System.out.println("%");

        percentage = (utilityBill / income) * 100;
        System.out.printf("Utility Bill         : %.1f", percentage);
        System.out.println("%");

        System.out.println(Design2);

        balance = income - expense;

        System.out.printf("Remaining balance    : %.2f", balance);
        System.out.println();
        System.out.println(Design1);


    }
}
