/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Report {
    
    Scanner sc = new Scanner(System.in);
    ArrayList<PurchaseOrder> purchasedOrder = new ArrayList<>();

    public void reportFunction(){
        double totalAmount=0;
        LocalDate currentDate= LocalDate.now();
        String day,month,year;
        boolean checkDate=true;
        PurchaseOrder.updateArrayList("PurchasedOrder.txt",purchasedOrder);

        if (purchasedOrder.isEmpty()) {
            System.out.println("No purchase orders available.");
            return;
        }

        do {
            do {
                System.out.print("Please enter the year (2020-2024) to trace the record:");
                year = sc.nextLine().trim();
                if(year.equals("-1")){
                    return;
                }
            } while (validateYear(year));

            do {
                System.out.print("Please enter the month to trace the record:");
                month = sc.nextLine().trim();
                if(month.equals("-1")){
                    return;
                }
            } while (validateMonth(month));
            do {
                System.out.print("Please enter the day to trace the record:");
                day = sc.nextLine().trim();
                if(day.equals("-1")){
                    return;
                }
            } while (validateDay(day, month));


            for(PurchaseOrder pur:purchasedOrder) {
                System.out.println(pur.getOrderdate());
                String[] date =pur.getOrderdate().split("-");

                if(Integer.parseInt(year)==Integer.parseInt(date[0])){
                    if(Integer.parseInt(month)==Integer.parseInt(date[1])){
                        if(Integer.parseInt(day)==Integer.parseInt(date[2].split(" ")[0])){
                            checkDate=false;
                        }
                    }
                }
            }
            if(checkDate){
                System.out.println("The Date Not Found in the Records!!!");
            }
        }while(checkDate);

        System.out.println("=================================================================================================");
        System.out.printf("%32s%s\n", "", "Summary Purchase Order Records");
        System.out.printf("%30s%s to %s\n", "", "From: " + day+"-"+month+"-"+year, "To: " +currentDate);
        System.out.println("=================================================================================================");
        System.out.println("     +------------+---------------------+-------------+------------+-------------+--------------+");
        System.out.println("     | Order ID   | Order Date          | Product ID  | Quantity   | Total Price | Supplier ID  |");
        System.out.println("     +------------+---------------------+-------------+------------+-------------+--------------+");
        for(PurchaseOrder pur:purchasedOrder) {
            String[] date =pur.getOrderdate().split("-");

            if(Integer.parseInt(year)==Integer.parseInt(date[0])){
                if(Integer.parseInt(month)==Integer.parseInt(date[1])){
                    if(Integer.parseInt(day)==Integer.parseInt(date[2].split(" ")[0])){

                        System.out.printf("%5s| %-10s | %-12s | %-11s | %-10s | %-11s | %-12s |\n","",pur.getOrderID(),pur.getOrderdate(),pur.getProductID(),pur.getQty(),pur.getTotal(),pur.getSupplierID());
                        totalAmount+= pur.getTotal();
                    }
                }
            }
        }
        System.out.println("     +------------+---------------------+-------------+------------+-------------+--------------+");
        System.out.println("=================================================================================================");
        System.out.printf("%74s %10s\n", "Total Amount:", "RM" + String.format("%.2f", totalAmount));
        System.out.println("=================================================================================================");
    }

    public static boolean validateYear(String passYear){
        boolean checkYear;
        checkYear=passYear.isEmpty();
        try {
            int input = Integer.parseInt(passYear);

            // Validate that the quantity is between 1 and 200
            if (input < 2020 || input > 2024) {
                System.out.println("Your year must be between 2020 and 2024.");
                checkYear = true;
            }
        } catch (NumberFormatException e) {
            // If the input is not a valid integer, print an error message
            System.out.println("Invalid input! Please enter a numeric value.");
            checkYear = true;
        }
        return checkYear;
    }

    public static boolean validateDay(String passDay, String passMonth) {
        boolean isValid = true;

        if (passDay.isEmpty()) {
            System.out.println("Day cannot be empty.");
            return true;
        }

        try {
            int day = Integer.parseInt(passDay);
            int month = Integer.parseInt(passMonth);

            // Validate day based on the month
            switch (month) {
                case 2: // February
                    if (isLeapYear()) {
                        if (day < 1 || day > 29) {
                            System.out.println("February has 29 days in a leap year. Please enter a day between 1 and 29.");
                            isValid = false;
                        }
                    } else {
                        if (day < 1 || day > 28) {
                            System.out.println("February has 28 days. Please enter a day between 1 and 28.");
                            isValid = false;
                        }
                    }
                    break;
                case 4: case 6: case 9: case 11: // Months with 30 days
                    if (day < 1 || day > 30) {
                        System.out.println("This month has 30 days. Please enter a day between 1 and 30.");
                        isValid = false;
                    }
                    break;
                default: // Months with 31 days
                    if (day < 1 || day > 31) {
                        System.out.println("This month has 31 days. Please enter a day between 1 and 31.");
                        isValid = false;
                    }
                    break;
            }
        } catch (NumberFormatException e) {
            // If the input is not a valid integer, print an error message
            System.out.println("Invalid input! Please enter a numeric value for the day.");
            isValid = false;
        }

        return !isValid; // Returning true indicates invalid input
    }

    private static boolean isLeapYear() {
        int year = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static boolean validateMonth(String month){
        boolean checkMonth;
        checkMonth=month.isEmpty();
        try {
            int input = Integer.parseInt(month);

            // Validate that the quantity is between 1 and 200
            if (input < 1 || input > 12) {
                System.out.println("Your month must be between 1 and 12.");
                checkMonth = true;
            }
        } catch (NumberFormatException e) {
            // If the input is not a valid integer, print an error message
            System.out.println("Invalid input! Please enter a numeric value.");
            checkMonth = true;
        }
        return checkMonth;
    }
}

