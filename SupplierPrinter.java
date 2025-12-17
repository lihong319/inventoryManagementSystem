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

public class SupplierPrinter {
    public void printSupplierDetails(Supplier supplier) {
        System.out.println("Supplier Found:");
        System.out.println("===============================");
        System.out.printf("- Supplier ID: %s\n", supplier.getSupplierID());
        System.out.printf("- Supplier Name: %s\n", supplier.getSupplierName());
        System.out.printf("- Supplier Email: %s\n", supplier.getEmail());
        System.out.printf("- Supplier Phone: %s\n", supplier.getSupplierTel());
        System.out.printf("- Supplier Address: %s\n", supplier.getStreet_address() + ',' + supplier.getCity() + ',' + supplier.getPostal_code());
        System.out.println("===============================");
    }

    public void printFunctionName(String header, String functionName) {
        System.out.println(header);
        System.out.printf("%40s%s\n", "", functionName);
        System.out.println(header);
    }

    public void printAvailableSupplier(ArrayList<Supplier> suppliers) {
        System.out.println("Available Supplier:");
        suppliers.forEach(s -> System.out.print(s.getSupplierID() + ", "));
        System.out.println();
    }
}

