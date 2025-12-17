package login;

import java.util.ArrayList;
import java.util.Scanner;

public class ProductDriverProgram {

    private static final String[] ProductDriverProgramMenu = {"Product", "FoodProduct"};

    static ArrayList<Product> products = Product.readProductFile();
    static ArrayList<FoodProduct> foodProducts = FoodProduct.readFoodProductFile();
    static ArrayList<Supplier> suppliers = Supplier.readSupplierFile();

    private static final String[] ProductMenu = {"View All Products Details", "Set Product Details", "Search Products", "Add Product", "Delete Product"};
    private static final String[] FoodProductMenu = {"View All Food Products Details", "Set Food Product Details", "Search Food Products", "Add Food Product", "Delete Food Product"};

    private static final String[] SearchByProductCategory = {"Product ID", "Product Name", "Quantity", "Unit Price", "Supplier ID"};
    private static final String[] SearchByFoodProductCategory = {"Food Product ID", "Food Product Name", "Quantity", "Unit Price", "Supplier ID","Produce Date","Expired Date"};

    private static final String[] ProductDataModifyOptions = {"Product Name", "Unit Price", "Supplier ID"};
    private static final String[] FoodProductDataModifyOptions = {"Food Product Name", "Unit Price", "Supplier ID"};

    static Scanner sc = new Scanner(System.in);

    public static void productDriverMenu() {
        int menuChoice;
        do {
            menuChoice = Util.displayMenu(ProductDriverProgramMenu, "Product Category");
            switch (menuChoice) {
                case 0:
                    break;
                case 1:
                    productMenu();
                    break;
                case 2:
                    foodProductMenu();
                    break;
            }
        } while (menuChoice != 0);
    }

    public static void productMenu() {
        int prodMenu;
        int index;
        int modifyMenu;
        String tempID;

        //variable 
        String name;
        double unitPrice;
        String supplierID;
        boolean existSupID = false;

        do {
            prodMenu = Util.displayMenu(ProductMenu, "Product Menu");

            switch (prodMenu) {
                case 0:
                    break;
                case 1:
                    Product.prodDetails(products);
                    Util.pressEnter();
                    break;
                case 2:
                    index = -1;
                    System.out.print("Please enter the Product ID : ");
                    tempID = sc.nextLine();

                    for (Product product : products) {
                        if (product.getProdID().equalsIgnoreCase(tempID)) {
                            index = products.indexOf(product);
                            break;
                        }
                    }

                    //back to menu
                    if (index == -1) {
                        System.out.println("Invalid Index");
                        continue;
                    }

                    Util.printLine();
                    System.out.println(products.get(index).displayDetails());
                    Util.printLine();

                    Product product = products.get(index);//reference address
                    modifyMenu = Util.displayMenu(ProductDataModifyOptions, "Modify Details Menu");
                    switch (modifyMenu) {
                        case 0:
                            break;
                        case 1:
                            System.out.print("Please enter new Product Name: ");
                            name = sc.nextLine();
                            if (!name.isBlank()) {
                                product.setProdName(name);
                                if (Product.writeProductFile(products)) {
                                    System.out.println("Product Name record successfully!");
                                }
                            } else {
                                System.out.println("Don't fill in blank!");
                            }
                            break;
                        case 2:
                            System.out.print("Please enter new Product Unit Price: ");
                            unitPrice = Util.checkDouble();
                            product.setProdUnitPrice(unitPrice);
                            if (Product.writeProductFile(products)) {
                                System.out.println("Product Unit Price record successfully!");
                            }
                            break;
                        case 3:
                            do {
                                System.out.print("Please enter new Supplier ID: S");
                                int ID = Util.checkDigit();
                                supplierID = String.format("S%03d", ID);
                                for (Supplier supplier : suppliers) {
                                    if (supplierID.equalsIgnoreCase(supplier.getSupplierID())) {
                                        product.setProdSupplierID(supplierID);
                                        System.out.println("Supplier has been successfully change.");
                                        existSupID = true;
                                        break;
                                    }
                                }
                                if (existSupID == false) {
                                    System.out.println("Supplier does not exist!");
                                }
                            } while (existSupID == false);
                            if (!Product.writeProductFile(products)) {
                                System.out.println("Wrote file unsuccessfully...... ");
                            }
                            break;
                        default:
                            break;
                    }
                    break;
                case 3:
                    index = Util.displayMenu(SearchByProductCategory, "Searching Category :");
                    switch (index) {
                        case 0:
                            break;
                        case 1:
                            Product.searchByProdID(products);
                            break;
                        case 2:
                            Product.searchByName(products);
                            break;
                        case 3:
                            Product.searchByQuantity(products);

                            break;
                        case 4:
                            Product.searchByUnitPrice(products);
                            break;
                        case 5:
                            Product.searchBySupplierID(products);
                            break;
                        default:
                            break;
                    }
                    break;
                case 4:
                    Product.addProducts(products, suppliers);
                    break;
                case 5:
                    Product.deleteProduct(products);
                    break;
                default:
                    break;
            }
        } while (prodMenu != 0);
    }

    public static void foodProductMenu() {
        int prodMenu;
        int index;
        int modifyMenu;
        String tempID;

        //variable 
        String name;
        double unitPrice;
        String supplierID;
        boolean existSupID = false;

        do {
            prodMenu = Util.displayMenu(FoodProductMenu, "Food Product Menu");

            switch (prodMenu) {
                case 0:
                    break;
                case 1:
                    FoodProduct.prodFoodDetails(foodProducts);
                    Util.pressEnter();
                    break;
                case 2:
                    index = -1;
                    System.out.print("Please enter the Food Product ID : ");
                    tempID = sc.nextLine();

                    for (FoodProduct foodProduct : foodProducts) {
                        if (foodProduct.getProdID().equalsIgnoreCase(tempID)) {
                            index = foodProducts.indexOf(foodProduct);
                            break;
                        }
                    }

                    //back to menu
                    if (index == -1) {
                        System.out.println("Invalid Index");
                        continue;
                    }

                    Util.printLine();
                    System.out.println(foodProducts.get(index).displayDetails());
                    Util.printLine();

                    Product foodProduct = foodProducts.get(index);//reference address
                    modifyMenu = Util.displayMenu(FoodProductDataModifyOptions, "Modify Details Menu");
                    switch (modifyMenu) {
                        case 0:
                            break;
                        case 1:
                            System.out.print("Please enter new Food Product Name: ");
                            name = sc.nextLine();
                            if (!name.isBlank()) {
                                foodProduct.setProdName(name);
                                if (FoodProduct.writeFoodProductFile(foodProducts)) {
                                    System.out.println("Food Product Name record successfully!");
                                }
                            } else {
                                System.out.println("Don't fill in blank!");
                            }
                            break;
                        case 2:
                            System.out.print("Please enter new Food Product Unit Price: ");
                            unitPrice = Util.checkDouble();
                            foodProduct.setProdUnitPrice(unitPrice);
                            if (FoodProduct.writeFoodProductFile(foodProducts)) {
                                System.out.println("Food Product Unit Price record successfully!");
                            }
                            break;
                        case 3:
                            do {
                                System.out.print("Please enter new Supplier ID: S");
                                int ID = Util.checkDigit();
                                supplierID = String.format("S%03d", ID);
                                for (Supplier supplier : suppliers) {
                                    if (supplierID.equalsIgnoreCase(supplier.getSupplierID())) {
                                        foodProduct.setProdSupplierID(supplierID);
                                        System.out.println("Supplier has been successfully change.");
                                        existSupID = true;
                                        break;
                                    }
                                }
                                if (existSupID == false) {
                                    System.out.println("Supplier ID does not exist!");
                                }
                            } while (existSupID == false);
                            if (!FoodProduct.writeFoodProductFile(foodProducts)) {
                                System.out.println("Wrote File unsuccessfully......");
                            }
                            break;
                        default:
                            break;
                    }
                    break;
                case 3:
                    index = Util.displayMenu(SearchByFoodProductCategory, "Searching Category: ");
                    switch (index) {
                        case 0:
                            break;
                        case 1:
                            FoodProduct.searchByFoodProdID(foodProducts);
                            break;
                        case 2:
                            FoodProduct.searchByFoodName(foodProducts);
                            break;
                        case 3:
                            FoodProduct.searchByFoodQuantity(foodProducts);
                            break;
                        case 4:
                            FoodProduct.searchByFoodUnitPrice(foodProducts);
                            break;
                        case 5:
                            FoodProduct.searchByFoodSupplierID(foodProducts);
                            break;
                        case 6:
                            FoodProduct.searchByFoodProduceDate(foodProducts);
                            break;
                        case 7:
                            FoodProduct.searchByFoodExpiredDate(foodProducts);
                            break;
                        default:
                            break;
                    }
                    break;
                case 4:
                    FoodProduct.addFoodProducts(foodProducts, suppliers);
                    break;
                case 5:
                    FoodProduct.deleteFoodProduct(foodProducts);
                    break;
                default:
                    break;
            }
        } while (prodMenu != 0);
    }
}
