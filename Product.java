package login;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

class Product {

    // Instance variables to hold product details
    private String prodID;
    private String prodName;
    private double prodUnitPrice;
    private int prodQuantity;
    private String prodSupplierID;

    static Scanner sc = new Scanner(System.in);

    // Default constructor
    public Product() {
    }

    public Product(String prodID, int prodQuantity) {
        this.prodID = prodID;
        this.prodQuantity = prodQuantity;
    }

    // Constructor to initialize product details
    public Product(String prodID, String prodName, double prodUnitPrice, int prodQuantity, String prodSupplierID) {
        this.prodID = prodID;
        this.prodName = prodName;
        this.prodUnitPrice = prodUnitPrice;
        this.prodQuantity = prodQuantity;
        this.prodSupplierID = prodSupplierID;
    }

    //Variable gettle
    public String getProdID() {
        return prodID;
    }

    public String getProdName() {
        return prodName;
    }

    public double getProdUnitPrice() {
        return prodUnitPrice;
    }

    public int getProdQuantity() {
        return prodQuantity;
    }

    public String getProdSupplierID() {
        return prodSupplierID;
    }

    //Variable settle
    public void setProdID(String prodID) {
        this.prodID = prodID;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public void setProdQuantity(int prodQuantity) {
        this.prodQuantity = prodQuantity;
    }

    public void setProdUnitPrice(double prodUnitPrice) {
        this.prodUnitPrice = prodUnitPrice;
    }

    public void setProdSupplierID(String prodSupplierID) {
        this.prodSupplierID = prodSupplierID;
    }

    //Increase product quantity(stock)
    public void addProdQuantity(int addQuantity) {
        this.prodQuantity += addQuantity;
    }

    //Decrease product quantity(stock)
    public void decProdQuantity(int decQuantity) {
        this.prodQuantity -= decQuantity;
    }

    public static void prodDetails(ArrayList<Product> products) {
        Util.printLine();
        Util.header();
        Util.printLine();

        for (Product product : products) {
            System.out.println(product);
        }
        Util.printLine();
    }

    //Add new product
    public static void addProducts(ArrayList<Product> products, ArrayList<Supplier> suppliers) {
        //variable
        String addProdID;
        String addProdName;
        String addSupplierID;
        double addUnitPrice;

        boolean existSupID = false;

        String sureToAdd;

        //store product
        Product addProduct = new Product();

        //auto generate id
        String lastID = products.get(products.size() - 1).getProdID();
        String IDnumber = lastID.substring(2, 4); // Extract digits from ID
        int newIDnumber = Integer.parseInt(IDnumber) + 1; // Increment the ID number
        addProdID = String.format("P%03d", newIDnumber); // Create new ID
        addProduct.setProdID(addProdID);

        //input product name
        System.out.print("Please enter product name : ");
        addProdName = sc.nextLine();
        addProduct.setProdName(addProdName);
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
        addProduct.setProdSupplierID(addSupplierID);
        System.out.println(" ");

        //input unit price
        System.out.print("Please enter product unit price : ");
        addUnitPrice = Util.checkDouble();
        addProduct.setProdUnitPrice(addUnitPrice);
        System.out.println(" ");

        //default qty is 0
        addProduct.setProdQuantity(0);

        System.out.print("Are you sure you want to add this product? (Enter 1 for yes): ");
        sureToAdd = sc.nextLine();
        if (sureToAdd.equals("1")) {
            System.out.println("");
            products.add(addProduct);

            if (writeProductFile(products)) {
                System.out.println("Successfully wrote to file!");
                System.out.println(" ");
            } else {
                System.out.println("Writting file error! Product remove...");
                products.remove(products.size() - 1);
            }
        } else {
            System.out.println("Add Product Canceled......");
        }
    }

//get product details from text file
    public static ArrayList<Product> readProductFile() {
        //get file path
        File file = new File("Product.txt");

        //store product
        ArrayList<Product> readProducts = new ArrayList<>();

        // Read file
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String dataLine;
            while ((dataLine = reader.readLine()) != null) {
                String[] tempData = dataLine.split("\\|");
                if (tempData.length == 5) {
                    Product tempProduct = new Product(
                            tempData[0],//prod id
                            tempData[1],//name
                            Double.parseDouble(tempData[2]),//unit price
                            Integer.parseInt(tempData[3]),//qty
                            tempData[4]//sup id
                    );
                    readProducts.add(tempProduct);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return readProducts;
    }

    // write products to a file
    public static boolean writeProductFile(ArrayList<Product> products) {
        boolean checkStatus = false;
        // Get File path
        File file = new File("Product.txt");

        // Write file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Product product : products) {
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
        return String.format("%-11s %-20s %-11.2f %-10d %-15s",
                prodID, prodName, prodUnitPrice, prodQuantity, prodSupplierID);
    }

    //Format to write back text file
    public String toFileFormat() {
        return prodID + "|" + prodName + "|" + prodUnitPrice + "|" + prodQuantity + "|" + prodSupplierID;
    }
    
    public String displayDetails(){
        return String.format("Product ID: %s\nProduct Name: %s\nProduct Unit Price: %s\nProduct Quantity: %s\nSupplier ID: %s\n", prodID,prodName,prodUnitPrice,prodQuantity,prodSupplierID);
    }

    //search product with condition
    public static void searchByProdID(ArrayList<Product> products) {
        String prodID;
        boolean found = false;

        System.out.print("Please enter Product ID :P");
        prodID = sc.nextLine();

        Util.printLine();
        Util.header();
        for (Product product : products) {
            if (product.getProdID().toLowerCase().contains(prodID.toLowerCase())) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found for Product ID: " + prodID);
        }
        Util.printLine();

        System.out.println("");
    }

    public static void searchByName(ArrayList<Product> products) {
        String name;
        boolean found = false;

        System.out.print("Please enter Product Name :");
        name = sc.nextLine();

        Util.printLine();
        Util.header();
        for (Product product : products) {
            if (product.getProdName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found containing name: " + name);
        }
        Util.printLine();

        System.out.println("");
    }

    public static void searchByQuantity(ArrayList<Product> products) {
        int qtyMin;
        int qtyMax;
        boolean found = false;

        System.out.print("Please enter Min Quantity :");
        qtyMin = Util.checkDigit();
        System.out.print("Please enter Max Quantity :");
        qtyMax = Util.checkDigit();

        Util.printLine();
        Util.header();
        for (Product product : products) {
            if (product.getProdQuantity() >= qtyMin && product.getProdQuantity() <= qtyMax) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found with quantity between " + qtyMin + " and " + qtyMax);
        }
        Util.printLine();

        System.out.println("");
    }

    public static void searchByUnitPrice(ArrayList<Product> products) {
        double UnitPriceMin;
        double UnitPriceMax;
        boolean found = false;

        System.out.print("Please enter Min Unit Price :");
        UnitPriceMin = Util.checkDouble();
        System.out.print("Please enter Max Unit Price :");
        UnitPriceMax = Util.checkDouble();

        Util.printLine();
        Util.header();
        for (Product product : products) {
            if (product.getProdUnitPrice() >= UnitPriceMin && product.getProdUnitPrice() <= UnitPriceMax) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found with unit price between " + UnitPriceMin + " and " + UnitPriceMax);
        }
        Util.printLine();

        System.out.println("");
    }

    public static void searchBySupplierID(ArrayList<Product> products) {
        String supplierID;
        boolean found = false;

        System.out.print("Please enter Supplier ID :S");
        supplierID = sc.nextLine();

        Util.printLine();
        Util.header();
        for (Product product : products) {
            if (product.getProdSupplierID().toLowerCase().contains(supplierID.toLowerCase())) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found for Supplier ID: " + supplierID);
        }
        Util.printLine();

        System.out.println("");
    }

    public static void deleteProduct(ArrayList<Product> products) {
        int id;
        String searchID;
        int index = -1;
        String sureToDelete;
        boolean existID = false;

        System.out.print("Please enter the Product ID to delete: P");
        id = Util.checkDigit();
        searchID = String.format("P%03d", id);

        for (Product searchProduct : products) {
            if (searchID.equals(searchProduct.getProdID())) {
                if (searchProduct.getProdQuantity() == 0) {
                    index = products.indexOf(searchProduct);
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
            System.out.println(products.get(index));
            Util.printLine();
            
            System.out.println("");
            
            System.out.print("Are you sure you want to delete this product? (Enter 1 for yes):");
            sureToDelete = sc.nextLine();
            if (sureToDelete.equals("1")) {
                products.remove(index);
                if (writeProductFile(products)) {
                    System.out.printf("Succesfully delete product with ID %s\n", searchID);
                } else {
                    System.out.println("Write file unsuccesfully....");
                }
            } else {
                System.out.println("Delete product cancelled......");
            }
        }
    }

    
            public void displayProductDetails(Product product){
        System.out.printf("%-60s: %-20s\n", "Product ID", product.getProdID());
        System.out.printf("%-60s: %-20s\n", "Product Name", product.getProdName());
        System.out.printf("%-60s: %-20.2f\n", "Product Unit Price", product.getProdUnitPrice());
        System.out.printf("%-60s: %-20d\n", "Product Stock Quantity", product.getProdQuantity());
        System.out.printf("%-60s: %-20s\n", "Supplier ID", product.getProdSupplierID());



    }
}
