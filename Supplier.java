/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login;

/**
 *
 * @author Ng Kai Jet
 */
import java.io.*;
import java.util.*;
import static login.Product.writeProductFile;
import static login.Product.readProductFile;
import static login.FoodProduct.readFoodProductFile;
import static login.FoodProduct.writeFoodProductFile;
public class Supplier {
    final String emptyString = "Null";
    final String tableHeader = "+------------+---------------+----------------+-----------------------+---------------------------------------+";
    final String columns = "| Supplier ID| Supplier Name | Phone Number   | Email                 | Address                               |";
    final String header = "===============================================================================================================";
    final String[] functionName ={"View Supplier Records","Add Supplier Records","Search Supplier Records","Modify Supplier Records","Delete Supplier Records"};
    Scanner scan = new Scanner(System.in);
    private String supplierID;
    private String supplierName;
    private String supplierTel;
    private String email;
    private String street_address;
    private String city;
    private int postal_code;
    Validation v1 = new Validation();
    static ArrayList<Supplier> sup = new ArrayList<>();
    static ArrayList<Product> prod = new ArrayList<>();
    static ArrayList<FoodProduct> Fprod = new ArrayList<>();
    SupplierPrinter supplierPrinter = new SupplierPrinter();
    Supplier() {
    }

    public Supplier(String supplierID, String supplierName, String supplierTel, String email, String street_address,String city,int postal_code) {
        this.supplierID = supplierID;
        this.supplierName = supplierName;
        this.supplierTel = supplierTel;
        this.email = email;
        this.street_address=street_address;
        this.city=city;
        this.postal_code=postal_code;

    }
    
 
  public static ArrayList<Supplier> readSupplierFile() {
    //get file path
    File file = new File("Supplier.txt");

    //store suppliers
    ArrayList<Supplier> readSupplier = new ArrayList<>();

    // Read file
    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
        String dataLine;
        while ((dataLine = reader.readLine()) != null) {
            String[] tempData = dataLine.split("\\|");
            if (tempData.length == 5) {
                String[] addressData = tempData[4].split(",");
                Supplier tempSupplier = new Supplier(
                        tempData[0], // supplierID
                        tempData[1], // supplierName
                        tempData[2], // supplierTel
                        tempData[3], // email
                        addressData[0], // street_address
                        addressData[1], // city
                        Integer.parseInt(addressData[2]) // postal_code
                );
                readSupplier.add(tempSupplier);
            }
        }
    } catch (IOException e) {
        System.err.println("Error reading file: " + e.getMessage());
    }
    return readSupplier;
}

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setStreet_address(String street_address) {
        this.street_address = street_address;
    }

    public String getStreet_address() {
        return street_address;
    }

    public void setPostal_code(int postal_code) {
        this.postal_code = postal_code;
    }

    public int getPostal_code() {
        return postal_code;
    }

    public String getSupplierID() {
        return supplierID;
    }

    public void setSupplierID(String supplierID) {
        this.supplierID = supplierID;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public void setSupplierTel(String supplierTel) {
        this.supplierTel = "+60" + supplierTel;
    }

    public String getSupplierTel() {
        return supplierTel;
    }

    public void menuSupplier() {
        String inputMenu;
        while (true) {
            updateArrayList("Supplier.txt",sup);
            System.out.println("================================================");
            System.out.printf("%7s%s\n", "", "Welcome to Supplier Function");
            System.out.println("================================================");
            System.out.println("1. Add Supplier");
            System.out.println("2. View Supplier");
            System.out.println("3. Search Supplier");
            System.out.println("4. Modify Supplier");
            System.out.println("5. Delete Supplier");
            System.out.println("6. Exit");
            System.out.println("======================================");
            System.out.print("Please enter your choice: ");
            inputMenu = scan.nextLine();
            try {
                int choice1 = Integer.parseInt(inputMenu);
                switch (choice1) {
                    case 1:
                        addSupplier();
                        break;
                    case 2:
                        viewAllSupplier();
                        break;
                    case 3:
                        searchSupplier();
                        break;
                    case 4:
                        modifySupplier();
                        break;
                    case 5:
                        deleteSupplier();
                        break;
                    case 6:
                        return;
                       
                    default:
                        System.out.println("Invalid Choice");
                }
            } catch (NumberFormatException e) {
                // If the input is not a valid integer, print an error message
                System.out.println("Invalid input! Please enter a numeric value.");
            }
        }
    }

    public void searchSupplier() {
        boolean found;
        String id;
        String searchAgain;
        supplierPrinter.printFunctionName(header,functionName[2]);

        do {
            do {
                found = true;
                System.out.print("Please enter the Supplier ID to search (E.g., SXXX) or (Enter eg:-1 back to menu): ");
                id = scan.nextLine().toUpperCase();

                if(id.equals("-1")){
                    return;
                }
                for (Supplier supplier : sup) {
                    if (supplier.getSupplierID().equals(id)) {
                        System.out.println("Search Results:");
                        System.out.println(tableHeader);
                        System.out.println(columns);
                        System.out.println(tableHeader);
                        System.out.println(supplier);
                        System.out.println(tableHeader);
                        System.out.println(header);
                        System.out.println("Supplier ID found successfully.");
                        found = false;
                        break;
                    }
                }

                if (found) {
                    System.out.println("Supplier ID Not found!!!");
                    supplierPrinter.printAvailableSupplier(sup);
                }
            } while (v1.validateSupplierID(id) || found);

            do {
                System.out.print("Do you want to search again? (Y/N): ");
                searchAgain = scan.nextLine().toUpperCase();
            } while (Validation.validateConfirmation(searchAgain));

        } while (searchAgain.charAt(0) == 'Y');
    }

    @Override
    public String toString() {
        return String.format("| %-10s | %-13s | %-14s | %-21s | %-15s,%-15s,%d |",supplierID,supplierName,supplierTel,email,street_address,city,postal_code);
    }

    public void viewAllSupplier() {
        updateArrayList("Supplier.txt",sup);
        supplierPrinter.printFunctionName(header,functionName[0]);

        System.out.println(tableHeader);
        System.out.println(columns);
        System.out.println(tableHeader);

        for (Supplier supplier : sup) {
            System.out.println(supplier);
        }
        System.out.println(tableHeader);
        System.out.println(header);
    }

    public void addSupplier() {
        String name, tel, email, addAgain;
        String passSupplierID;
        String city, street_address, postal_code;
        supplierPrinter.printFunctionName(header,functionName[1]);

        do {
            passSupplierID = generateSupplierID("supplier.txt");
            System.out.printf("This is the new Supplier ID: %s\n", passSupplierID);
            do {
                System.out.print("Enter the new Supplier Name or (Enter eg:-1 back to menu): ");
                name = scan.nextLine().trim();
                if(name.equals("-1")){
                    return;
                }
            } while (v1.validateName(name));

            do {
                System.out.print("Enter the new Supplier Contact +60| or (Enter eg:-1 back to menu): ");
                tel = scan.nextLine().trim();
                if(tel.equals("-1")){
                    return;
                }
            } while (v1.validateTel(tel));

            do {
                System.out.print("Enter the new Supplier Email or (Enter eg:-1 back to menu):");
                email = scan.nextLine().trim();
                if(email.equals("-1")){
                    return;
                }
            } while (v1.validateEmail(email.toLowerCase()));

            do {
                System.out.print("Enter the new Supplier Street Address or (Enter eg:-1 back to menu):");
                street_address = scan.nextLine().trim();
                if(street_address.equals("-1")){
                    return;
                }
            } while (v1.validateStreetaddress(street_address));

            do {
                System.out.print("Enter the new Supplier city or (Enter eg:-1 back to menu):");
                city = scan.nextLine().trim();
                if(city.equals("-1")){
                    return;
                }
            } while (v1.validateCity(city));

            do {
                System.out.print("Enter the new Supplier Postal Code or (Enter eg:-1 back to menu):");
                postal_code = scan.nextLine().trim();
                if(postal_code.equals("-1")){
                    return;
                }
            } while (v1.validatePostalcode(postal_code));

            try {
                FileWriter writer = new FileWriter("supplier.txt", true);
                writer.write(String.format("%s|%s|%s|%s|%s\n", passSupplierID, name.trim(), "+60" + tel, email, street_address + "," + city + "," + postal_code));
                writer.close();
            } catch (IOException e) {
                System.out.println("File not found.");
                throw new RuntimeException(e);
            }
            System.out.println(header);
            System.out.printf("Supplier %s (%s) has been added Successfully.\n", name, passSupplierID);
            System.out.println(header);
            updateArrayList("Supplier.txt",sup);

            do {
                System.out.print("Do you want to add again? (Y/N): ");
                addAgain = scan.nextLine().toUpperCase();

            } while (Validation.validateConfirmation(addAgain));

        } while (addAgain.charAt(0) == 'Y');
    }

    public void modifySupplier() {
        String tempSupplierName, tempEmail, tempSupplierTel, tempPostal_code, tempCity, tempStreetaddress;
        String edit_supplierID;
        String edit_supplierName, isTrue_mfyName;
        String edit_supplierTel, isTrue_mfyTel;
        String edit_email, isTrue_edit_email;
        String isTrue_address, edit_street_address;
        String edit_city;
        String edit_postal_code;
        boolean isFoundSupplier;
        String isConfirm_Modify, isAgain_Modify;
        int index = 0;
        supplierPrinter.printFunctionName(header,functionName[3]);

        do {
            updateArrayList("supplier.txt",sup);

            do {
                isFoundSupplier = true;
                System.out.print("Please enter which Supplier ID to be modify or (Enter eg:-1 back to menu):");
                edit_supplierID = scan.nextLine().toUpperCase();
                if(edit_supplierID.equals("-1")){
                    return;
                }

                for (int i = 0; i < sup.size(); i++) {
                    if (sup.get(i).getSupplierID().equals(edit_supplierID)) {
                        index = i;
                        isFoundSupplier = false;
                    }
                }

                if(!isFoundSupplier){
                    supplierPrinter.printSupplierDetails(sup.get(index));
                }

                tempSupplierName = sup.get(index).getSupplierName();
                tempSupplierTel = sup.get(index).getSupplierTel();
                tempEmail = sup.get(index).getEmail();
                tempPostal_code = Integer.toString(sup.get(index).getPostal_code());
                tempCity = sup.get(index).getCity();
                tempStreetaddress = sup.get(index).getStreet_address();

                if (isFoundSupplier) {
                    System.out.println("Supplier Not Found!!!");
                    supplierPrinter.printAvailableSupplier(sup);
                }

            } while (v1.validateSupplierID(edit_supplierID)||isFoundSupplier);

            System.out.println("Supplier Found!!!");
            do {
                System.out.print("1. Do you want to modify the Supplier Name? (Y/N):");
                isTrue_mfyName = scan.nextLine().toUpperCase();

                if (isTrue_mfyName.charAt(0) == 'Y') {
                    do {
                        System.out.print("Please enter the Supplier Name to modify or (Enter eg:-1 back to menu): ");
                        edit_supplierName = scan.nextLine().trim();
                        if(edit_supplierName.equals("-1")){
                            return;
                        }
                    } while (v1.validateName(edit_supplierName));

                    System.out.println("Successful Modify the Supplier Name.");
                    tempSupplierName = edit_supplierName;
                }
            } while (Validation.validateConfirmation(isTrue_mfyName));

            System.out.println();
            do {
                System.out.print("2. Do you want to modify the Supplier Tel? (Y/N):");
                isTrue_mfyTel = scan.nextLine().toUpperCase();
                if (isTrue_mfyTel.charAt(0) == 'Y') {
                    do {
                        System.out.print("Please enter the Supplier Tel to modify (+60) or (Enter eg:-1 back to menu): ");
                        edit_supplierTel = scan.nextLine().trim();
                        if(edit_supplierTel.equals("-1")){
                            return;
                        }
                    } while (v1.validateTel(edit_supplierTel));
                    System.out.println("Successful Modify the Supplier Tel.");
                    tempSupplierTel = edit_supplierTel;
                }

            } while (Validation.validateConfirmation(isTrue_mfyTel));
            System.out.println();
            do {
                System.out.print("3. Do you want to modify the Supplier Email? (Y/N):");
                isTrue_edit_email = scan.nextLine().toUpperCase();

                if (isTrue_edit_email.charAt(0) == 'Y') {
                    do {
                        System.out.print("Please enter the Supplier Email to modify or (Enter eg:-1 back to menu): ");
                        edit_email = scan.nextLine().trim();
                        if(edit_email.equals("-1")){
                            return;
                        }
                    } while (v1.validateEmail(edit_email));

                    System.out.println("Successful Modify the Supplier Email.");
                    tempEmail = edit_email;
                }

            } while (Validation.validateConfirmation(isTrue_edit_email));
            System.out.println();
            do {
                System.out.print("4. Do you want to modify the Supplier Address? (Y/N):");
                isTrue_address = scan.nextLine().toUpperCase();

                if (isTrue_address.charAt(0) == 'Y') {
                    do {
                        System.out.print("Please enter the Street Address to modify or (Enter eg:-1 back to menu): ");
                        edit_street_address = scan.nextLine().trim();
                        if(edit_street_address.equals("-1")){
                            return;
                        }
                    } while (v1.validateStreetaddress(edit_street_address));
                    System.out.println();

                    do {
                        System.out.print("Please enter the City to modify or (Enter eg:-1 back to menu): ");
                        edit_city = scan.nextLine().trim();
                        if(edit_city.equals("-1")){
                            return;
                        }
                    } while (v1.validateCity(edit_city));

                    System.out.println();
                    do {
                        System.out.print("Please enter the Postal Code to modify or (Enter eg:-1 back to menu): ");
                        edit_postal_code = scan.nextLine().trim();
                        if(edit_postal_code.equals("-1")){
                            return;
                        }
                    } while (v1.validatePostalcode(edit_postal_code));

                    System.out.println("Successful Modify the Supplier Address.");
                    tempPostal_code = edit_postal_code;
                    tempCity = edit_city;
                    tempStreetaddress = edit_street_address;
                }
            } while (Validation.validateConfirmation(isTrue_address));
            System.out.println();
            do {
                System.out.print("Confirm Modification? (Y/N):");
                isConfirm_Modify = scan.nextLine().toUpperCase();

                if (isConfirm_Modify.charAt(0) == 'Y') {
                    Supplier supplier1 = sup.get(index);
                    supplier1.setPostal_code(Integer.parseInt(tempPostal_code));
                    supplier1.setSupplierName(tempSupplierName);
                    supplier1.setStreet_address(tempStreetaddress);
                    supplier1.setCity(tempCity);
                    supplier1.setSupplierTel(tempSupplierTel);
                    supplier1.setEmail(tempEmail);

                    writeToFile();
                    System.out.println("Modification Successfully Supplier.");
                    updateArrayList("supplier.txt",sup);
                    break;
                }

            } while (Validation.validateConfirmation(isConfirm_Modify));
            System.out.println();
            do {
                System.out.print("Do you want to Modify Again? (Y/N):");
                isAgain_Modify = scan.nextLine().toUpperCase();
                if (isAgain_Modify.charAt(0) == 'N') {
                    System.out.println("Thank you.");
                }
            } while (Validation.validateConfirmation(isAgain_Modify));

        } while (isAgain_Modify.charAt(0) == 'Y');
    }

    public void deleteSupplier() {
        String supplierID, confirm_delete, delete_again;
        boolean isFoundSupplier;
        supplierPrinter.printFunctionName(header,functionName[4]);

        do {
            do {
                isFoundSupplier = true;
                System.out.print("Please enter the Supplier ID to deleted E.g(SXXX) or (Enter eg:-1 back to menu): ");
                supplierID = scan.nextLine().toUpperCase();

                if(supplierID.equals("-1"))
                {
                    return;
                }
                for (Supplier supplier : sup) {
                    if (supplier.getSupplierID().equals(supplierID)) {
                        supplierPrinter.printSupplierDetails(supplier);
                        isFoundSupplier = false;
                        break;
                    }
                }
                if (isFoundSupplier) {
                    System.out.println("Supplier Not Founded.Please enter again!!!");
                    supplierPrinter.printAvailableSupplier(sup);
                }

            } while (v1.validateSupplierID(supplierID)||isFoundSupplier);

            do {
                System.out.print("Confirm Delete? (Y/N):");
                confirm_delete = scan.nextLine().toUpperCase();
            } while (Validation.validateConfirmation(confirm_delete));

            if (confirm_delete.charAt(0) == 'Y') {
                prod = readProductFile();
                Fprod=readFoodProductFile();

                for (Product products : prod) {
                    if (products.getProdSupplierID().equals(supplierID)) {
                        products.setProdSupplierID(emptyString);
                    }
                }
                for(FoodProduct foodProduct :Fprod){
                    if(foodProduct.getProdSupplierID().equals(supplierID)){
                        foodProduct.setProdSupplierID(emptyString);
                    }
                }

                //Write into Product File
                writeProductFile(prod);
                writeFoodProductFile(Fprod);

                Iterator<Supplier> itr = sup.iterator();
                while (itr.hasNext()) {
                    if (itr.next().getSupplierID().equals(supplierID)) {
                        itr.remove();
                    }
                }
                writeToFile();

                System.out.println(header);
                System.out.printf("Supplier with ID %s has been deleted Successfully.\n", supplierID);
                System.out.println(header);
                updateArrayList("supplier.txt",sup);
            }


            do {
                System.out.print("Do you want to delete the supplier Again? (Y/N):");
                delete_again = scan.nextLine().toUpperCase();
            } while (Validation.validateConfirmation(delete_again));

        } while (delete_again.charAt(0) == 'Y');
    }

    public static void updateArrayList(String pathName,ArrayList<Supplier>list) {
        int count_straightLine=0;
        list.clear();
        try {
            File file = new File(pathName);
            Scanner scan1 = new Scanner(file);

            while (scan1.hasNextLine()) {
                String line = scan1.nextLine().trim();

                // Split the line by "|" and check the number of attributes
                String[] attribute = line.split("\\|");
                String[] attribute1 = new String[count_straightLine+1];

                    attribute1[count_straightLine]=attribute[4];
                    String[] separate_comma=attribute1[count_straightLine].split(",");
                    list.add(new Supplier(attribute[0],attribute[1],attribute[2],attribute[3],separate_comma[0],separate_comma[1],Integer.parseInt(separate_comma[2])));

                    count_straightLine++;
            }
            scan1.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException("File not found: " + pathName, e);
        }
    }

    public String generateSupplierID(String pathName) {
        HashSet<String> supplier = new HashSet<>();
        int code;
        String newID;
        try {
            File myfile = new File(pathName);
            Scanner scanFile = new Scanner(myfile);
            while (scanFile.hasNextLine()) {
                String[] getID = scanFile.nextLine().split("\\|");
                supplier.add(getID[0]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
            throw new RuntimeException(e);
        }

        do {
            code = (int) (Math.random() * 100) + 1;
            newID = String.format("S%03d", code);
        } while (supplier.contains(String.format("S%03d", code)));

        return newID;
    }

    public void writeToFile() {
        try {
            FileWriter writer = new FileWriter("supplier.txt");
            for (Supplier supplier : sup) {
                writer.write(String.format("%s|%s|%s|%s|%s,%s,%d\n",
                        supplier.getSupplierID(), supplier.getSupplierName(),
                        supplier.getSupplierTel(), supplier.getEmail(),supplier.getStreet_address(),supplier.getCity(),supplier.getPostal_code()
                ));
            }
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

   
}
