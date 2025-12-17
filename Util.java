package login;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Util {

    static Scanner sc = new Scanner(System.in);

    //check input is digit but not character
    public static int checkDigit() {
        //variable
        int digit = 0;
        boolean check = false;
        do {
            try {
                digit = sc.nextInt();
                check = true;
            } catch (InputMismatchException e) {
                System.out.println("Please enter digit!");
                System.out.print("Enter: ");
                sc.next();
            }
        } while (check != true);
        return digit;
    }

    public static double checkDouble() {
        //variable
        double digit = 0;
        boolean check = false;
        do {
            try {
                digit = sc.nextDouble();
                check = true;
            } catch (InputMismatchException e) {
                System.out.println("Please enter digit!");
                System.out.print("Enter: ");
                sc.next();
            }
        } while (check != true);
        return digit;
    }

    //check date format
    public static boolean checkDate(int day, int month, int year) {
        boolean check = true;

        //check date format
        if (year < 2000) {
            check = false;
        }
        if (month < 1 || month > 12) {
            check = false;
        }
        if (day < 1) {
            check = false;
        }
        if ((month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12) && day > 31) {
            check = false;
        }
        if ((month == 4 || month == 6 || month == 9 || month == 11) && day > 30) {
            check = false;
        }
        if (month == 2 && day > 28) {
            check = false;
        }
        return check;
    }

    public static int displayMenu(String[] menuOptions, String categoryMenu) {
        int index;
        boolean check = false;

        //print menu
        System.out.println(" ");
        Util.printLine();
        System.out.println(categoryMenu);

        for (int i = 0; i < menuOptions.length; i++) {
            System.out.printf("%d. %s\n", i + 1, menuOptions[i]);
        }
        System.out.println("0. Exit/Back");

        //user input
        do {
            System.out.print("Enter: ");
            index = Util.checkDigit();

            System.out.println(" ");

            if (index < 0 || index > menuOptions.length) {
                System.out.printf("Please enter digit in range(0 - %d)\n", menuOptions.length);
                continue;
            }

            check = true;
        } while (check = false);
        return index;
    }

    public static void printLine() {
        for (int i = 0; i < 130; i++) {
            System.out.print("=");
        }
        System.out.println(" ");
    }

    public static void pressEnter() {
        Scanner enter = new Scanner(System.in);//avoid input buffer so open a new scanner
        System.out.println(" ");
        System.out.println("Press enter to continue......");
        enter.nextLine();
        System.out.println(" ");
    }

    public static void header() {
        System.out.printf("%-11s %-20s %-11s %-10s %-15s\n", "Product ID", "Name", "Unit Price", "Quantity", "Supplier ID");
    }

    public static void headerFood() {
        System.out.printf("%-11s %-20s %-11s %-10s %-15s %-16s %-15s\n", "Product ID", "Name", "Unit Price", "Quantity", "Supplier ID", "Production Date", "Expired Date");
    }

}

