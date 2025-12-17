/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FoodProduct extends Product {

    private int productionDay;
    private int productionMonth;
    private int productionYear;

    private int expiredDay;
    private int expiredMonth;
    private int expiredYear;

    static Scanner sc = new Scanner(System.in);

    FoodProduct() {

    }

    public FoodProduct(int productionDay, int productionMonth, int productionYear, int expiredDay, int expiredMonth, int expiredYear) {
        this.productionDay = productionDay;
        this.productionMonth = productionMonth;
        this.productionYear = productionYear;
        this.expiredDay = expiredDay;
        this.expiredMonth = expiredMonth;
        this.expiredYear = expiredYear;
    }

    public FoodProduct(String prodID, String prodName, double prodUnitPrice, int prodQuantity, String prodSupplierID, int productionDay, int productionMonth, int productionYear, int expiredDay, int expiredMonth, int expiredYear) {
        super(prodID, prodName, prodUnitPrice, prodQuantity, prodSupplierID);
        this.productionDay = productionDay;
        this.productionMonth = productionMonth;
        this.productionYear = productionYear;
        this.expiredDay = expiredDay;
        this.expiredMonth = expiredMonth;
        this.expiredYear = expiredYear;
    }

    public int getProductionDay() {
        return productionDay;
    }

    public int getProductionMonth() {
        return productionMonth;
    }

    public int getProductionYear() {
        return productionYear;
    }

    public int getExpiredDay() {
        return expiredDay;
    }

    public int getExpiredMonth() {
        return expiredMonth;
    }

    public int getExpiredYear() {
        return expiredYear;
    }

    public void setProductionDay(int productionDay) {
        this.productionDay = productionDay;
    }

    public void setProductionMonth(int productionMonth) {
        this.productionMonth = productionMonth;
    }

    public void setProductionYear(int productionYear) {
        this.productionYear = productionYear;
    }

    public void setExpiredDay(int expiredDay) {
        this.expiredDay = expiredDay;
    }

    public void setExpiredMonth(int expiredMonth) {
        this.expiredMonth = expiredMonth;
    }

    public void setExpiredYear(int expiredYear) {
        this.expiredYear = expiredYear;
    }

    //print product details, to string override here
    public static void prodFoodDetails(ArrayList<FoodProduct> foodProducts) {
        Util.printLine();
        Util.headerFood();
        Util.printLine();

        for (FoodProduct product : foodProducts) {
            System.out.println(product);
        }
        Util.printLine();
    }

    //add new product
    public static void addFoodProducts(ArrayList<FoodProduct> foodProducts, ArrayList<Supplier> suppliers) {
        int produceDay = 0;
        int produceMonth = 0;
        int produceYear = 0;

        int expDay = 0;
        int expMonth = 0;
        int expYear = 0;

        String addProdName;
        String addSupplierID;
        double addUnitPrice;

        boolean existSupID = false;
        boolean checkDate;
        boolean invalidDate;//expired date must after production date

        String sureToAdd;

        //Product that want to add
        FoodProduct addFoodProduct = new FoodProduct();

        //auto generate id
        String lastID = foodProducts.get(foodProducts.size() - 1).getProdID();
        String IDnumber = lastID.substring(3, 5); // Extract digits from ID
        int newIDnumber = Integer.parseInt(IDnumber) + 1; // Increment the ID number
        String tempProdID = String.format("FP%03d", newIDnumber); // Create new ID
        addFoodProduct.setProdID(tempProdID);

        //input product name
        System.out.print("Please enter product name : ");
        addProdName = sc.nextLine();
        addFoodProduct.setProdName(addProdName);
        System.out.println(" ");

        //input supplier id
        do {
            System.out.print("Please enter product supplierID : ");
            addSupplierID = sc.nextLine();
            for (Supplier supplier : suppliers) {
                if (addSupplierID.equalsIgnoreCase(supplier.getSupplierID())) {
                    existSupID = true;
                    break;
                }
            }
            if (existSupID != true) {
                System.out.println("Please enter valid Supplier ID");
                System.out.println(" ");
            }
        } while (existSupID != true);
        addFoodProduct.setProdSupplierID(addSupplierID);
        System.out.println(" ");
        System.out.println(" ");

        invalidDate = false;
        do {
            checkDate = false;
            do {
                System.out.print("Please enter Production Day: ");
                produceDay = Util.checkDigit();
                addFoodProduct.setProductionDay(produceDay);

                System.out.print("Please enter Production Month: ");
                produceMonth = Util.checkDigit();
                addFoodProduct.setProductionMonth(produceMonth);

                System.out.print("Please enter Production Year: ");
                produceYear = Util.checkDigit();
                addFoodProduct.setProductionYear(produceYear);
                if (Util.checkDate(produceDay, produceMonth, produceYear)) {
                    checkDate = true;
                } else {
                    System.out.println("Invalid Date!");
                }
            } while (checkDate != true);
            System.out.println(" ");

            checkDate = false;
            do {
                System.out.print("Please enter Expired Day: ");
                expDay = Util.checkDigit();
                addFoodProduct.setExpiredDay(expDay);

                System.out.print("Please enter Expired Month: ");
                expMonth = Util.checkDigit();
                addFoodProduct.setExpiredMonth(expMonth);

                System.out.print("Please enter Expired Year: ");
                expYear = Util.checkDigit();
                addFoodProduct.setExpiredYear(expYear);
                if (Util.checkDate(expDay, expMonth, expYear)) {
                    checkDate = true;
                } else {
                    System.out.println("");
                    System.out.println("Invalid Date!");
                    System.out.println("");
                }
            } while (checkDate != true);
            System.out.println(" ");

            if (expYear > produceYear) {
                invalidDate = true;
            } else if (expYear <= produceYear && expMonth >= (produceMonth + 1)) {
                invalidDate = true;
            } else {
                System.out.println("The expired date of the product must at least one month more than the production date!");
                System.out.println(" ");
            }
        } while (invalidDate != true); //input unit price
        System.out.println(
                " ");

        System.out.print("Please enter product unit price : ");
        addUnitPrice = Util.checkDouble();

        addFoodProduct.setProdUnitPrice(addUnitPrice);

        System.out.println(" ");

        //default qty is 0
        addFoodProduct.setProdQuantity(0);

        System.out.print("Are you sure you want to add this food product? (Enter 1 for yes): ");
        sureToAdd = sc.nextLine();
        if (sureToAdd.equals("1")) {
            System.out.println("");
            foodProducts.add(addFoodProduct);

            if (writeFoodProductFile(foodProducts)) {
                System.out.println("Successfully wrote to file!");
                System.out.println(" ");
            } else {
                System.out.println("Writting file error! Product remove...");
                foodProducts.remove(foodProducts.size() - 1);
            }
        } else {
            System.out.println("Add Food Product Canceled......");
        }
    }

//get product details from text file
    public static ArrayList<FoodProduct> readFoodProductFile() {
        //get file path
        File file = new File("FoodProduct.txt");

        //store product
        ArrayList<FoodProduct> readFoodProducts = new ArrayList<>();

        // Read file
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String dataLine;
            while ((dataLine = reader.readLine()) != null) {
                String[] tempData = dataLine.split("\\|");
                if (tempData.length == 11) {
                    FoodProduct tempProduct = new FoodProduct(
                            tempData[0],//prod id
                            tempData[1],//name
                            Double.parseDouble(tempData[2]),//unit price
                            Integer.parseInt(tempData[3]),//qty
                            tempData[4],//sup id
                            Integer.parseInt(tempData[5]),//p day
                            Integer.parseInt(tempData[6]),//p month
                            Integer.parseInt(tempData[7]),//p year
                            Integer.parseInt(tempData[8]),//exp day
                            Integer.parseInt(tempData[9]),//exp month
                            Integer.parseInt(tempData[10])//exp yearX
                    );
                    readFoodProducts.add(tempProduct);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return readFoodProducts;
    }

    // write products to a file
    public static boolean writeFoodProductFile(ArrayList<FoodProduct> foodProducts) {
        boolean checkStatus = false;
        // Get File path
        File file = new File("FoodProduct.txt");

        // Write file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (FoodProduct product : foodProducts) {
                writer.write(product.toFileFormat());
                writer.newLine();
            }
            checkStatus = true;
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
        return checkStatus;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" %02d/%02d/%-10d %02d/%02d/%-10d",
                productionDay, productionMonth, productionYear, expiredDay, expiredMonth, expiredYear);
    }

    //Format to write back text file
    @Override
    public String toFileFormat() {
        return super.toFileFormat() + "|" + productionDay + "|" + productionMonth + "|" + productionYear + "|" + expiredDay + "|" + expiredMonth + "|" + expiredYear;
    }

    @Override
    public String displayDetails() {
        return super.displayDetails() + String.format("Production Date: %02d/%02d/%-10d\nExpired Date: %02d/%02d/%-10d\n", productionDay, productionMonth, productionYear, expiredDay, expiredMonth, expiredYear);
    }

    //search product with condition
    public static void searchByFoodProdID(ArrayList<FoodProduct> foodProducts) {
        String prodID;
        boolean found = false;

        System.out.print("Please enter Food Product ID :FP");
        prodID = sc.nextLine();

        Util.printLine();
        Util.headerFood();
        for (FoodProduct product : foodProducts) {
            if (product.getProdID().toLowerCase().contains(prodID.toLowerCase())) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No food products found for Food Product ID: " + prodID);
        }
        Util.printLine();

        System.out.println("");
    }

    public static void searchByFoodName(ArrayList<FoodProduct> foodProducts) {
        String name;
        boolean found = false;

        System.out.print("Please enter Food Product Name :");
        name = sc.nextLine();

        Util.printLine();
        Util.headerFood();
        for (FoodProduct product : foodProducts) {
            if (product.getProdName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No food products found containing name: " + name);
        }
        Util.printLine();

        System.out.println(" ");
    }

    public static void searchByFoodQuantity(ArrayList<FoodProduct> foodProducts) {
        int qtyMin;
        int qtyMax;
        boolean found = false;

        System.out.print("Please enter Min Quantity :");
        qtyMin = Util.checkDigit();
        System.out.print("Please enter Max Quantity :");
        qtyMax = Util.checkDigit();

        Util.printLine();
        Util.headerFood();
        for (FoodProduct product : foodProducts) {
            if (product.getProdQuantity() >= qtyMin && product.getProdQuantity() <= qtyMax) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No food products found with quantity between " + qtyMin + " and " + qtyMax);
        }
        Util.printLine();

        System.out.println(" ");
    }

    public static void searchByFoodUnitPrice(ArrayList<FoodProduct> foodProducts) {
        double UnitPriceMin;
        double UnitPriceMax;
        boolean found = false;

        System.out.print("Please enter Min Unit Price :");
        UnitPriceMin = Util.checkDouble();
        System.out.print("Please enter Max Unit Price :");
        UnitPriceMax = Util.checkDouble();

        Util.printLine();
        Util.headerFood();
        for (FoodProduct product : foodProducts) {
            if (product.getProdUnitPrice() >= UnitPriceMin && product.getProdUnitPrice() <= UnitPriceMax) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found with unit price between " + UnitPriceMin + " and " + UnitPriceMax);
        }
        Util.printLine();

        System.out.println(" ");
    }

    public static void searchByFoodSupplierID(ArrayList<FoodProduct> foodProducts) {
        String supplierID;
        boolean found = false;

        System.out.print("Please enter Supplier ID : S");
        supplierID = sc.nextLine();

        Util.printLine();
        Util.headerFood();
        for (FoodProduct product : foodProducts) {
            if (product.getProdSupplierID().toLowerCase().contains(supplierID.toLowerCase())) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found for Supplier ID: " + supplierID);
        }
        Util.printLine();

        System.out.println(" ");
    }

    public static void searchByFoodProduceDate(ArrayList<FoodProduct> foodProducts) {
        int procMonth;
        int procYear;
        boolean found = false;

        do {
            System.out.print("Please enter Production Month (Enter [0] to ignore enter month (0 - 12)):");
            procMonth = Util.checkDigit();
            System.out.print("Please enter Production Year :");
            procYear = Util.checkDigit();
        } while (procMonth <= 0 && procMonth >= 31);

        Util.printLine();
        Util.headerFood();
        if (procMonth == 0) {
            for (FoodProduct product : foodProducts) {
                if (product.getProductionYear() == procYear) {
                    System.out.println(product);
                    found = true;
                }
            }
        } else {
            for (FoodProduct product : foodProducts) {
                if (product.getProductionMonth() == procMonth && product.getProductionYear() == procYear) {
                    System.out.println(product);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No products found for this Date: " + procMonth + "/" + procYear);
        }
        Util.printLine();

        System.out.println(" ");
    }

    public static void searchByFoodExpiredDate(ArrayList<FoodProduct> foodProducts) {
        int expMonth;
        int expYear;
        boolean found = false;

        do {
            System.out.print("Please enter Expired Month (Enter [0] to ignore enter month (0 - 12)):");
            expMonth = Util.checkDigit();
            System.out.print("Please enter Expired Year :");
            expYear = Util.checkDigit();
        } while (expMonth <= 0 && expMonth >= 31);

        Util.printLine();
        Util.headerFood();
        if (expMonth == 0) {
            for (FoodProduct product : foodProducts) {
                if (product.getExpiredYear() == expYear) {
                    System.out.println(product);
                    found = true;
                }
            }
        } else {
            for (FoodProduct product : foodProducts) {
                if (product.getExpiredMonth() == expMonth && product.getExpiredYear() == expYear) {
                    System.out.println(product);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No products found for this Date: " + expMonth + "/" + expYear);
        }
        Util.printLine();

        System.out.println(" ");
    }

    public static void deleteFoodProduct(ArrayList<FoodProduct> foodProducts) {
        int id;
        String searchID;
        int index = -1;
        String sureToDelete;
        boolean existID = false;

        System.out.print("Please enter the Food Product ID to delete: FP");
        id = Util.checkDigit();
        searchID = String.format("FP%03d", id);

        for (FoodProduct searchProduct : foodProducts) {
            if (searchID.equals(searchProduct.getProdID())) {
                if (searchProduct.getProdQuantity() == 0) {
                    index = foodProducts.indexOf(searchProduct);
                    existID = true;
                } else {
                    index = -1;
                }
                break;
            } else {
                index = -2;
            }

        }

        if (index == -1) {
            System.out.println("Please make sure the quantity of the product is 0 before delete it!");
        }
        if (index == -2) {
            System.out.printf("ID %s not exist.", searchID);
        }

        if (existID == true) {
            Util.printLine();
            Util.headerFood();
            Util.printLine();
            System.out.println(foodProducts.get(index));
            Util.printLine();

            System.out.println("");

            System.out.print("Are you sure you want to delete this product? (Enter 1 for yes):");
            sureToDelete = sc.nextLine();
            if (sureToDelete.equals("1")) {
                foodProducts.remove(index);
                if (writeFoodProductFile(foodProducts)) {
                    System.out.printf("Succesfully delete food product with ID %s\n", searchID);
                } else {
                    System.out.println("Write file unsuccesfully....");
                }
            } else {
                System.out.println("Delete product cancelled......");
            }
        }
    }

    
        public void displayFoodProductDetails (FoodProduct fp){
        System.out.printf("%-60s: %-20s\n", "Food Product ID", fp.getProdID());
        System.out.printf("%-60s: %-20s\n", "Food Product Name", fp.getProdName());
        System.out.printf("%-60s: %-20.2f\n", "Food Product Unit price", fp.getProdUnitPrice());
        System.out.printf("%-60s: %-20d\n", "Food Product Stock Quantity", fp.getProdQuantity());
        System.out.printf("%-60s: %02d/%02d/%04d\n", "Food Product Production Date", fp.getProductionDay(), fp.getProductionMonth(),fp.getProductionYear());
        System.out.printf("%-60s: %02d/%02d/%04d\n", "Food Product Expiry Date", fp.getExpiredDay(), fp.getExpiredMonth(), fp.getExpiredYear());
        System.out.printf("%-60s: %-20s\n", "Supplier ID", fp.getProdSupplierID());



    }

}

