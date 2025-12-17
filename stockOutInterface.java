package login;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;


public interface stockOutInterface {

    public String getTransferId();
    public void setTransferId(String transferId);
    public LocalDate getTransferDate();
    public void setTransferDate(LocalDate transferDate);
    public ArrayList<Product> getProduct();
    public void setProduct(ArrayList<Product> product);
    public Warehouse getWarehouse();
    public void setWarehouse(Warehouse warehouse);


    public void stockTransferMenu() throws IOException;
    public void createStockTransfer() throws IOException;
    public void modifyStockTransfer() throws IOException;
    public void viewStockTransfer() throws IOException;
    public void deleteStockTransfer() throws IOException;

    public void adjustProductQuantities(StockTransfer stockTransfer, Map<String, Product> productMap, Map<String, FoodProduct> foodProductMap);
    public double calSubTotal(double price, int qty);
    public ArrayList<StockTransfer> readStockTransfer();
    public void writeStockTransfer(ArrayList<StockTransfer> stockTransfers);
    public void appendStockTransfer(String transferId, String warehouseId, LocalDate transferDate, ArrayList<Product> selectedProducts, ArrayList<FoodProduct> selectedFoodProducts);
    public boolean checkIsDigit(String input);
    
    public String generateNextTransferId(String lastTransferId);

}

