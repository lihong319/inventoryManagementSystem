package login;

import java.io.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.time.*;

public class StockTransfer implements stockOutInterface{
    private String transferId;
    private LocalDate transferDate;
    private ArrayList<Product> product;
    private Warehouse warehouse;

    //constructor
    public StockTransfer(){}

    public StockTransfer(String transferId, LocalDate transferDate, ArrayList<Product> product, Warehouse warehouse){
        this.transferId = transferId;
        this.transferDate = transferDate;
        this.product = product;
        this.warehouse = warehouse;
    }

    Scanner st = new Scanner(System.in);


    //getter and setter
    public String getTransferId() {
        return transferId;
    }

    public void setTransferId(String transferId) {
        this.transferId = transferId;
    }

    public LocalDate getTransferDate() {
        return transferDate;
    }

    public void setTransferDate(LocalDate transferDate) {
        this.transferDate = transferDate;
    }

    public ArrayList<Product> getProduct() {
        return product;
    }

    public void setProduct(ArrayList<Product> product) {
        this.product = product;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }




    public void stockTransferMenu() throws IOException {
        int choice;

        while(true) {

            for (int i = 0; i < 40; i++) {
                System.out.print("=");
            }
            System.out.printf("%-20s", "Stock Transfer Module");
            for (int i = 0; i < 40; i++) {
                System.out.print("=");
            }
            System.out.println("\n\n");

            System.out.println("1. Create New Stock transfer");
            System.out.println("2. Modify Stock Transfer details");
            System.out.println("3. View Stock Transfer details");
            System.out.println("4. Cancel Stock Transfer");
            System.out.println("5. Exit Stock Transfer module");
            System.out.printf("%-60s : ", "Please enter your choice");
            choice = st.nextInt();
            st.nextLine();// rewind standard input

            if(choice == 1){
                createStockTransfer();
            }
            else if(choice == 2){
                modifyStockTransfer();
            }
            else if(choice == 3){
                viewStockTransfer();
            }
            else if(choice == 4){
                deleteStockTransfer();
            }
            else if(choice == 5){
                break;
            }
            else{
                System.out.println("Invalid Choice!");
            }
        }
    }

    public void createStockTransfer() throws IOException {

        ArrayList<StockTransfer> transfers = readStockTransfer();


        Warehouse warehouse = new Warehouse();
        ArrayList<Warehouse> warehouses = warehouse.readWarehouse();

        Product product = new Product();
        ArrayList<Product> products = product.readProductFile();

        FoodProduct foodProduct = new FoodProduct();
        ArrayList<FoodProduct> foodProducts = foodProduct.readFoodProductFile();

        String lastTransferId = transfers.isEmpty() ? "T000" : transfers.get(transfers.size() - 1).getTransferId();
        String nextTransferId = generateNextTransferId(lastTransferId);

        LocalDate currentDate = LocalDate.now();

        boolean transferConfirm = false;




        ArrayList<Product> selectedProducts = new ArrayList<>();
        ArrayList<FoodProduct> selectedFoodProducts = new ArrayList<>();
        Warehouse selectedWarehouse = null;


        // remove the expired food product
        Iterator<FoodProduct> iterator = foodProducts.iterator();
        while (iterator.hasNext()) {
            FoodProduct fp = iterator.next();
            LocalDate expiredDate = LocalDate.of(fp.getExpiredYear(), fp.getExpiredMonth(), fp.getExpiredDay());

            if (expiredDate.isBefore(currentDate)) {
                iterator.remove();  // Remove the food product if it's expired
            }
        }


        for (int i = 0; i < 100; i++) {
            System.out.print("=");
        }
        System.out.printf("\n%-40s%-20s%-40s\n", "", "Create Stock Transfer", "");
        for (int i = 0; i < 100; i++) {
            System.out.print("=");
        }
        System.out.println("\n\n");

        do {
            String location = "";

            boolean warehouseConfirm = false;



            System.out.println("Transfer ID: " + nextTransferId);
            System.out.println("Transfer Date: " + currentDate.getDayOfMonth() + "/" + currentDate.getMonthValue() + "/" + currentDate.getYear());
            do {

                System.out.print("Enter Warehouse Location: ");
                location = st.nextLine().trim();

                if(location.equalsIgnoreCase("xxx")){
                    break;
                }

                System.out.print("\n");

                List<Warehouse> matchingWarehouses = new ArrayList<>();

                // Search for warehouse by location

                for (Warehouse wh : warehouses) {

                    if (wh.getWarehouseLocation().equalsIgnoreCase(location)) {
                        matchingWarehouses.add(wh);
                    }
                }

                if (matchingWarehouses.isEmpty()) {
                    System.out.println("Warehouse Not Found!!\n");
                } else if (matchingWarehouses.size() == 1) {
                    //only one warehouse found
                    selectedWarehouse = matchingWarehouses.get(0);
                    warehouse.displayWarehouseDetails(selectedWarehouse);

                    System.out.print("Confirm this warehouse location? (Y = yes): ");
                    String confirm = st.nextLine().toUpperCase();

                    if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes")) {
                        warehouseConfirm = true;
                    }
                } else {
                    //Multiple Warehouses found
                    System.out.println("\nMultiple warehouses found at this location");
                    for (Warehouse wh : matchingWarehouses) {
                        warehouse.displayWarehouseDetails(wh);
                    }

                    do {
                        System.out.print("\nEnter the Warehouse ID you want to selected: ");
                        String selectedWarehouseId = st.nextLine().trim();


                        for (Warehouse wh : matchingWarehouses) {
                            if (wh.getWarehouseId().equalsIgnoreCase(selectedWarehouseId)) {
                                selectedWarehouse = wh;

                                break;
                            }
                        }

                        if (selectedWarehouse != null) {
                            //confirm the selected warehouse ID
                            warehouse.displayWarehouseDetails(selectedWarehouse);
                            System.out.print("Confirm this Warehouse ID? (Y = yes): ");
                            String confirm = st.nextLine().toUpperCase();

                            if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes")) {
                                warehouseConfirm = true;
                            } else {
                                selectedWarehouse = null;
                            }


                        } else {
                            System.out.println("Invalid Warehouse ID entered. Please try again.\n");

                        }
                    } while (selectedWarehouse == null || !warehouseConfirm);
                }
            } while (!warehouseConfirm);

            System.out.println("\nWarehouse Selected: ");
            //displayWarehouseDetails(selectedWarehouse);

            // Product Selection
            while (true) {
                Product selectedProduct = null;
                FoodProduct selectedFoodProduct = null;
                System.out.print("\nEnter Product Name (XXX to stop): ");
                String prodName = st.nextLine().trim();

                if (prodName.equalsIgnoreCase("xxx")) {
                    break;
                }


                List<Product> matchingProducts = new ArrayList<>();
                List<FoodProduct> matchingFoodProducts = new ArrayList<>();

                // Search for the product name in Product list
                for (Product p : products) {
                    if (p.getProdName().equalsIgnoreCase(prodName)) {
                        matchingProducts.add(p);
                    }
                }

                // Search for the product name in FoodProduct list
                for (FoodProduct fp : foodProducts) {
                    if (fp.getProdName().equalsIgnoreCase(prodName)) {
                        matchingFoodProducts.add(fp);
                    }
                }

                if (matchingProducts.isEmpty() && matchingFoodProducts.isEmpty()) {
                    System.out.println("Product Not Found!\n");
                }
                else {
                    int totalMatches = matchingProducts.size() + matchingFoodProducts.size();

                    if (totalMatches == 1) {
                        // Only one product found
                        if (matchingProducts.size() == 1) {
                            selectedProduct = matchingProducts.get(0);
                            product.displayProductDetails(selectedProduct);

                            System.out.print("Confirm this Product? (Y = yes): ");
                            String confirm = st.nextLine().trim().toUpperCase();

                            if ((confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes"))) {
                                System.out.print("Enter Transfer Quantity: ");
                                String quantityInput = st.nextLine().trim();

                                while (!checkIsDigit(quantityInput)) {
                                    System.out.println("Invalid quantity. Please enter a valid numeric value that is greater than zero.");
                                    System.out.print("Enter Transfer Quantity: ");
                                    quantityInput = st.nextLine().trim();
                                }
                                int qty = Integer.parseInt(quantityInput);

                                //check whether out of stock
                                if(selectedProduct.getProdQuantity() >= qty){
                                    selectedProduct.setProdQuantity(qty);
                                    selectedProducts.add(selectedProduct);
                                    products.remove(selectedProduct);
                                }
                                else{
                                    System.out.println("Product Out of stock!!");
                                }



                            } else {
                                // Handle if user does not confirm; could loop or exit
                                System.out.println("Product selection not confirmed.\n");
                                // You may choose to loop back or handle accordingly
                            }
                        } else {
                            // Only one food product found
                            selectedFoodProduct = matchingFoodProducts.get(0);
                             foodProduct.displayFoodProductDetails(selectedFoodProduct);

                            System.out.print("Confirm this Food Product? (Y = yes): ");
                            String confirm = st.nextLine().trim().toUpperCase();

                            if ((confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes"))) {
                                System.out.print("Enter Transfer Quantity: ");
                                String quantityInput = st.nextLine().trim();

                                while (!checkIsDigit(quantityInput)) {
                                    System.out.println("Invalid quantity. Please enter a valid numeric value that is greater than zero.");
                                    System.out.print("Enter Transfer Quantity: ");
                                    quantityInput = st.nextLine().trim();
                                }
                                int qty = Integer.parseInt(quantityInput);
                                //check whether out of stock
                                if(selectedFoodProduct.getProdQuantity() >= qty){
                                    selectedFoodProduct.setProdQuantity(qty);
                                    selectedFoodProducts.add(selectedFoodProduct);
                                    foodProducts.remove(selectedFoodProduct);
                                }
                                else{
                                    System.out.println("Product Out of Stock!!");
                                }

                            } else {
                                // Handle if user does not confirm; could loop or exit
                                System.out.println("Food Product selection not confirmed.\n");
                                // You may choose to loop back or handle accordingly
                            }
                        }
                    }
                    else {
                        // Multiple products found
                        System.out.println("\nMultiple products found:");
                        for (Product p : matchingProducts) {
                             product.displayProductDetails(p);
                            System.out.println("Type: Product");
                            System.out.println();
                        }
                        for (FoodProduct fp : matchingFoodProducts) {
                             foodProduct.displayFoodProductDetails(fp);
                            System.out.println("Type: FoodProduct");
                            System.out.println();
                        }

                        boolean productSelected = false;
                        while (!productSelected) {
                            System.out.print("Enter the Product ID of the product you want to select: ");
                            String selectedProductId = st.nextLine().trim();

                            Product tempProduct = null;
                            FoodProduct tempFoodProduct = null;

                            // Search in Products
                            for (Product p : matchingProducts) {
                                if (p.getProdID().equalsIgnoreCase(selectedProductId)) {
                                    tempProduct = p;
                                    break;
                                }
                            }

                            // If not found in Products, search in FoodProducts
                            if (tempProduct == null) {
                                for (FoodProduct fp : matchingFoodProducts) {
                                    if (fp.getProdID().equalsIgnoreCase(selectedProductId)) {
                                        tempFoodProduct = fp;
                                        break;
                                    }
                                }
                            }

                            if (tempProduct != null || tempFoodProduct != null) {
                                if (tempProduct != null) {
                                    product.displayProductDetails(tempProduct);
                                    System.out.print("Confirm this Product? (Y = yes): ");
                                    String confirm = st.nextLine().trim().toUpperCase();

                                    if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes")) {
                                        System.out.print("Enter Transfer Quantity: ");
                                        String quantityInput = st.nextLine().trim();

                                        while (!checkIsDigit(quantityInput)) {
                                            System.out.println("Invalid quantity. Please enter a valid numeric value that is greater than zero.");
                                            System.out.print("Enter Transfer Quantity: ");
                                            quantityInput = st.nextLine().trim();
                                        }

                                        int qty = Integer.parseInt(quantityInput);
                                        //check whether out of stock
                                        if(tempProduct.getProdQuantity() >= qty){
                                            tempProduct.setProdQuantity(qty);
                                            selectedProducts.add(tempProduct);
                                            products.remove(tempProduct);
                                            productSelected = true;
                                        }
                                        else{
                                            System.out.println("Product Out of Stock!!");
                                        }

                                    } else {
                                        System.out.println("Product not confirmed. Please select again.\n");
                                    }
                                } else {
                                     foodProduct.displayFoodProductDetails(tempFoodProduct);
                                    System.out.print("Confirm this Food Product? (Y = yes): ");
                                    String confirm = st.nextLine().trim().toUpperCase();

                                    if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes")) {
                                        System.out.print("Enter Transfer Quantity: ");
                                        int qty = Integer.parseInt(st.nextLine().trim());
                                        //check whether out of stock
                                        if(tempFoodProduct.getProdQuantity() >= qty){
                                            tempFoodProduct.setProdQuantity(qty);
                                            selectedFoodProducts.add(tempFoodProduct);
                                            foodProducts.remove(tempFoodProduct);//remove ensure no show twice after selected
                                            productSelected = true;
                                        }
                                        else{
                                            System.out.println("Product out of Stock");
                                        }

                                    } else {
                                        System.out.println("Food Product not confirmed. Please select again.\n");
                                    }
                                }
                            } else {
                                System.out.println("Invalid Product ID entered. Please try again.\n");
                            }
                        }

                    }

                    // At this point, either selectedProduct or selectedFoodProduct is selected
                    // You can handle them accordingly in the subsequent logic
                    // For example:
                    if (selectedProduct != null) {
                        //System.out.println("\nProduct Selected:");
                        //displayProductDetails(selectedProduct);
                        // Proceed with selectedProduct
                    } else if (selectedFoodProduct != null) {
                        //System.out.println("\nFood Product Selected:");
                        //displayFoodProductDetails(selectedFoodProduct);
                        // Proceed with selectedFoodProduct
                    }
                }
            }

            double total = 0;
            System.out.println("Summary of Selected Items:");
            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }
            System.out.printf("\n|%-39s|%-59s|\n", "Transfer ID", nextTransferId);

            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }

            System.out.printf("\n|%-39s|%02d/%02d/%04d %-48s|\n", "Transfer Date",
                    currentDate.getDayOfMonth(),
                    currentDate.getMonthValue(),
                    currentDate.getYear(), "");

            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }

            System.out.printf("\n|%-24s|%-14s|%-24s|%-34s|\n", "Warehouse ID", selectedWarehouse.getWarehouseId(), "Warehouse Location", selectedWarehouse.getWarehouseLocation());

            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }

            System.out.printf("\n|%-10s|%-55s|%-10s|%-10s|%-10s|\n", "Product ID", "Product Name", "Unit Price", "Quantity", "Subtotal");

            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }

            for(Product sp : selectedProducts){
                double unitPrice = sp.getProdUnitPrice();
                int quantity = sp.getProdQuantity();
                double subTotal = unitPrice * quantity;
                total += subTotal;
                System.out.printf("\n|%-10s|%-55s|%10.2f|%10d|%10.2f|\n", sp.getProdID(), sp.getProdName(), unitPrice, quantity, subTotal);
            }

            for(FoodProduct sfp : selectedFoodProducts){
                double unitPrice = sfp.getProdUnitPrice();
                int quantity = sfp.getProdQuantity();
                double subTotal = unitPrice * quantity;
                total += subTotal;
                System.out.printf("\n|%-10s|%-55s|%10.2f|%10d|%10.2f|\n", sfp.getProdID(), sfp.getProdName(), unitPrice, quantity, subTotal);
            }


            System.out.printf("\n|%-10s %-55s %10s %-10s|%10.2f|\n", "", "", "", "Total", total);
            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }

            System.out.println("\n");


            System.out.print("Confirm Stock Transfer? (Y = yes): ");
            String confirm = st.nextLine().trim().toUpperCase();

            if(confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes")){
                transferConfirm = true;
            }

            if (transferConfirm) {
                appendStockTransfer(nextTransferId, selectedWarehouse.getWarehouseId(), currentDate, selectedProducts, selectedFoodProducts);

                //very important overwrite back
                products = product.readProductFile();
                foodProducts = foodProduct.readFoodProductFile();

                // Deduct quantities from products and food products in memory
                for (Product selectedProduct : selectedProducts) {

                    for (Product p : products) {

                        if (p.getProdID().equalsIgnoreCase(selectedProduct.getProdID())) {
                            // Deduct the transfer quantity from the original quantity

                            int updatedQty = p.getProdQuantity() - selectedProduct.getProdQuantity();
                            p.setProdQuantity(updatedQty);
                            break;
                        }
                    }
                }
                for (FoodProduct selectedFoodProduct : selectedFoodProducts) {
                    for (FoodProduct fp : foodProducts) {
                        if (fp.getProdID().equalsIgnoreCase(selectedFoodProduct.getProdID())) {
                            // Deduct the transfer quantity from the original quantity
                            int updatedQty = fp.getProdQuantity() - selectedFoodProduct.getProdQuantity();
                            fp.setProdQuantity(updatedQty);
                            break;
                        }
                    }
                }

                // Write updated products back to the file
                boolean productWriteStatus = product.writeProductFile(products);
                if (!productWriteStatus) {
                    System.err.println("Error updating Product.txt file.");
                }

                // Write updated food products back to the file
                boolean foodProductWriteStatus = foodProduct.writeFoodProductFile(foodProducts);
                if (!foodProductWriteStatus) {
                    System.err.println("Error updating FoodProduct.txt file.");
                }

                System.out.println("Stock transfer completed and product quantities updated successfully.");
            }

        }while(!transferConfirm);

        System.out.println("\n\n\n");


    }

    public void  modifyStockTransfer() throws IOException {

        // Adjusted for single or double digits
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("d/M/yyyy");

        ArrayList<StockTransfer> stockTransfers = readStockTransfer();

        Warehouse warehouse = new Warehouse();
        ArrayList<Warehouse> warehouses = warehouse.readWarehouse();

        Product product = new Product();
        ArrayList<Product> products = product.readProductFile();

        Map<String, Product> productMap = new HashMap<>();
        for (Product prod : products) {
            productMap.put(prod.getProdID(), prod);
        }

        FoodProduct foodProduct = new FoodProduct();
        ArrayList<FoodProduct> foodProducts = foodProduct.readFoodProductFile();

        Map<String, FoodProduct> foodProductMap = new HashMap<>();
        for (FoodProduct fp : foodProducts){
            foodProductMap.put(fp.getProdID(),fp);
        }

        ArrayList<Product> selectedProducts = new ArrayList<>();
        ArrayList<FoodProduct> selectedFoodProducts = new ArrayList<>();
        Warehouse selectedWarehouse = null;


        ArrayList<Product> cancel = new ArrayList<>();

        boolean modifyProd = false;
        String confirmST;


        for (int i = 0; i < 100; i++) {
            System.out.print("=");
        }
        System.out.printf("\n%-40s%-20s%-40s\n", "", "Modify Stock Transfer", "");
        for (int i = 0; i < 100; i++) {
            System.out.print("=");
        }
        System.out.println("\n\n");

        while (true) {
            boolean found = false;
            modifyProd = false;

            StockTransfer modifyST = new StockTransfer();




            //boolean editWarehouse = true;
            System.out.print("Enter Stock Transfer ID to modify (XXX to stop): ");
            String id = st.nextLine().trim().toUpperCase();

            if (id.equalsIgnoreCase("xxx")){
                break;
            }


            //
            for(StockTransfer stockTransfer : stockTransfers){
                if (id.equalsIgnoreCase(stockTransfer.getTransferId())) {
                    found = true;
                    double total = 0;

                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    System.out.printf("\n|%-39s|%-59s|\n", "Transfer ID", stockTransfer.getTransferId());
                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    System.out.printf("\n|%-39s|%02d/%02d/%04d %-48s|\n", "Transfer Date",
                            stockTransfer.getTransferDate().getDayOfMonth(),
                            stockTransfer.getTransferDate().getMonthValue(),
                            stockTransfer.getTransferDate().getYear(), "");

                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    // Find the warehouse location
                    //
                    for (Warehouse warehousesLoop : warehouses) {
                        if (warehousesLoop.getWarehouseId().equals(stockTransfer.getWarehouse().getWarehouseId())) {
                            System.out.printf("\n|%-24s|%-14s|%-24s|%-34s|\n", "Warehouse ID", stockTransfer.getWarehouse().getWarehouseId(), "Warehouse Location", warehousesLoop.getWarehouseLocation());

                            break;
                        }
                    }



                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    System.out.printf("\n|%-10s|%-55s|%-10s|%-10s|%-10s|\n", "Product ID", "Product Name", "Unit Price", "Quantity", "Subtotal");

                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    for (Product productLoop : stockTransfer.getProduct()) {
                        String prodID = productLoop.getProdID();
                        String prodName = "";
                        double unitPrice = 0.0;
                        double subTotal = 0.0;

                        // Check in productMap or foodProductMap
                        if (productMap.containsKey(prodID)) {
                            Product fullProductDetails = productMap.get(prodID);
                            prodName = fullProductDetails.getProdName();
                            unitPrice = fullProductDetails.getProdUnitPrice();




                        } else if (foodProductMap.containsKey(prodID)) {
                            FoodProduct fullProductDetails = foodProductMap.get(prodID);
                            prodName = fullProductDetails.getProdName();
                            unitPrice = fullProductDetails.getProdUnitPrice();




                        }

                        subTotal = calSubTotal(unitPrice, productLoop.getProdQuantity());
                        total += subTotal;

                        System.out.printf("\n|%-10s|%-55s|%10.2f|%10d|%10.2f|\n", prodID, prodName, unitPrice, productLoop.getProdQuantity(), subTotal);



                    }

                    System.out.printf("\n|%-10s %-55s %10s %-10s|%10.2f|\n", "", "", "", "Total", total);
                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    System.out.println("\n");



                    modifyST.setTransferId(stockTransfer.getTransferId());
                    modifyST.setTransferDate(stockTransfer.getTransferDate());
                    modifyST.setProduct(stockTransfer.getProduct());//successful
                    modifyST.setWarehouse(stockTransfer.getWarehouse());

                    break;

                }
            }


            if(!found){
                System.out.println("Stock Transfer not found!");
                continue;
            }

            //stop here
            System.out.print("Do you want to modify transfer date? (Y = yes): ");
            String modifyDate = st.nextLine().trim().toUpperCase();

            if(modifyDate.equalsIgnoreCase("y") || modifyDate.equalsIgnoreCase("yes")){
                boolean validDate = false;
                LocalDate transferDate = null;
                do {

                    System.out.print("Enter new Transfer Date (dd/mm/yyyy): ");
                    String date = st.nextLine();

                    try {
                        // Parse the string into a LocalDate
                        transferDate = LocalDate.parse(date, dateFormat);
                        System.out.println("Transfer Date entered: " + dateFormat.format(transferDate));
                        validDate = true;
                        modifyST.setTransferDate(transferDate);
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format. Please enter the date in d/m/yyyy format.");
                    }
                }while(!validDate);
            }

            System.out.print("Do you want to Modify Warehouse? (Y = yes): ");
            String modifyWarehouse = st.nextLine().trim().toUpperCase();

            //modify warehouse
            if(modifyWarehouse.equalsIgnoreCase("y") || modifyWarehouse.equalsIgnoreCase("yes")){

                //copy from create stock transfer
                boolean warehouseConfirm = false;
                do {
                    System.out.print("Enter new Warehouse location: ");
                    String wLocation = st.nextLine().trim().toUpperCase();

                    //
                    List<Warehouse> matchingWarehouses = new ArrayList<>();

                    // Search for warehouse by location

                    for (Warehouse wh : warehouses) {

                        if (wh.getWarehouseLocation().equalsIgnoreCase(wLocation)) {
                            matchingWarehouses.add(wh);
                        }
                    }

                    if (matchingWarehouses.isEmpty()) {
                        System.out.println("Warehouse Not Found!!\n");
                    } else if (matchingWarehouses.size() == 1) {
                        //only one warehouse found
                        selectedWarehouse = matchingWarehouses.get(0);
                        warehouse.displayWarehouseDetails(selectedWarehouse);

                        System.out.print("Confirm this warehouse location? (Y = yes): ");
                        String confirm = st.nextLine().toUpperCase();

                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes")) {
                            warehouseConfirm = true;
                        }
                    } else {
                        //Multiple Warehouses found
                        System.out.println("\nMultiple warehouses found at this location");
                        for (Warehouse wh : matchingWarehouses) {
                            warehouse.displayWarehouseDetails(wh);
                        }

                        do {
                            System.out.print("\nEnter the Warehouse ID you want to selected: ");
                            String selectedWarehouseId = st.nextLine().trim();


                            for (Warehouse wh : matchingWarehouses) {
                                if (wh.getWarehouseId().equalsIgnoreCase(selectedWarehouseId)) {
                                    selectedWarehouse = wh;

                                    break;
                                }
                            }

                            if (selectedWarehouse != null) {
                                //confirm the selected warehouse ID
                                warehouse.displayWarehouseDetails(selectedWarehouse);
                                System.out.print("Confirm this Warehouse ID? (Y = yes): ");
                                String confirm = st.nextLine().toUpperCase();

                                if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes")) {
                                    warehouseConfirm = true;
                                    modifyST.setWarehouse(selectedWarehouse);
                                } else {
                                    selectedWarehouse = null;
                                }


                            } else {
                                System.out.println("Invalid Warehouse ID entered. Please try again.\n");

                            }
                        } while (selectedWarehouse == null || !warehouseConfirm);
                    }


                }while(!warehouseConfirm);

                modifyST.setWarehouse(selectedWarehouse);
            }




            // modify product
            System.out.print("Do you want to modify product? (Y = yes): ");
            String editProd = st.nextLine().trim().toUpperCase();

            if(editProd.equalsIgnoreCase("y") || editProd.equalsIgnoreCase("yes")){
                modifyProd = true;
                //copy from create stock transfer
                while (true)  {
                    Product selectedProduct = null;
                    FoodProduct selectedFoodProduct = null;
                    System.out.print("\nEnter Product Name (XXX to stop): ");
                    String prodName = st.nextLine().trim();

                    if (prodName.equalsIgnoreCase("xxx")) {
                        break;
                    }


                    List<Product> matchingProducts = new ArrayList<>();
                    List<FoodProduct> matchingFoodProducts = new ArrayList<>();

                    // Search for the product name in Product list
                    for (Product p : products) {
                        if (p.getProdName().equalsIgnoreCase(prodName)) {
                            matchingProducts.add(p);
                        }
                    }

                    // Search for the product name in FoodProduct list
                    for (FoodProduct fp : foodProducts) {
                        if (fp.getProdName().equalsIgnoreCase(prodName)) {
                            matchingFoodProducts.add(fp);
                        }
                    }

                    if (matchingProducts.isEmpty() && matchingFoodProducts.isEmpty()) {
                        System.out.println("Product Not Found!\n");
                    }
                    else {
                        int totalMatches = matchingProducts.size() + matchingFoodProducts.size();

                        if (totalMatches == 1) {
                            // Only one product found
                            if (matchingProducts.size() == 1) {
                                selectedProduct = matchingProducts.get(0);
                                product.displayProductDetails(selectedProduct);

                                System.out.print("Confirm this Product? (Y = yes): ");
                                String confirm = st.nextLine().trim().toUpperCase();

                                if ((confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes"))) {
                                    System.out.print("Enter Transfer Quantity: ");
                                    String quantityInput = st.nextLine().trim();

                                    while (!checkIsDigit(quantityInput)) {
                                        System.out.println("Invalid quantity. Please enter a valid numeric value that is greater than zero.");
                                        System.out.print("Enter Transfer Quantity: ");
                                        quantityInput = st.nextLine().trim();
                                    }
                                    int qty = Integer.parseInt(quantityInput);

                                    //check whether out of stock
                                    if(selectedProduct.getProdQuantity() >= qty){
                                        selectedProduct.setProdQuantity(qty);
                                        selectedProducts.add(selectedProduct);
                                        products.remove(selectedProduct);
                                    }
                                    else{
                                        System.out.println("Product Out of stock!!");
                                    }



                                } else {
                                    // Handle if user does not confirm; could loop or exit
                                    System.out.println("Product selection not confirmed.\n");
                                    // You may choose to loop back or handle accordingly
                                }
                            } else {
                                // Only one food product found
                                selectedFoodProduct = matchingFoodProducts.get(0);
                                 foodProduct.displayFoodProductDetails(selectedFoodProduct);

                                System.out.print("Confirm this Food Product? (Y = yes): ");
                                String confirm = st.nextLine().trim().toUpperCase();

                                if ((confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes"))) {
                                    System.out.print("Enter Transfer Quantity: ");
                                    String quantityInput = st.nextLine().trim();

                                    while (!checkIsDigit(quantityInput)) {
                                        System.out.println("Invalid quantity. Please enter a valid numeric value that is greater than zero.");
                                        System.out.print("Enter Transfer Quantity: ");
                                        quantityInput = st.nextLine().trim();
                                    }
                                    int qty = Integer.parseInt(quantityInput);

                                    //check whether out of stock
                                    if(selectedFoodProduct.getProdQuantity() >= qty){
                                        selectedFoodProduct.setProdQuantity(qty);
                                        selectedFoodProducts.add(selectedFoodProduct);
                                        foodProducts.remove(selectedFoodProduct);
                                    }
                                    else{
                                        System.out.println("Product Out of Stock!!");
                                    }

                                } else {
                                    // Handle if user does not confirm; could loop or exit
                                    System.out.println("Food Product selection not confirmed.\n");
                                    // You may choose to loop back or handle accordingly
                                }
                            }
                        }
                        else {
                            // Multiple products found
                            System.out.println("\nMultiple products found:");
                            for (Product p : matchingProducts) {
                                product.displayProductDetails(p);
                                System.out.println("Type: Product");
                                System.out.println();
                            }
                            for (FoodProduct fp : matchingFoodProducts) {
                                 foodProduct.displayFoodProductDetails(fp);
                                System.out.println("Type: FoodProduct");
                                System.out.println();
                            }

                            boolean productSelected = false;
                            while (!productSelected) {
                                System.out.print("Enter the Product ID of the product you want to select: ");
                                String selectedProductId = st.nextLine().trim();

                                Product tempProduct = null;
                                FoodProduct tempFoodProduct = null;

                                // Search in Products
                                for (Product p : matchingProducts) {
                                    if (p.getProdID().equalsIgnoreCase(selectedProductId)) {
                                        tempProduct = p;
                                        break;
                                    }
                                }

                                // If not found in Products, search in FoodProducts
                                if (tempProduct == null) {
                                    for (FoodProduct fp : matchingFoodProducts) {
                                        if (fp.getProdID().equalsIgnoreCase(selectedProductId)) {
                                            tempFoodProduct = fp;
                                            break;
                                        }
                                    }
                                }

                                if (tempProduct != null || tempFoodProduct != null) {
                                    if (tempProduct != null) {
                                        product.displayProductDetails(tempProduct);
                                        System.out.print("Confirm this Product? (Y = yes): ");
                                        String confirm = st.nextLine().trim().toUpperCase();

                                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes")) {
                                            System.out.print("Enter Transfer Quantity: ");
                                            String quantityInput = st.nextLine().trim();

                                            while (!checkIsDigit(quantityInput)) {
                                                System.out.println("Invalid quantity. Please enter a valid numeric value that is greater than zero.");
                                                System.out.print("Enter Transfer Quantity: ");
                                                quantityInput = st.nextLine().trim();
                                            }
                                            int qty = Integer.parseInt(quantityInput);
                                            //check whether out of stock
                                            if(tempProduct.getProdQuantity() >= qty){
                                                tempProduct.setProdQuantity(qty);
                                                selectedProducts.add(tempProduct);
                                                products.remove(tempProduct);
                                                productSelected = true;
                                            }
                                            else{
                                                System.out.println("Product Out of Stock!!");
                                            }

                                        } else {
                                            System.out.println("Product not confirmed. Please select again.\n");
                                        }
                                    } else {
                                         foodProduct.displayFoodProductDetails(tempFoodProduct);
                                        System.out.print("Confirm this Food Product? (Y = yes): ");
                                        String confirm = st.nextLine().trim().toUpperCase();

                                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("Yes")) {
                                            System.out.print("Enter Transfer Quantity: ");
                                            int qty = Integer.parseInt(st.nextLine().trim());
                                            //check whether out of stock
                                            if(tempFoodProduct.getProdQuantity() >= qty){
                                                tempFoodProduct.setProdQuantity(qty);
                                                selectedFoodProducts.add(tempFoodProduct);
                                                foodProducts.remove(tempFoodProduct);//remove ensure no show twice after selected
                                                productSelected = true;
                                            }
                                            else{
                                                System.out.println("Product out of Stock");
                                            }

                                        } else {
                                            System.out.println("Food Product not confirmed. Please select again.\n");
                                        }
                                    }
                                } else {
                                    System.out.println("Invalid Product ID entered. Please try again.\n");
                                }
                            }

                        }




                    }
                }

            }

            // Combine selected regular products and food products into a single list
            ArrayList<Product> allSelectedProducts = new ArrayList<>();
            allSelectedProducts.addAll(selectedProducts);
            allSelectedProducts.addAll(selectedFoodProducts);

            // Set the combined list to the modifyST object
            if(modifyProd) {
                for(Product delete : modifyST.getProduct()){
                    cancel.add(delete);
                }

                //overwrite the original one
                modifyST.setProduct(allSelectedProducts);//
            }
            double finalTotal = 0;
            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }
            System.out.printf("\n|%-39s|%-59s|\n", "Transfer ID", modifyST.getTransferId());
            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }

            System.out.printf("\n|%-39s|%02d/%02d/%04d %-48s|\n", "Transfer Date",
                    modifyST.getTransferDate().getDayOfMonth(),
                    modifyST.getTransferDate().getMonthValue(),
                    modifyST.getTransferDate().getYear(), "");

            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }

            // Find the warehouse location

            for (Warehouse warehousesLoop : warehouses) {
                if (warehousesLoop.getWarehouseId().equals(modifyST.getWarehouse().getWarehouseId())) {
                    System.out.printf("\n|%-24s|%-14s|%-24s|%-34s|\n", "Warehouse ID", modifyST.getWarehouse().getWarehouseId(), "Warehouse Location", warehousesLoop.getWarehouseLocation());

                    break;
                }
            }



            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }

            System.out.printf("\n|%-10s|%-55s|%-10s|%-10s|%-10s|\n", "Product ID", "Product Name", "Unit Price", "Quantity", "Subtotal");

            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }


            for (Product productLoop : modifyST.getProduct()) {
                String prodID = productLoop.getProdID();
                String finalProdName = "";
                double unitPrice = 0.0;
                double subTotal = 0.0;

                // Check in productMap or foodProductMap
                if (productMap.containsKey(prodID)) {
                    Product fullProductDetails = productMap.get(prodID);
                    finalProdName = fullProductDetails.getProdName();
                    unitPrice = fullProductDetails.getProdUnitPrice();
                } else if (foodProductMap.containsKey(prodID)) {
                    FoodProduct fullProductDetails = foodProductMap.get(prodID);
                    finalProdName = fullProductDetails.getProdName();
                    unitPrice = fullProductDetails.getProdUnitPrice();
                }

                subTotal = calSubTotal(unitPrice, productLoop.getProdQuantity());
                finalTotal += subTotal;

                System.out.printf("\n|%-10s|%-55s|%10.2f|%10d|%10.2f|\n", prodID, finalProdName, unitPrice, productLoop.getProdQuantity(), subTotal);

            }

            System.out.printf("\n|%-10s %-55s %10s %-10s|%10.2f|\n", "", "", "", "Total", finalTotal);
            for (int i = 0; i < 100; i++) {
                System.out.print("_");
            }
            System.out.println("\n");

            System.out.print("Confirm Stock Transfer? (Y = yes)");
            confirmST = st.nextLine().trim().toUpperCase();

            if(confirmST.equalsIgnoreCase("y") || confirmST.equalsIgnoreCase("yes")){
                stockTransfers = readStockTransfer();
                for(StockTransfer stockTransfer : stockTransfers){
                    if(stockTransfer.getTransferId().equalsIgnoreCase(modifyST.getTransferId())){
                        stockTransfer.setWarehouse(modifyST.getWarehouse());
                        stockTransfer.setTransferDate(modifyST.getTransferDate());
                        stockTransfer.setProduct(modifyST.getProduct());
                    }
                }

                writeStockTransfer(stockTransfers);

                if(modifyProd){

                    //add then deduct
                    products = product.readProductFile();
                    foodProducts = foodProduct.readFoodProductFile();

                    //cancel, add back to product and food product file
                    for(Product add : cancel){
                        for(Product p : products){
                            if(add.getProdID().equalsIgnoreCase(p.getProdID())){
                                p.setProdQuantity(p.getProdQuantity() + add.getProdQuantity());

                            }
                        }
                        for(FoodProduct fp : foodProducts){
                            if(add.getProdID().equalsIgnoreCase(fp.getProdID())){
                                fp.setProdQuantity(fp.getProdQuantity() + add.getProdQuantity());

                            }
                        }
                    }

                    //deduct back to product and food product file
                    for(Product minus : modifyST.getProduct()){
                        for(Product p : products){
                            if(minus.getProdID().equalsIgnoreCase(p.getProdID())){
                                p.setProdQuantity(p.getProdQuantity() - minus.getProdQuantity());

                            }
                        }
                        for(FoodProduct fp : foodProducts){
                            if(minus.getProdID().equalsIgnoreCase(fp.getProdID())){
                                fp.setProdQuantity(fp.getProdQuantity() - minus.getProdQuantity());

                            }
                        }
                    }

                    product.writeProductFile(products);
                    foodProduct.writeFoodProductFile(foodProducts);


                }

                System.out.println("Stock Transfer has been successfully modified!");

            }
            else{

                System.out.println("Stock Transfer modification has been cancelled!");

            }

        }
    }


    public void viewStockTransfer() throws IOException {
        ArrayList<StockTransfer> transfers = readStockTransfer();
        Warehouse warehouse = new Warehouse();
        ArrayList<Warehouse> warehouses = warehouse.readWarehouse();

        // Read all products and map them by product ID
        ArrayList<Product> products = Product.readProductFile();
        Map<String, Product> productMap = new HashMap<>();
        for (Product prod : products) {
            productMap.put(prod.getProdID(), prod);
        }

        // Read all food products and map them by product ID
        ArrayList<FoodProduct> foodProducts = FoodProduct.readFoodProductFile();
        Map<String, FoodProduct> foodProductMap = new HashMap<>();
        for (FoodProduct fp : foodProducts){
            foodProductMap.put(fp.getProdID(),fp);
        }

        // Display the stock transfers
        for (int i = 0; i < 100; i++) {
            System.out.print("=");
        }
        System.out.printf("\n%-40s%-20s%-40s\n", "", "View Stock Transfer", "");
        for (int i = 0; i < 100; i++) {
            System.out.print("=");
        }
        System.out.println("\n");

        // Input date range from the user
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyy");
        LocalDate startDate = null, endDate = null;

        while (startDate == null) {
            try {
                System.out.print("Enter Start date (d/M/yyyy): ");
                startDate = LocalDate.parse(st.nextLine(), formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please try again.");
            }
        }

        while (endDate == null) {
            try {
                System.out.print("Enter End date (d/M/yyyy): ");
                endDate = LocalDate.parse(st.nextLine(), formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please try again.");
            }
        }

        for (StockTransfer transfer : transfers) {
            if ((startDate.isEqual(transfer.getTransferDate()) || startDate.isBefore(transfer.getTransferDate())) &&
                    (endDate.isEqual(transfer.getTransferDate()) || endDate.isAfter(transfer.getTransferDate()))) {
                double total = 0;
                for (int i = 0; i < 100; i++) {
                    System.out.print("_");
                }

                System.out.printf("\n|%-39s|%-59s|\n", "Transfer ID", transfer.getTransferId());
                for (int i = 0; i < 100; i++) {
                    System.out.print("_");
                }

                System.out.printf("\n|%-39s|%02d/%02d/%04d %-48s|\n", "Transfer Date",
                        transfer.getTransferDate().getDayOfMonth(),
                        transfer.getTransferDate().getMonthValue(),
                        transfer.getTransferDate().getYear(), "");

                for (int i = 0; i < 100; i++) {
                    System.out.print("_");
                }

                // Find the warehouse location
                String location = "";
                for (Warehouse warehousesLoop : warehouses) {
                    if (warehousesLoop.getWarehouseId().equals(transfer.getWarehouse().getWarehouseId())) {
                        location = warehousesLoop.getWarehouseLocation();
                        break;
                    }
                }

                System.out.printf("\n|%-24s|%-14s|%-24s|%-34s|\n", "Warehouse ID", transfer.getWarehouse().getWarehouseId(), "Warehouse Location", location);

                for (int i = 0; i < 100; i++) {
                    System.out.print("_");
                }

                System.out.printf("\n|%-10s|%-55s|%-10s|%-10s|%-10s|\n", "Product ID", "Product Name", "Unit Price", "Quantity", "Subtotal");

                for (int i = 0; i < 100; i++) {
                    System.out.print("_");
                }

                for (Product productLoop : transfer.getProduct()) {
                    String prodID = productLoop.getProdID();
                    String prodName = "";
                    double unitPrice = 0.0;
                    double subTotal = 0.0;

                    // Check in productMap or foodProductMap
                    if (productMap.containsKey(prodID)) {
                        Product fullProductDetails = productMap.get(prodID);
                        prodName = fullProductDetails.getProdName();
                        unitPrice = fullProductDetails.getProdUnitPrice();
                    } else if (foodProductMap.containsKey(prodID)) {
                        FoodProduct fullProductDetails = foodProductMap.get(prodID);
                        prodName = fullProductDetails.getProdName();
                        unitPrice = fullProductDetails.getProdUnitPrice();
                    }

                    subTotal = calSubTotal(unitPrice, productLoop.getProdQuantity());
                    total += subTotal;

                    System.out.printf("\n|%-10s|%-55s|%10.2f|%10d|%10.2f|\n", prodID, prodName, unitPrice, productLoop.getProdQuantity(), subTotal);

                }

                System.out.printf("\n|%-10s %-55s %10s %-10s|%10.2f|\n", "", "", "", "Total", total);
                for (int i = 0; i < 100; i++) {
                    System.out.print("_");
                }
                System.out.println("\n\n\n");
            }
        }
    }

    public void deleteStockTransfer() throws IOException {

        ArrayList<StockTransfer> stockTransfers = readStockTransfer();

        Warehouse warehouse = new Warehouse();
        ArrayList<Warehouse> warehouses = warehouse.readWarehouse();

        Product product = new Product();
        ArrayList<Product> products = product.readProductFile();
        Map<String, Product> productMap = new HashMap<>();
        for (Product prod : products) {
            productMap.put(prod.getProdID(), prod);
        }

        FoodProduct foodProduct = new FoodProduct();
        ArrayList<FoodProduct> foodProducts = foodProduct.readFoodProductFile();
        Map<String, FoodProduct> foodProductMap = new HashMap<>();
        for (FoodProduct fp : foodProducts){
            foodProductMap.put(fp.getProdID(),fp);
        }

        for (int i = 0; i < 100; i++) {
            System.out.print("=");
        }
        System.out.printf("\n%-40s%-20s%-40s\n", "", "Cancel Stock Transfer", "");
        for (int i = 0; i < 100; i++) {
            System.out.print("=");
        }
        System.out.println("\n\n");

        while(true) {
            boolean found = false;
            System.out.print("Enter Stock Transfer ID (XXX to stop): ");
            String id = st.nextLine().trim().toUpperCase();

            if(id.equalsIgnoreCase("XXX")){
                break;
            }
            Iterator<StockTransfer> iterator = stockTransfers.iterator();

            while(iterator.hasNext()){
                StockTransfer stockTransfer = iterator.next();

                if(id.equalsIgnoreCase(stockTransfer.getTransferId())){
                    double total = 0;
                    found = true;

                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    System.out.printf("\n|%-39s|%-59s|\n", "Transfer ID", stockTransfer.getTransferId());
                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    System.out.printf("\n|%-39s|%02d/%02d/%04d %-48s|\n", "Transfer Date",
                            stockTransfer.getTransferDate().getDayOfMonth(),
                            stockTransfer.getTransferDate().getMonthValue(),
                            stockTransfer.getTransferDate().getYear(), "");

                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    // Find the warehouse location
                    String location = "";
                    for (Warehouse warehousesLoop : warehouses) {
                        if (warehousesLoop.getWarehouseId().equals(stockTransfer.getWarehouse().getWarehouseId())) {
                            location = warehousesLoop.getWarehouseLocation();
                            break;
                        }
                    }

                    System.out.printf("\n|%-24s|%-14s|%-24s|%-34s|\n", "Warehouse ID", stockTransfer.getWarehouse().getWarehouseId(), "Warehouse Location", location);

                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    System.out.printf("\n|%-10s|%-55s|%-10s|%-10s|%-10s|\n", "Product ID", "Product Name", "Unit Price", "Quantity", "Subtotal");

                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    for (Product productLoop : stockTransfer.getProduct()) {
                        String prodID = productLoop.getProdID();
                        String prodName = "";
                        double unitPrice = 0.0;
                        double subTotal = 0.0;

                        // Check in productMap or foodProductMap
                        if (productMap.containsKey(prodID)) {
                            Product fullProductDetails = productMap.get(prodID);
                            prodName = fullProductDetails.getProdName();
                            unitPrice = fullProductDetails.getProdUnitPrice();
                        } else if (foodProductMap.containsKey(prodID)) {
                            FoodProduct fullProductDetails = foodProductMap.get(prodID);
                            prodName = fullProductDetails.getProdName();
                            unitPrice = fullProductDetails.getProdUnitPrice();
                        }

                        subTotal = calSubTotal(unitPrice, productLoop.getProdQuantity());
                        total += subTotal;

                        System.out.printf("\n|%-10s|%-55s|%10.2f|%10d|%10.2f|\n", prodID, prodName, unitPrice, productLoop.getProdQuantity(), subTotal);

                    }

                    System.out.printf("\n|%-10s %-55s %10s %-10s|%10.2f|\n", "", "", "", "Total", total);
                    for (int i = 0; i < 100; i++) {
                        System.out.print("_");
                    }

                    System.out.println("\n");

                    System.out.print("Do you want to cancel this Stock Transfer? (Y = yes) :");
                    String delete = st.nextLine().trim().toUpperCase();

                    if(delete.equalsIgnoreCase("Y") || delete.equalsIgnoreCase("YES")){
                        adjustProductQuantities(stockTransfer, productMap, foodProductMap);
                        iterator.remove();
                    }
                    else{
                        System.out.println("Deletion cancelled!");
                    }
                    break;
                }
            }
            if(!found){
                System.out.println("\nStock Transfer not found!");
            }
        }

        // Sort products and food products by their IDs before writing back to files
        List<Product> sortedProducts = new ArrayList<>(productMap.values());
        sortedProducts.sort(Comparator.comparing(Product::getProdID));

        List<FoodProduct> sortedFoodProducts = new ArrayList<>(foodProductMap.values());
        sortedFoodProducts.sort(Comparator.comparing(FoodProduct::getProdID));


        // Write updated stock transfers back to file
        writeStockTransfer(stockTransfers);

        // Write updated product data back to files
        product.writeProductFile(new ArrayList<>(sortedProducts));
        foodProduct.writeFoodProductFile(new ArrayList<>(sortedFoodProducts));


    }

    public void adjustProductQuantities(StockTransfer stockTransfer, Map<String, Product> productMap, Map<String, FoodProduct> foodProductMap) {
        for (Product productLoop : stockTransfer.getProduct()) {
            String prodID = productLoop.getProdID();
            int quantityToAdd = productLoop.getProdQuantity();

            // Check if it's a regular product or a food product
            if (productMap.containsKey(prodID)) {
                Product product = productMap.get(prodID);
                product.setProdQuantity(product.getProdQuantity() + quantityToAdd); // Increase the quantity
            } else if (foodProductMap.containsKey(prodID)) {
                FoodProduct foodProduct = foodProductMap.get(prodID);
                foodProduct.setProdQuantity(foodProduct.getProdQuantity() + quantityToAdd); // Increase the quantity
            }
        }
    }

    public double calSubTotal(double price, int qty){
        return price * qty;
    }

    public String generateNextTransferId(String lastTransferId){
        // Extract the numeric part of the last ID
        int lastIdNum = Integer.parseInt(lastTransferId.substring(1));
        // Increase 1
        int nextIdNum = lastIdNum + 1;
        // Format it back into a string leading 0
        return String.format("T%03d",nextIdNum);
    }

    




    public ArrayList<StockTransfer> readStockTransfer(){
        ArrayList<StockTransfer> transfers = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader("stockTransfer.txt"))){
            String line;
            while((line = reader.readLine())!= null){

                // Trim the line to remove any leading or trailing spaces
                line = line.trim();

                // Skip empty lines
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|");


                String transferId = parts[0];
                String warehouseId = parts[1];
                int day = Integer.parseInt(parts[2]);
                int month = Integer.parseInt(parts[3]);
                int year = Integer.parseInt(parts[4]);

                // Convert day, month, and year to a LocalDate object
                LocalDate transferDate = LocalDate.of(year, month, day);



                // Initialize an ArrayList to store products
                ArrayList<Product> products = new ArrayList<>();

                for (int i = 5; i < parts.length; i += 2) {
                    String prodId = parts[i];
                    int qty = Integer.parseInt(parts[i + 1]);

                    Product product  = new Product(prodId,qty);
                    products.add(product);


                }

                Warehouse warehouse = new Warehouse();
                warehouse.setWarehouseId(warehouseId);


                StockTransfer transfer = new StockTransfer(transferId, transferDate, products, warehouse);
                transfers.add(transfer);

            }
        }
        catch (IOException e){
            e.printStackTrace();
        }

        return transfers;
    }

    public void writeStockTransfer(ArrayList<StockTransfer> stockTransfers) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("stockTransfer.txt"))) {
            // Loop through each stock transfer in the list
            for (StockTransfer stockTransfer : stockTransfers) {
                // Write the transfer ID, warehouse ID, and transfer date
                writer.write(stockTransfer.getTransferId() + "|" +
                        stockTransfer.getWarehouse().getWarehouseId() + "|" +
                        stockTransfer.getTransferDate().getDayOfMonth() + "|" +
                        stockTransfer.getTransferDate().getMonthValue() + "|" +
                        stockTransfer.getTransferDate().getYear());

                // Loop through each product associated with the stock transfer
                for (Product product : stockTransfer.getProduct()) {
                    writer.write("|" + product.getProdID() + "|" + product.getProdQuantity());
                }

                // Move to the next line after writing all product information for a stock transfer
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void appendStockTransfer(String transferId, String warehouseId, LocalDate transferDate, ArrayList<Product> selectedProducts, ArrayList<FoodProduct> selectedFoodProducts) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("stockTransfer.txt", true))) {
            StringBuilder record = new StringBuilder();

            // Append the transfer details
            record.append(transferId).append("|")
                    .append(warehouseId).append("|")
                    .append(transferDate.getDayOfMonth()).append("|")
                    .append(transferDate.getMonthValue()).append("|")
                    .append(transferDate.getYear());

            // Append each product's details
            for(Product p : selectedProducts){
                record.append("|").append(p.getProdID()).append("|").append(p.getProdQuantity());
            }
            for(FoodProduct fp : selectedFoodProducts){
                record.append("|").append(fp.getProdID()).append("|").append(fp.getProdQuantity());
            }
            // Write the record to the file
            writer.write(record.toString());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean checkIsDigit(String input) {
        try {
            int quantity = Integer.parseInt(input);
            return quantity > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }



}

