/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login;

/**
 *
 * @author Ng Kai Jet
 */
import login.Product;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

import static login.Product.readProductFile;
import static login.Product.writeProductFile;
import static login.FoodProduct.readFoodProductFile;
import static login.FoodProduct.writeFoodProductFile;
public class PurchaseOrder {
    Report report = new Report();
    final String emptyString = "Null";
    final String header = "===============================================================================================";
    final String tableHeader = "+------------+------------------------+-------------+------------+-------------+--------------+";
    final String column = "| Order ID   | Order Date             | Product ID  | Quantity   | Total Price | Supplier ID  |";
    final String[] functionName = {"Make Purchase Order", "View Purchase Order Records", "Search Purchase Order", "Cancel Purchase Order Records", "Modify Purchase Order Records"};
    Scanner scan = new Scanner(System.in);
    private String Orderdate;
    private String OrderID;
    private String productID;
    private int qty;
    private double total;
    private String supplierID;
    static ArrayList<PurchaseOrder> purOrder = new ArrayList<>();
    static ArrayList<Product> prod = readProductFile();
    static ArrayList<FoodProduct> Fprod = FoodProduct.readFoodProductFile();
    public int countLine;
    Validation v2 = new Validation();
    OrderPrinter orderPrinter = new OrderPrinter(prod, purOrder,Fprod);
    ZonedDateTime malaysiaTime = ZonedDateTime.now(ZoneId.of("Asia/Kuala_Lumpur"));
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    String formattedDateTime = malaysiaTime.format(formatter);
    PurchaseOrder() {
    }

    PurchaseOrder(String OrderID, String Orderdate, String productID, int qty, double total, String supplierID1) {
        this.OrderID = OrderID;
        this.qty = qty;
        this.productID = productID;
        this.Orderdate = Orderdate;
        this.total = total;
        this.supplierID = supplierID1;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public String getProductID() {
        return productID;
    }

    public void setOrderID(String OrderID) {
        this.OrderID = OrderID;
    }

    public String getOrderID() {
        return OrderID;
    }

    public void setOrderdate(String date) {
        this.Orderdate = date;
    }

    public String getOrderdate() {
        return Orderdate;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public int getQty() {
        return qty;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getSupplierID() {
        return supplierID;
    }

    public void setSupplierID(String supplierID) {
        this.supplierID = supplierID;
    }

    public void menuPurchaseOrder() {
        updateArrayList("PurchasedOrder.txt",purOrder);
        while (true) {
            System.out.println("================================================");
            System.out.printf("%7s%s\n", "", "Welcome to Purchase Order Function");
            System.out.println("================================================");
            System.out.println("1. Make Purchase Order");
            System.out.println("2. View Purchase Order");
            System.out.println("3. Search Purchase Order");
            System.out.println("4. Modify Purchase Order");
            System.out.println("5. Cancel Purchase Order");
            System.out.println("6. Purchase order report");
            System.out.println("7. Exit");
            System.out.println("======================================");
            System.out.print("Please enter your choice: ");
            String inputMenu = scan.nextLine();
            try {
                int choice = Integer.parseInt(inputMenu);
                switch (choice) {
                    case 1:
                        makePurchaseOrder(generateID("PurchasedOrder.txt"));
                        break;
                    case 2:
                        viewPurchaseOrder();
                        break;
                    case 3:
                        searchPurchaseOrder();
                        break;
                    case 4:
                        modifyPurchaseOrder();
                        break;
                    case 5:
                        cancelPurchaseOrder();
                        break;
                    case 6:
                        report.reportFunction();
                    case 7:
                      
                        System.out.println("PurchaseOrder.");
                        return;
                    default:
                        System.out.println("Invalid choice!!!");
                }
            } catch (NumberFormatException e) {
                // If the input is not a valid integer, print an error message
                System.out.println("Invalid input! Please enter a numeric value.");
            }
        }
    }

    public String generateID(String pathName) {
        HashSet<String> arrOrderID = new HashSet<>();
        int code;
        String correctID;
        File file = new File(pathName);

        try {
            Scanner readFile = new Scanner(file);

            while (readFile.hasNextLine()) {
                String[] line = readFile.nextLine().split("\\|");
                arrOrderID.add(line[0]);
            }
            readFile.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        do {
            code = (int) (Math.random() * 100) + 1;
            correctID = String.format("PO%03d", code);
        } while (arrOrderID.contains(String.format("S%03d", code)));

        return correctID;
    }

    public void viewPurchaseOrder() {
        updateArrayList("PurchasedOrder.txt",purOrder);
        orderPrinter.printFunctionName(header, functionName[1]);
        System.out.println(tableHeader);
        System.out.println(column);
        System.out.println(tableHeader);
        if (purOrder.isEmpty()) {
            System.out.println("No Purchase Orders Found.");
        } else {
            for (PurchaseOrder purchaseOrder : purOrder) {
                System.out.println(purchaseOrder.toString());
            }
        }
        System.out.println(header);
        System.out.println(header);
    }

    public void searchPurchaseOrder() {
        boolean checkID;
        String inputConfirmation, inputID;
        updateArrayList("PurchasedOrder.txt",purOrder);
        double[] store_total = new double[purOrder.size()];

        orderPrinter.printFunctionName(header, functionName[2]);
        do {

            do {
                countLine = 0;
                checkID = true;
                System.out.print("Please enter the purchase order ID to Search or (Enter eg:-1 back to menu):");
                inputID = scan.nextLine().toUpperCase();

                if(inputID.equals("-1")){
                    return;
                }
                for (PurchaseOrder purchaseOrder : purOrder) {
                    if (purchaseOrder.getOrderID().equals(inputID)) {
                        checkID = false;
                        store_total[countLine] = purchaseOrder.getTotal();
                        countLine++;
                    }
                }
                if (countLine > 1) {
                    orderPrinter.display(store_total, inputID,tableHeader,column,header);

                } else if (countLine == 1) {
                    System.out.println("Search Results:");
                    orderPrinter.printCalTotal(inputID, store_total[0], tableHeader, column);
                }

                if (checkID) {
                    orderPrinter.printAvailableOrderIDs();
                }

            } while (v2.validatePurchasedOrderID(inputID) || checkID);

            do {
                System.out.print("Do you want to search the purchase Order Again? (Y/N):");
                inputConfirmation = scan.nextLine().toUpperCase();
            } while (Validation.validateConfirmation(inputConfirmation));

        } while (inputConfirmation.charAt(0) == 'Y');
    }

    public void cancelPurchaseOrder() {
        boolean isValidID;
        int productIndex, quantityIndex;
        String cancellationConfirmation, inputID, cancelConfirmation;
        updateArrayList("PurchasedOrder.txt", purOrder);
        Fprod=readFoodProductFile();

        //Product
        String[] storeProductID = new String[purOrder.size()];
        int[] eachProductQty = new int[purOrder.size()];
        double[] store_total = new double[purOrder.size()];
        orderPrinter.printFunctionName(header, functionName[3]);

        do {
            countLine = 0;
            productIndex = 0;
            quantityIndex = 0;
            isValidID = true;

            do {
                System.out.print("Please enter the Purchase Order ID to cancelled or (Enter eg:-1 back to menu):");
                inputID = scan.nextLine().toUpperCase();

                if (inputID.equals("-1")) {
                    return;
                }
                for (PurchaseOrder order : purOrder) {
                    if (order.getOrderID().equals(inputID)) {
                        store_total[countLine] = order.getTotal();
                        countLine++;
                        isValidID = false;
                    }
                }

                if (isValidID) {
                    orderPrinter.printAvailableOrderIDs();
                }

            } while (v2.validatePurchasedOrderID(inputID) || isValidID);

            System.out.println("Found Successful Purchased Order ID.");
            if (countLine > 1) {
                orderPrinter.display(store_total, inputID, tableHeader, column, header);

            } else if (countLine == 1) {
                orderPrinter.printCalTotal(inputID, store_total[0], tableHeader, column);
            }

            do {
                System.out.print("Confirm Cancellation? (Y/N):");
                cancelConfirmation = scan.nextLine().toUpperCase();
            } while (Validation.validateConfirmation(cancelConfirmation));

            if (cancelConfirmation.charAt(0) == 'Y') {
                for (PurchaseOrder order : purOrder) {
                    if (order.getOrderID().equals(inputID)) {
                        eachProductQty[productIndex] = order.getQty();
                        storeProductID[productIndex] = order.getProductID();
                        productIndex++;
                    }
                }

                for (int i = 0; i < countLine; i++) {
                    if (prod.get(i).getProdID().equals(storeProductID[quantityIndex])) {
                        prod.get(i).decProdQuantity(eachProductQty[quantityIndex]);
                        quantityIndex++;
                    }
                    if(Fprod.get(i).getProdID().equals(storeProductID[quantityIndex])){
                        Fprod.get(i).setProdQuantity(Fprod.get(i).getProdQuantity()-eachProductQty[quantityIndex]);
                        quantityIndex++;
                    }
                }

                writeFoodProductFile(Fprod);
                writeProductFile(prod);
                Iterator<PurchaseOrder> order = purOrder.iterator();
                while (order.hasNext()) {
                    if (order.next().getOrderID().equals(inputID)) {
                        order.remove();
                    }
                }

                writeToFile();
                System.out.println(header);
                System.out.printf("Purchase Order ID %s has been cancelled.\n", inputID);
                System.out.println(header);
                System.out.println("Delete Successfully");
                updateArrayList("PurchasedOrder.txt", purOrder);
            }

            do {
                System.out.print("Do you want to cancel the purchase Order Again? (Y/N):");
                cancellationConfirmation = scan.nextLine().toUpperCase();
            } while (Validation.validateConfirmation(cancellationConfirmation));

        } while (cancellationConfirmation.charAt(0) == 'Y');
    }

    @Override
    public String toString() {

        return String.format("| %-10s | %-22s | %-11s | %-10s | %-11s | %-12s |", OrderID, Orderdate, productID, qty, total, supplierID);
    }

    public static void updateArrayList(String pathName, ArrayList<PurchaseOrder>list) {
        File file = new File(pathName);
        try (Scanner scan1 = new Scanner(file)) {
            list.clear();
            while (scan1.hasNextLine()) {
                String line = scan1.nextLine().trim();
                String[] attribute = line.split("\\|");

                // Check if the line is correctly formatted (has exactly 6 fields)
                if (attribute.length == 6) {
                    try {
                        list.add(new PurchaseOrder(attribute[0].trim(), attribute[1].trim(), attribute[2].trim(), Integer.parseInt(attribute[3]), Double.parseDouble(attribute[4]), attribute[5].trim()));
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing numbers in line: " + line);
                    }

                } else {
                    System.err.println("Malformed line: " + line);
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void makePurchaseOrder(String PurchasedOrderID) {
        String confirm_order, order_again, product_Qty, next_order, supplierID = "";
        String[] arrProductID = new String[10];
        boolean found_productID, isPurchased_product,isFoodProduct,isFoodProductNotSupplier;
        double totalAmount = 0.0;
        int choice;

        orderPrinter.printFunctionName(header, functionName[0]);
        System.out.printf("Purchase Order Date: %s\n", formattedDateTime);
        System.out.printf("Purchase Order ID: %s\n", PurchasedOrderID);

        System.out.println("Menu Order");
        System.out.println("=================");
        System.out.println("1. Food Product");
        System.out.println("2. Product");
        do {
            System.out.print("Please enter your choice (1 or 2) or (Enter -1 to back to menu):");
            choice = scan.nextInt();
            switch (choice) {
                case 1 -> {
                    scan.nextLine();
                    System.out.println();
                    do {
                        isFoodProductNotSupplier = false;
                        isFoodProduct = true;
                        System.out.print("Please enter the Food Product ID to make the Order or (Enter eg:-1 back to menu): ");
                        productID = scan.nextLine().toUpperCase();

                        if (productID.isEmpty()) {
                            System.out.println("Empty Input.Please enter again!!!");
                        }
                        if (productID.equals("-1")) {
                            return;
                        }
                        for(FoodProduct foodProduct : Fprod){
                            if(foodProduct.getProdID().equals(productID)){
                                isFoodProduct=false;
                            }
                            if(foodProduct.getProdID().equals(productID)&&foodProduct.getProdSupplierID().contains(emptyString)){
                                isFoodProductNotSupplier=true;
                            }
                        }

                        if(isFoodProductNotSupplier||isFoodProduct){
                            if(isFoodProductNotSupplier){
                                System.out.println("This is Food product have not Supplier.Please enter again!!!");
                            }else{
                                System.out.println("Food Product Not Found.Please enter again!!!");
                            }
                            orderPrinter.printAvailableFoodProducts(header, emptyString);
                            System.out.println();
                        }

                    }while(isFoodProductNotSupplier||isFoodProduct);
                    System.out.println("Food Product ID Found.");
                    do {
                        System.out.print("Please Enter the Quantity's Food Product or (Enter eg:-1 back to menu):");
                        product_Qty = scan.nextLine();

                        if (product_Qty.equals("-1")) {
                            return;
                        }
                    } while (v2.validateQty(product_Qty));
                    for(FoodProduct foodProduct:Fprod){
                        if(foodProduct.getProdID().equals(productID)){
                            totalAmount=foodProduct.getProdUnitPrice()*Double.parseDouble(product_Qty);
                            supplierID = foodProduct.getProdSupplierID();
                        }
                    }   orderPrinter.showOrderSummary(productID, Integer.parseInt(product_Qty), supplierID, totalAmount);
                    next_order = supplierID;
                    do {
                        System.out.print("Confirm Order? (Y/N): ");
                        confirm_order = scan.nextLine().toUpperCase();
                    } while (Validation.validateConfirmation(confirm_order));
                    if (confirm_order.charAt(0) == 'Y') {
                        updateArrayList("PurchasedOrder.txt", purOrder);
                        purOrder.add(new PurchaseOrder(PurchasedOrderID, formattedDateTime, productID, Integer.parseInt(product_Qty), totalAmount, supplierID));
                        writeToFile();
                        for (FoodProduct foodProduct : Fprod) {
                            if (productID.equals(foodProduct.getProdID())) {
                                foodProduct.setProdQuantity(foodProduct.getProdQuantity() + Integer.parseInt(product_Qty));
                            }
                        }
                        writeFoodProductFile(Fprod);
                        Fprod = readFoodProductFile();
                    }   System.out.println("Thank you for your following Order.");
                    do {
                        System.out.print("Do you want to make the purchase Order Again (Y/N):");
                        order_again = scan.nextLine().toUpperCase();
                        if (order_again.charAt(0) == 'Y') {
                            arrProductID[0] = productID;
                            makeAgain(choice,PurchasedOrderID, formattedDateTime, next_order, arrProductID);

                        }
                        if (order_again.charAt(0) == 'N') {
                            System.out.println("Thank you for your following Order.");
                        }

                    } while (Validation.validateConfirmation(order_again));
                }
                case -1 -> {
                    return;
                }
                case 2 -> {
                    do {
                        isPurchased_product = false;
                        found_productID = true;
                        System.out.print("Please enter the Product ID to make the Order or (Enter eg:-1 back to menu): ");
                        productID = scan.nextLine().toUpperCase();

                        if (productID.isEmpty()) {
                            System.out.println("Empty Input.Please enter again!!!");
                        }
                        if (productID.equals("-1")) {
                            return;
                        }

                        for (Product product : prod) {
                            if (product.getProdID().equals(productID)) {
                                found_productID = false;

                            }
                            if (product.getProdID().equals(productID) && product.getProdSupplierID().contains(emptyString)) {
                                isPurchased_product = true;
                            }
                        }
                        if (found_productID||isPurchased_product) {
                            if(isPurchased_product){
                                System.out.println("This is product have not Supplier.Please enter again!!!");
                            }else{
                                System.out.println("Product Not Found.Please enter again!!!");
                            }
                            orderPrinter.printAvailableProduct(header, emptyString);
                            System.out.println();
                        }

                    }while(isPurchased_product||found_productID);
                    System.out.println("Product Found.");
                    do {
                        System.out.print("Please Enter the Quantity's Product or (Enter eg:-1 back to menu):");
                        product_Qty = scan.nextLine();

                        if (product_Qty.equals("-1")) {
                            return;
                        }
                    } while (v2.validateQty(product_Qty));
                    for (Product product : prod) {
                        if (product.getProdID().equals(productID)) {
                            totalAmount = product.getProdUnitPrice() * Double.parseDouble(product_Qty);
                            supplierID = product.getProdSupplierID();
                        }
                    }   orderPrinter.showOrderSummary(productID, Integer.parseInt(product_Qty), supplierID, totalAmount);
                    next_order = supplierID;
                    do {
                        System.out.print("Confirm Order? (Y/N): ");
                        confirm_order = scan.nextLine().toUpperCase();
                    } while (Validation.validateConfirmation(confirm_order));
                    if (confirm_order.charAt(0) == 'Y') {
                        updateArrayList("PurchasedOrder.txt", purOrder);
                        purOrder.add(new PurchaseOrder(PurchasedOrderID, formattedDateTime, productID, Integer.parseInt(product_Qty), totalAmount, supplierID));
                        writeToFile();

                        for (Product product : prod) {
                            if (productID.equals(product.getProdID())) {
                                product.addProdQuantity(Integer.parseInt(product_Qty));
                            }
                        }
                        writeProductFile(prod);
                        prod = readProductFile();
                    }   System.out.println("Thank you for your following Order.");
                    do {
                        System.out.print("Do you want to make the purchase Order Again (Y/N):");
                        order_again = scan.nextLine().toUpperCase();
                        if (order_again.charAt(0) == 'Y') {
                            arrProductID[0] = productID;
                            makeAgain(choice,PurchasedOrderID, formattedDateTime, next_order, arrProductID);

                        }
                        if (order_again.charAt(0) == 'N') {
                            System.out.println("Thank you for your following Order.");
                        }

                    } while (Validation.validateConfirmation(order_again));
                }
                default -> System.out.println("Invalid Input.Please enter again!!!");
            }

        }while(!(choice>=1&&choice<=2));
    }

    public void modifyPurchaseOrder() {
        String mfyPurchasedOrder, againPurchaseOrder;
        String mfy_qty, mfy_productID, confirmModify;
        String isOrderProduct, compare_supplier = "";
        double unitPrice = 0.00, temp_total;
        String temp_byproductID = "", temp_SupplierID = "", str_supplier;
        String isTrue_byproductID, isTrue_qty;
        int temp_qty;
        boolean isProductID, isOrderID, isProduct_Supplier, isDifferent_supplier, isSame_supplier, isSameProduct, validInput;
        int index;
        int purchasedOrder_qty;
        int count, count1, index2;
        int choice, index1;
        String product_order_item = "" ,character;
        String[] order_product = new String[100];
        String date = "";
        Integer[] lineRecord = new Integer[purOrder.size()];
        orderPrinter.printFunctionName(header, functionName[4]);
        int choice1=0;
        do {
            index2 = 0;
            index = 0;
            count = 0;
            count1 = 0;
            index1 = 0;
            purchasedOrder_qty = 0;
            do {
                isOrderID = true;
                System.out.print("Please enter the Purchase Order ID to Modify (Enter eg: -1 to back to menu):");
                mfyPurchasedOrder = scan.nextLine().toUpperCase().trim();

                if (mfyPurchasedOrder.equals("-1")) {
                    return;
                }

                updateArrayList("PurchasedOrder.txt", purOrder);
                for (int i = 0; i < purOrder.size(); i++) {
                    if (purOrder.get(i).getOrderID().equals(mfyPurchasedOrder)) {
                        index = i;
                        purchasedOrder_qty = purOrder.get(i).getQty();
                        product_order_item = purOrder.get(i).getProductID();
                        compare_supplier = purOrder.get(i).getSupplierID();
                        date = purOrder.get(i).getOrderdate();
                        isOrderID = false;
                    }
                }
                if (isOrderID) {
                    System.out.println("Not Founded Purchased Order ID.Please enter again!!!");
                    orderPrinter.printAvailableOrderIDs();
                }

            } while (v2.validatePurchasedOrderID(mfyPurchasedOrder) || isOrderID);
            System.out.println("Founded Purchased Order ID.");

            do {
                System.out.print("Do you want to add new product to Current Order? (Y/N):");
                isOrderProduct = scan.nextLine().toUpperCase();

                if (isOrderProduct.charAt(0) == 'Y') {
                    for (int i = 0; i < purOrder.size(); i++) {
                        if (purOrder.get(i).getOrderID().equals(mfyPurchasedOrder)) {
                            order_product[i] = purOrder.get(i).getProductID();
                            char[] array1 =purOrder.get(i).getProductID().toCharArray();
                            if(array1[0]=='F'){
                                choice1=1;
                            }
                        }
                    }

                    makeAgain(choice1,mfyPurchasedOrder, date, compare_supplier, order_product);
                } else {

                    do {
                        System.out.print("1. Do you want to modify the Product ID? (Y/N):");
                        isTrue_byproductID = scan.nextLine().toUpperCase();

                        for (int i = 0; i < purOrder.size(); i++) {
                            if (purOrder.get(i).getOrderID().equals(mfyPurchasedOrder)) {
                                lineRecord[count] = i;
                                count++;
                            }
                        }

                        if (isTrue_byproductID.charAt(0) == 'Y') {

                            if (count > 1) {
                                System.out.println("Selection");
                                System.out.println(header);
                                for (PurchaseOrder purchaseOrder : purOrder) {
                                    if (purchaseOrder.getOrderID().equals(mfyPurchasedOrder)) {
                                        System.out.printf("%d. " + purchaseOrder + "\n", index2 + 1);
                                        index2++;
                                    }
                                }
                                System.out.println(header);
                                do {
                                    validInput = false;
                                    System.out.print("Enter your choice (Enter eg:-1 back to menu):");
                                    try {
                                        choice = scan.nextInt();
                                        index1 = choice - 1;

                                        if (choice == -1) {
                                            return;
                                        }
                                        if (choice > index2) {
                                            System.out.printf("Out of range! Please enter a value between 1 and %d.\n", index2);
                                        } else {
                                            validInput = true;
                                        }
                                    } catch (InputMismatchException e) {
                                        System.out.println("Invalid input! Please enter a numeric value.");
                                        scan.next();
                                    }
                                } while (!validInput);

                                str_supplier = purOrder.get(lineRecord[index1]).getSupplierID();
                                purchasedOrder_qty = purOrder.get(lineRecord[index1]).getQty();
                                product_order_item = purOrder.get(lineRecord[index1]).getProductID();

                            } else {
                                str_supplier = purOrder.get(index).getSupplierID();
                                purchasedOrder_qty = purOrder.get(index).getQty();
                                product_order_item = purOrder.get(index).getProductID();

                            }

                            prod = readProductFile();
                            for (Product p1 : prod) {
                                if (p1.getProdSupplierID().equals(str_supplier)) {
                                    temp_byproductID = p1.getProdID();
                                    unitPrice = p1.getProdUnitPrice();
                                    temp_SupplierID = p1.getProdSupplierID();
                                    count1++;
                                }
                            }

                            if (count1 <= 1) {
                                System.out.println("This product only one supplier in product file.");
                                temp_byproductID = purOrder.get(index).getProductID();
                                break;
                            } else {
                                scan.nextLine();
                                do {

                                    isProductID = false;
                                    isProduct_Supplier = false;
                                    isDifferent_supplier = false;
                                    isSame_supplier = false;
                                    isSameProduct = false;
                                    orderPrinter.printAvailableItem(str_supplier, header);
                                    System.out.print("Please enter the Product ID to Modify (Enter eg:-1 back to menu): ");
                                    mfy_productID = scan.nextLine().toUpperCase().trim();

                                    if (mfy_productID.equals("-1")) {
                                        return;
                                    }
                                    if (mfy_productID.equals(product_order_item)) {
                                        System.out.println("The Product ID cannot same with previous Product ID.Please enter again!!!");
                                        isSameProduct = true;
                                    } else {
                                        for (Product p1 : prod) {
                                            if (p1.getProdID().equals(mfy_productID)) {
                                                isProductID = true;
                                            }
                                            if (p1.getProdID().equals(mfy_productID) && p1.getProdSupplierID().contains(emptyString)) {
                                                isProduct_Supplier = true;
                                            }
                                            if (p1.getProdID().equals(mfy_productID) && !p1.getProdSupplierID().equals(str_supplier)) {
                                                isDifferent_supplier = true;
                                            }
                                            if (p1.getProdID().equals(mfy_productID) && p1.getProdSupplierID().equals(str_supplier)) {
                                                isSame_supplier = true;
                                                temp_byproductID = mfy_productID;
                                                unitPrice = p1.getProdUnitPrice();
                                                temp_SupplierID = p1.getProdSupplierID();
                                            }
                                        }
                                    }

                                    if (isProductID) {
                                        System.out.println("Found Product ID.");
                                    }
                                    if (isDifferent_supplier) {
                                        System.out.println("This Product is not under same Supplier.Please enter again!!!");
                                    }
                                    if (isSame_supplier) {
                                        System.out.println("This Product is under same Supplier.");
                                    }
                                    if (isProduct_Supplier) {
                                        System.out.println("This Product ID missing Supplier.Please enter again!!!");
                                        orderPrinter.printAvailableItem(str_supplier, header);
                                    }

                                } while (isProduct_Supplier || isDifferent_supplier || isSameProduct);
                            }
                        }else{
                            if(count>1){
                                do {
                                    System.out.print("The order is more than one.Please enter -1 to back to menu:");
                                    character = scan.nextLine();

                                    if (character.isEmpty()) {
                                        System.out.println("Empty Input.Please enter again!!!");
                                    }
                                    if(character.equals("-1")){
                                        return;
                                    }
                                }while(true);
                            }
                        }

                    } while (Validation.validateConfirmation(isTrue_byproductID));

                    do {

                        System.out.print("2. Do you want to modify the Product Quantity? (Y/N):");
                        isTrue_qty = scan.nextLine().toUpperCase();
                    } while (Validation.validateConfirmation(isTrue_qty));
                    
                        if (isTrue_qty.charAt(0) == 'Y') {
                            do {
                                System.out.print("Please enter the Product Quantity to modify (Enter eg:-1 back to menu): ");
                                mfy_qty = scan.nextLine().trim();

                                if (mfy_qty.equals("-1")) {
                                    return;
                                }
                            } while (v2.validateQty(mfy_qty));                        
                            System.out.println("Successful Modify the Product Quantity.");
                            temp_qty = Integer.parseInt(mfy_qty);
                          

                        } else {
                            temp_qty = purOrder.get(index).getQty();
                            
                        }
                        temp_total = (double) temp_qty * unitPrice;
                        orderPrinter.showOrderSummary(temp_byproductID, temp_qty, temp_SupplierID, temp_total);

                    do {
                        System.out.print("Confirm Modification? (Y/N):");
                        confirmModify = scan.nextLine().toUpperCase();

                        if (confirmModify.charAt(0) == 'Y') {
                            if (count1 <= 1) {
                                purOrder.get(index).setProductID(temp_byproductID);
                                purOrder.get(index).setQty(temp_qty);
                                purOrder.get(index).setTotal(temp_total);
                                purOrder.get(index).setSupplierID(temp_SupplierID);
                            } else {
                                updateArrayList("PurchasedOrder.txt", purOrder);
                                purOrder.get(lineRecord[index1]).setProductID(temp_byproductID);
                                purOrder.get(lineRecord[index1]).setQty(temp_qty);
                                purOrder.get(lineRecord[index1]).setTotal(temp_total);
                                purOrder.get(lineRecord[index1]).setSupplierID(temp_SupplierID);
                            }

                            for (Product p1 : prod) {
                                if (p1.getProdID().equals(product_order_item)) {
                                    p1.decProdQuantity(purchasedOrder_qty);
                                }
                                if (p1.getProdID().equals(temp_byproductID)) {
                                    p1.addProdQuantity(temp_qty);
                                }
                            }
                            for (FoodProduct foodProduct : Fprod) {
                                if (foodProduct.getProdID().equals(product_order_item)) {
                                    foodProduct.decProdQuantity(purchasedOrder_qty);
                                }
                                if (foodProduct.getProdID().equals(temp_byproductID)) {
                                    foodProduct.addProdQuantity(temp_qty);
                                }
                            }
                            writeFoodProductFile(Fprod);
                            writeProductFile(prod);
                            writeToFile();
                        }

                    } while (Validation.validateConfirmation(confirmModify));

                }
                do {
                    System.out.print("Do you want to Modify the Purchase Order Again? (Y/N):");
                    againPurchaseOrder = scan.nextLine().toUpperCase();
                } while (Validation.validateConfirmation(againPurchaseOrder));

            } while (Validation.validateConfirmation(isOrderProduct));

        } while (againPurchaseOrder.charAt(0) == 'Y');
    }

    public void writeToFile() {
        try {
            FileWriter writer = new FileWriter("PurchasedOrder.txt");
            for (PurchaseOrder purchaseOrder : purOrder) {
                writer.write(String.format("%s|%s|%s|%d|%.2f|%s\n", purchaseOrder.getOrderID(), purchaseOrder.getOrderdate(), purchaseOrder.getProductID(), purchaseOrder.getQty(), purchaseOrder.getTotal(), purchaseOrder.getSupplierID()));
            }
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void makeAgain(int passChoice,String PurchasedOrderID, String date, String str, String[] str1) {
        String productID, product_Qty, confirm_order, isMake, order_again, id, temp_productID;
        double totalAmount = 0;
        int index = 0;
        boolean isNotSupplier, isSameSupplier, isNotSame, isTrue, isSameProductID, isNotFound;
        if(passChoice==2) {

            if (str1.length <= 1) {
                do {
                    isSameProductID = false;
                    isTrue = false;
                    isNotSame = false;
                    isSameSupplier = false;
                    isNotSupplier = false;
                    isNotFound = true;
                    System.out.print("Please enter the Product ID to make the Order or (Enter eg:-1 back to menu): ");
                    productID = scan.nextLine().toUpperCase();

                    if (productID.isEmpty()) {
                        System.out.println("Empty Input.Please enter again!!!");
                    }
                    if (productID.equals("-1")) {
                        return;
                    }

                    if (productID.equals(str1[0])) {
                        isSameProductID = true;
                    }
                    for (Product p1 : prod) {

                        if (p1.getProdID().equals(productID)) {
                            isNotFound = false;
                        }
                        if (p1.getProdID().equals(productID) && !p1.getProdSupplierID().equals(str)) {
                            isNotSame = true;
                        }
                        if (p1.getProdID().equals(productID) && p1.getProdSupplierID().contains(emptyString)) {
                            isNotSupplier = true;
                        }
                        if (p1.getProdID().equals(productID) && p1.getProdSupplierID().equals(str)) {
                            isSameSupplier = true;
                        }

                    }

                    if (isNotFound) {
                        System.out.printf("The Product not found %s.Please enter again!!!\n", productID);
                        orderPrinter.printAvailableProduct(header, emptyString);
                        System.out.println();
                    }
                    if (isSameProductID) {
                        System.out.printf("The Product ID cannot same with previous Product ID which is | %s |.Please enter again!!!\n", str1[index]);
                    } else if (isNotSupplier) {
                        System.out.println("This Product have not Supplier.");
                        orderPrinter.printAvailableProduct(header, emptyString);
                        System.out.println();
                    } else if (isSameSupplier) {
                        System.out.println("Match same Supplier with previous Supplier.");

                        do {
                            System.out.print("Please Enter the Quantity's Product or (Enter eg:-1 back to menu):");
                            product_Qty = scan.nextLine();

                            if (product_Qty.equals("-1")) {
                                return;
                            }
                        } while (v2.validateQty(product_Qty));

                        for (Product product : prod) {
                            if (product.getProdID().equals(productID)) {
                                totalAmount = product.getProdUnitPrice() * Double.parseDouble(product_Qty);
                                supplierID = product.getProdSupplierID();
                            }
                        }
                        orderPrinter.showOrderSummary(productID, Integer.parseInt(product_Qty), supplierID, totalAmount);
                        do {
                            System.out.print("Confirm Order? (Y/N): ");
                            confirm_order = scan.nextLine().toUpperCase();
                        } while (Validation.validateConfirmation(confirm_order));

                        if (confirm_order.charAt(0) == 'Y') {
                            purOrder.add(new PurchaseOrder(PurchasedOrderID, date, productID, Integer.parseInt(product_Qty), totalAmount, supplierID));
                            writeToFile();

                            for (Product product : prod) {
                                if (productID.equals(product.getProdID())) {
                                    product.setProdQuantity(Integer.parseInt(product_Qty));
                                }
                            }
                            writeProductFile(prod);

                            prod = readProductFile();
                        }
                    } else if (isNotSame) {
                        System.out.println("This Product does not same with previous supplier");
                        System.out.print("If yes(y) the new order will be generated? (Y/N):");
                        isMake = scan.nextLine().toUpperCase();

                        System.out.println();
                        if (isMake.charAt(0) == 'Y') {
                            id = generateID("PurchasedOrder.txt");
                            temp_productID = productID;
                            System.out.printf("Purchase Order Date: %s\n", date);
                            System.out.printf("Purchase Order ID: %s\n", id);
                            System.out.printf("Product ID: %s\n", temp_productID);

                            do {
                                System.out.print("Please Enter the Quantity's Product or (Enter eg:-1 back to menu):");
                                product_Qty = scan.nextLine();

                                if (product_Qty.equals("-1")) {
                                    return;
                                }
                            } while (v2.validateQty(product_Qty));

                            for (Product product : prod) {
                                if (product.getProdID().equals(productID)) {
                                    totalAmount = product.getProdUnitPrice() * Double.parseDouble(product_Qty);
                                    supplierID = product.getProdSupplierID();
                                }
                            }
                            orderPrinter.showOrderSummary(productID, Integer.parseInt(product_Qty), supplierID, totalAmount);
                            do {
                                System.out.print("Confirm Order? (Y/N): ");
                                confirm_order = scan.nextLine().toUpperCase();
                            } while (Validation.validateConfirmation(confirm_order));

                            if (confirm_order.charAt(0) == 'Y') {
                                updateArrayList("PurchasedOrder.txt", purOrder);
                                purOrder.add(new PurchaseOrder(id, String.format("%s", date), temp_productID, Integer.parseInt(product_Qty), totalAmount, supplierID));
                                writeToFile();

                                for (Product product : prod) {
                                    if (productID.equals(product.getProdID())) {
                                        product.addProdQuantity(Integer.parseInt(product_Qty));
                                    }
                                }
                                writeProductFile(prod);

                                prod = readProductFile();
                            }

                        } else {
                            isTrue = true;
                        }
                    }

                } while (isNotSupplier || isTrue || isSameProductID || isNotFound);
            } else {
                do {
                    isSameProductID = false;
                    isTrue = false;
                    isNotSame = false;
                    isSameSupplier = false;
                    isNotSupplier = false;
                    isNotFound = true;
                    System.out.print("Please enter the Product ID to make the Order or (Enter eg:-1 back to menu): ");
                    productID = scan.nextLine().toUpperCase();

                    if (productID.equals("-1")) {
                        return;
                    }
                    if (productID.isEmpty()) {
                        System.out.println("Empty Input.Please enter again!!!");

                    }
                    for (int i = 0; i < str1.length; i++) {
                        if (productID.equals(str1[i])) {
                            isSameProductID = true;
                            index = i;
                        }
                    }

                    prod = readProductFile();
                    for (Product p1 : prod) {

                        if (p1.getProdID().equals(productID)) {
                            isNotFound = false;
                        }
                        if (p1.getProdID().equals(productID) && !p1.getProdSupplierID().equals(str)) {
                            isNotSame = true;
                        }
                        if (p1.getProdID().equals(productID) && p1.getProdSupplierID().contains(emptyString)) {
                            isNotSupplier = true;
                        }
                        if (p1.getProdID().equals(productID) && p1.getProdSupplierID().equals(str)) {
                            isSameSupplier = true;
                        }

                    }
                    if (isNotFound) {
                        System.out.printf("The Product not found %s.Please enter again!!!\n", productID);
                        orderPrinter.printAvailableProduct(header, emptyString);
                        System.out.println();
                    } else if (isSameProductID) {
                        System.out.printf("The Product ID cannot same with previous Product ID which is | %s |.Please enter again!!!\n", str1[index]);

                    } else if (isNotSupplier) {
                        System.out.println("This Product have not Supplier.");
                        orderPrinter.printAvailableProduct(header, emptyString);
                        System.out.println();
                    } else if (isSameSupplier) {
                        System.out.println("Match same Supplier with previous Supplier.");

                        do {
                            System.out.print("Please Enter the Quantity's Product or (Enter eg:-1 back to menu):");
                            product_Qty = scan.nextLine();

                            if (product_Qty.equals("-1")) {
                                return;
                            }
                        } while (v2.validateQty(product_Qty));

                        for (Product product : prod) {
                            if (product.getProdID().equals(productID)) {
                                totalAmount = product.getProdUnitPrice() * Double.parseDouble(product_Qty);
                                supplierID = product.getProdSupplierID();
                            }
                        }
                        orderPrinter.showOrderSummary(productID, Integer.parseInt(product_Qty), supplierID, totalAmount);
                        do {
                            System.out.print("Confirm Order? (Y/N): ");
                            confirm_order = scan.nextLine().toUpperCase();
                        } while (Validation.validateConfirmation(confirm_order));

                        if (confirm_order.charAt(0) == 'Y') {
                            purOrder.add(new PurchaseOrder(PurchasedOrderID, String.format("%s", date), productID, Integer.parseInt(product_Qty), totalAmount, supplierID));
                            writeToFile();

                            for (Product product : prod) {
                                if (productID.equals(product.getProdID())) {
                                    product.addProdQuantity(Integer.parseInt(product_Qty));
                                }
                            }
                            writeProductFile(prod);

                            prod = readProductFile();
                        }
                    } else if (isNotSame) {
                        System.out.println("This Product does not same with previous supplier");
                        System.out.print("If yes(y) the new order will be generated? (Y/N):");
                        isMake = scan.nextLine().toUpperCase();

                        System.out.println();
                        if (isMake.charAt(0) == 'Y') {
                            id = generateID("PurchasedOrder.txt");
                            ZonedDateTime time = ZonedDateTime.now(ZoneId.of("Asia/Kuala_Lumpur"));
                            temp_productID = productID;
                            System.out.printf("Purchase Order Date: %s\n", time.format(formatter));
                            System.out.printf("Purchase Order ID: %s\n", id);
                            System.out.printf("Product ID: %s\n", temp_productID);

                            do {
                                System.out.print("Please Enter the Quantity's Product or (Enter eg:-1 back to menu):");
                                product_Qty = scan.nextLine();
                                if (product_Qty.equals("-1")) {
                                    return;
                                }
                            } while (v2.validateQty(product_Qty));

                            for (Product product : prod) {
                                if (product.getProdID().equals(productID)) {
                                    totalAmount = product.getProdUnitPrice() * Double.parseDouble(product_Qty);
                                    supplierID = product.getProdSupplierID();
                                }
                            }
                            orderPrinter.showOrderSummary(productID, Integer.parseInt(product_Qty), supplierID, totalAmount);
                            do {
                                System.out.print("Confirm Order? (Y/N): ");
                                confirm_order = scan.nextLine().toUpperCase();
                            } while (Validation.validateConfirmation(confirm_order));

                            if (confirm_order.charAt(0) == 'Y') {
                                updateArrayList("PurchasedOrder.txt", purOrder);
                                purOrder.add(new PurchaseOrder(id, time.format(formatter), temp_productID, Integer.parseInt(product_Qty), totalAmount, supplierID));
                                writeToFile();

                                for (Product product : prod) {
                                    if (productID.equals(product.getProdID())) {
                                        product.addProdQuantity(Integer.parseInt(product_Qty));
                                    }
                                }
                                writeProductFile(prod);

                                prod = readProductFile();
                            }

                        } else {
                            isTrue = true;
                        }
                    }

                } while (isNotSupplier || isTrue || isSameProductID || isNotFound);
            }

        }else {
            do {
                isSameProductID = false;
                isTrue = false;
                isNotSame = false;
                isSameSupplier = false;
                isNotSupplier = false;
                isNotFound = true;
                System.out.print("Please enter the Food Product ID to make the Order or (Enter eg:-1 back to menu): ");
                productID = scan.nextLine().toUpperCase();

                if (productID.isEmpty()) {
                    System.out.println("Empty Input.Please enter again!!!");
                }
                if (productID.equals("-1")) {
                    return;
                }

                if (productID.equals(str1[0])) {
                    isSameProductID = true;
                }
                for (FoodProduct foodProduct : Fprod) {

                    if (foodProduct.getProdID().equals(productID)) {
                        isNotFound = false;
                    }
                    if (foodProduct.getProdID().equals(productID) && !foodProduct.getProdSupplierID().equals(str)) {
                        isNotSame = true;
                    }
                    if (foodProduct.getProdID().equals(productID) && foodProduct.getProdSupplierID().contains(emptyString)) {
                        isNotSupplier = true;
                    }
                    if (foodProduct.getProdID().equals(productID) && foodProduct.getProdSupplierID().equals(str)) {
                        isSameSupplier = true;
                    }

                }

                if (isNotFound) {
                    System.out.printf("The Food Product not found %s.Please enter again!!!\n", productID);
                    orderPrinter.printAvailableFoodProducts(header, emptyString);
                    System.out.println();
                }
                if (isSameProductID) {
                    System.out.printf("The Food Product ID cannot same with previous Food Product ID which is | %s |.Please enter again!!!\n", str1[index]);
                } else if (isNotSupplier) {
                    System.out.println("This Food Product have not Supplier.");
                    orderPrinter.printAvailableFoodProducts(header, emptyString);
                    System.out.println();
                } else if (isSameSupplier) {
                    System.out.println("Match same Supplier with previous Supplier.");

                    do {
                        System.out.print("Please Enter the Quantity's Food Product or (Enter eg:-1 back to menu):");
                        product_Qty = scan.nextLine();

                        if (product_Qty.equals("-1")) {
                            return;
                        }
                    } while (v2.validateQty(product_Qty));

                    for (FoodProduct foodProduct : Fprod) {
                        if (foodProduct.getProdID().equals(productID)) {
                            totalAmount = foodProduct.getProdUnitPrice() * Double.parseDouble(product_Qty);
                            supplierID = foodProduct.getProdSupplierID();
                        }
                    }
                    orderPrinter.showOrderSummary(productID, Integer.parseInt(product_Qty), supplierID, totalAmount);
                    do {
                        System.out.print("Confirm Order? (Y/N): ");
                        confirm_order = scan.nextLine().toUpperCase();
                    } while (Validation.validateConfirmation(confirm_order));

                    if (confirm_order.charAt(0) == 'Y') {
                        purOrder.add(new PurchaseOrder(PurchasedOrderID, date, productID, Integer.parseInt(product_Qty), totalAmount, supplierID));
                        writeToFile();

                        for (FoodProduct foodProduct : Fprod) {
                            if (productID.equals(foodProduct.getProdID())) {
                                foodProduct.setProdQuantity(Integer.parseInt(product_Qty));
                            }
                        }
                        writeFoodProductFile(Fprod);

                        Fprod = readFoodProductFile();
                    }
                } else if (isNotSame) {
                    System.out.println("This Food Product ID does not same with previous supplier");
                    System.out.print("If yes(y) the new order will be generated? (Y/N):");
                    isMake = scan.nextLine().toUpperCase();

                    System.out.println();
                    if (isMake.charAt(0) == 'Y') {
                        id = generateID("PurchasedOrder.txt");
                        temp_productID = productID;
                        System.out.printf("Purchase Order Date: %s\n", date);
                        System.out.printf("Purchase Order ID: %s\n", id);
                        System.out.printf("Food Product ID: %s\n", temp_productID);

                        do {
                            System.out.print("Please Enter the Quantity's Food Product or (Enter eg:-1 back to menu):");
                            product_Qty = scan.nextLine();

                            if (product_Qty.equals("-1")) {
                                return;
                            }
                        } while (v2.validateQty(product_Qty));

                        for (FoodProduct foodProduct : Fprod) {
                            if (foodProduct.getProdID().equals(productID)) {
                                totalAmount = foodProduct.getProdUnitPrice() * Double.parseDouble(product_Qty);
                                supplierID = foodProduct.getProdSupplierID();
                            }
                        }
                        orderPrinter.showOrderSummary(productID, Integer.parseInt(product_Qty), supplierID, totalAmount);
                        do {
                            System.out.print("Confirm Order? (Y/N): ");
                            confirm_order = scan.nextLine().toUpperCase();
                        } while (Validation.validateConfirmation(confirm_order));

                        if (confirm_order.charAt(0) == 'Y') {
                            updateArrayList("PurchasedOrder.txt", purOrder);
                            purOrder.add(new PurchaseOrder(id, String.format("%s", date), temp_productID, Integer.parseInt(product_Qty), totalAmount, supplierID));
                            writeToFile();

                            for (FoodProduct foodProduct : Fprod) {
                                if (productID.equals(foodProduct.getProdID())) {
                                    foodProduct.addProdQuantity(Integer.parseInt(product_Qty));
                                }
                            }
                            writeFoodProductFile(Fprod);

                            Fprod = readFoodProductFile();
                        }

                    } else {
                        isTrue = true;
                    }
                }else {
                    do {
                        isSameProductID = false;
                        isTrue = false;
                        isNotSame = false;
                        isSameSupplier = false;
                        isNotSupplier = false;
                        isNotFound = true;
                        System.out.print("Please enter the Food Product ID to make the Order or (Enter eg:-1 back to menu): ");
                        productID = scan.nextLine().toUpperCase();

                        if (productID.equals("-1")) {
                            return;
                        }
                        if (productID.isEmpty()) {
                            System.out.println("Empty Input.Please enter again!!!");

                        }
                        for (int i = 0; i < str1.length; i++) {
                            if (productID.equals(str1[i])) {
                                isSameProductID = true;
                                index = i;
                            }
                        }

                        Fprod = readFoodProductFile();
                        for (FoodProduct foodProduct : Fprod) {

                            if (foodProduct.getProdID().equals(productID)) {
                                isNotFound = false;
                            }
                            if (foodProduct.getProdID().equals(productID) && !foodProduct.getProdSupplierID().equals(str)) {
                                isNotSame = true;
                            }
                            if (foodProduct.getProdID().equals(productID) && foodProduct.getProdSupplierID().contains(emptyString)) {
                                isNotSupplier = true;
                            }
                            if (foodProduct.getProdID().equals(productID) && foodProduct.getProdSupplierID().equals(str)) {
                                isSameSupplier = true;
                            }

                        }
                        if (isNotFound) {
                            System.out.printf("The Food Product not found %s.Please enter again!!!\n", productID);
                            orderPrinter.printAvailableFoodProducts(header, emptyString);
                            System.out.println();
                        } else if (isSameProductID) {
                            System.out.printf("The Food Product ID cannot same with previous Food Product ID which is | %s |.Please enter again!!!\n", str1[index]);

                        } else if (isNotSupplier) {
                            System.out.println("This Food Product have not Supplier.");
                            orderPrinter.printAvailableFoodProducts(header, emptyString);
                            System.out.println();
                        } else if (isSameSupplier) {
                            System.out.println("Match same Supplier with previous Supplier.");

                            do {
                                System.out.print("Please Enter the Quantity's Food Product or (Enter eg:-1 back to menu):");
                                product_Qty = scan.nextLine();

                                if (product_Qty.equals("-1")) {
                                    return;
                                }
                            } while (v2.validateQty(product_Qty));

                            for (FoodProduct foodProduct : Fprod) {
                                if (foodProduct.getProdID().equals(productID)) {
                                    totalAmount = foodProduct.getProdUnitPrice() * Double.parseDouble(product_Qty);
                                    supplierID = foodProduct.getProdSupplierID();
                                }
                            }
                            orderPrinter.showOrderSummary(productID, Integer.parseInt(product_Qty), supplierID, totalAmount);
                            do {
                                System.out.print("Confirm Order? (Y/N): ");
                                confirm_order = scan.nextLine().toUpperCase();
                            } while (Validation.validateConfirmation(confirm_order));

                            if (confirm_order.charAt(0) == 'Y') {
                                purOrder.add(new PurchaseOrder(PurchasedOrderID, String.format("%s", date), productID, Integer.parseInt(product_Qty), totalAmount, supplierID));
                                writeToFile();

                                for (FoodProduct foodProduct : Fprod) {
                                    if (productID.equals(foodProduct.getProdID())) {
                                        foodProduct.addProdQuantity(Integer.parseInt(product_Qty));
                                    }
                                }
                                writeFoodProductFile(Fprod);

                                Fprod = readFoodProductFile();
                            }
                        } else if (isNotSame) {
                            System.out.println("This Food Product ID does not same with previous supplier");
                            System.out.print("If yes(y) the new order will be generated? (Y/N):");
                            isMake = scan.nextLine().toUpperCase();

                            System.out.println();
                            if (isMake.charAt(0) == 'Y') {
                                id = generateID("PurchasedOrder.txt");
                                ZonedDateTime time = ZonedDateTime.now(ZoneId.of("Asia/Kuala_Lumpur"));
                                temp_productID = productID;
                                System.out.printf("Purchase Order Date: %s\n", time.format(formatter));
                                System.out.printf("Purchase Order ID: %s\n", id);
                                System.out.printf("Food Product ID: %s\n", temp_productID);

                                do {
                                    System.out.print("Please Enter the Quantity's Food Product or (Enter eg:-1 back to menu):");
                                    product_Qty = scan.nextLine();
                                    if (product_Qty.equals("-1")) {
                                        return;
                                    }
                                } while (v2.validateQty(product_Qty));

                                for (FoodProduct foodProduct : Fprod) {
                                    if (foodProduct.getProdID().equals(productID)) {
                                        totalAmount = foodProduct.getProdUnitPrice() * Double.parseDouble(product_Qty);
                                        supplierID = foodProduct.getProdSupplierID();
                                    }
                                }
                                orderPrinter.showOrderSummary(productID, Integer.parseInt(product_Qty), supplierID, totalAmount);
                                do {
                                    System.out.print("Confirm Order? (Y/N): ");
                                    confirm_order = scan.nextLine().toUpperCase();
                                } while (Validation.validateConfirmation(confirm_order));

                                if (confirm_order.charAt(0) == 'Y') {
                                    updateArrayList("PurchasedOrder.txt", purOrder);
                                    purOrder.add(new PurchaseOrder(id, time.format(formatter), temp_productID, Integer.parseInt(product_Qty), totalAmount, supplierID));
                                    writeToFile();

                                    for (FoodProduct foodProduct : Fprod) {
                                        if (productID.equals(foodProduct.getProdID())) {
                                            foodProduct.addProdQuantity(Integer.parseInt(product_Qty));
                                        }
                                    }
                                    writeFoodProductFile(Fprod);

                                    Fprod = readFoodProductFile();
                                }

                            } else {
                                isTrue = true;
                            }
                        }

                    } while (isNotSupplier || isTrue || isSameProductID || isNotFound);
                }

            } while (isNotSupplier || isTrue || isSameProductID || isNotFound);
        }


        do {
            System.out.print("Do you want to make the purchase Order Again? (Y/N):");
            order_again = scan.nextLine().toUpperCase();
            if (order_again.charAt(0) == 'N') {
                System.out.println("Thank you for your following Order.");
            }
        } while (Validation.validateConfirmation(order_again));


    }
    
}
    

    


