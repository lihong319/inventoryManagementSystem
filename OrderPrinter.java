/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login;

/**
 *
 * @author Ng Kai Jet
 */
import java.util.ArrayList;

public class OrderPrinter {

    private final ArrayList<Product> prod;
    private final ArrayList<PurchaseOrder> purOrder;
    private final ArrayList<FoodProduct> Fprod;

    // Constructor to initialize the necessary data
    public OrderPrinter(ArrayList<Product> prod, ArrayList<PurchaseOrder> purOrder, ArrayList<FoodProduct> Fprod) {
        this.prod = prod;
        this.purOrder = purOrder;
        this.Fprod=Fprod;
    }

    public void showOrderSummary(String productID, int qty, String supplierID, double total) {
        System.out.println("===============================");
        System.out.println("Order Summary:");
        System.out.printf("- Product ID   : %s\n", productID);
        System.out.printf("- Quantity     : %02d\n", qty);
        System.out.printf("- Supplier ID  : %s\n", supplierID);
        System.out.printf("- Total Amount : RM%6.2f\n", total);
        System.out.println("===============================");
    }

    public void printAvailableOrderIDs() {
        System.out.println("Not Found Purchased Order ID. Please enter again!!!");
        System.out.println("Available Purchase Order IDs:");
        purOrder.forEach(order -> System.out.print(order.getOrderID() + ", "));
        System.out.println();
    }

    public void printAvailableProduct(String header, String emptyString) {
        System.out.println("Available Item:");
        System.out.println(header + "=============");
        for (Product p1 : prod) {
            if (!p1.getProdSupplierID().contains(emptyString)) {
                System.out.print(p1 + " |"+'\n');
            }
        }
        System.out.println();
        System.out.println(header + "=============");
    }

    public void printFunctionName(String header, String str) {
        System.out.println(header);
        System.out.printf("%32s%s\n", "", str);
        System.out.println(header);
    }

    public void printCalTotal(String ID, double total, String tableHeader, String column) {
        System.out.println(tableHeader);
        System.out.println(column);
        System.out.println(tableHeader);

        for (PurchaseOrder purchaseOrder : purOrder) {
            if (purchaseOrder.getOrderID().equals(ID)) {
                System.out.println(purchaseOrder);
            }
        }
        System.out.println(tableHeader);
        System.out.printf("| %-12s %64s RM%.2f |\n", "Total", "", total);

        System.out.println(tableHeader);
    }

    public void printAvailableItem(String str, String header) {
        System.out.println("Available Item:");
        System.out.println(header);
        for (Product product : prod) {
            if (product.getProdSupplierID().equals(str)) {
                System.out.println(product);
            }
        }
        for (FoodProduct foodProduct : Fprod) {
            if (foodProduct.getProdSupplierID().equals(str)) {
                System.out.println(foodProduct);
            }
        }
        System.out.println(header);
    }

    public void display(double[] subTotal, String ID,String tableHeader,String column,String header) {
        double total = 0;
        for (double v : subTotal) {
            total += v;
        }
        System.out.println(tableHeader);
        System.out.println(column);
        System.out.println(tableHeader);

        for (PurchaseOrder purchaseOrder : purOrder) {
            if (purchaseOrder.getOrderID().equals(ID)) {
                System.out.println(purchaseOrder);
            }
        }
        System.out.println(tableHeader);
        System.out.printf("| %-20s %61s RM%.2f  |\n", "Total", "", total);
        System.out.println(tableHeader);
        System.out.println(header);

    }
    public void printAvailableFoodProducts(String header, String emptyString){

        System.out.println("Available Item:");
        System.out.println(header + "=============");
        for (FoodProduct fp : Fprod) {
            if (!fp.getProdSupplierID().contains(emptyString)) {
                System.out.print(fp + " |"+'\n');
            }
        }
        System.out.println();
        System.out.println(header + "=============");
    }
}

