
package login;


import java.io.*;
import java.util.*;



public class Warehouse {
    //class variable
    private String warehouseId;
    private String warehouseTel;
    private String warehouseEmail;
    private String warehouseLocation;

    //constructor
    public Warehouse(){}
    public Warehouse (String id, String tel, String email, String location){
        warehouseId = id;
        warehouseEmail = email;
        warehouseTel = tel;
        warehouseLocation = location;
    }

    //declare scanner here
    Scanner wh = new Scanner(System.in);

    //getter setter
    public String getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getWarehouseTel() {
        return warehouseTel;
    }

    public void setWarehouseTel(String warehouseTel) {
        this.warehouseTel = warehouseTel;
    }

    public String getWarehouseEmail() {
        return warehouseEmail;
    }

    public void setWarehouseEmail(String warehouseEmail) {
        this.warehouseEmail = warehouseEmail;
    }

    public String getWarehouseLocation() {
        return warehouseLocation;
    }

    public void setWarehouseLocation(String warehouseLocation) {
        this.warehouseLocation = warehouseLocation;
    }

    //warehouse module's menu
    public void warehouseMenu() throws IOException {

        int choice;

        while(true){
            System.out.printf("%-20s %-20s %-20s\n", "====================", "Warehouse Module", "====================");
            System.out.println("1. Add warehouse records");
            System.out.println("2. Modify warehouse details");
            System.out.println("3. View warehouse details");
            System.out.println("4. Delete warehouse records");
            System.out.println("5. Exit warehouse module");
            System.out.printf("%-60s : ", "Please enter your choice");
            choice = wh.nextInt();
            wh.nextLine();// rewind standard input

            if(choice == 1){
                getWarehouseDetails();
            }
            else if(choice == 2){
                updateWarehouseDetails();
            }
            else if(choice == 3){
                viewWarehouseDetails();
            }
            else if(choice == 4){
                deleteWarehouseDetails();
            }
            else if(choice == 5){
                break;
            }
            else{
                System.out.println("Invalid Choice!");
            }

        }




    }


    public void getWarehouseDetails() throws IOException {

        System.out.printf("%-20s %-20s %-20s\n\n", "====================", "Add Warehouse record", "====================");


        while(true){
            System.out.printf("%-60s : ", "Enter warehouse ID (XXX to stop)");
            String warehouseId = wh.nextLine().toUpperCase();
            if(warehouseId.equals("XXX") ){
                break;//exit loop while enter XXX
            }
            //validation
            while(!isValidWarehouseId(warehouseId)){
                warehouseId = wh.nextLine().toUpperCase();
            }




            System.out.printf("%-60s : ","Enter warehouse phone number (e.g 012-3456789)");
            String warehouseTel = wh.nextLine();
            //validation
            while(!isValidPhoneNumber(warehouseTel)){
                System.out.printf("%-60s : ", "!!Invalid phone number!! Please enter again (e.g 012-3456789)");
                warehouseTel = wh.nextLine();
            }

            System.out.printf("%-60s : ","Enter warehouse Email (e.g. example@gmail.com)");
            String warehouseEmail = wh.nextLine();
            //validation
            while (!isValidEmail(warehouseEmail)) {
                System.out.printf("%-60s : " ,"!! Invalid Email !! Please Enter again (e.g. abc@gmail.com)");
                warehouseEmail = wh.nextLine();
            }

            System.out.printf("%-60s : ", "Enter warehouse location");
            String warehouseLocation = wh.nextLine();


            System.out.printf("%-60s : ","Confirm Add this record ? (Y = yes)");
            String add = wh.nextLine().toUpperCase();


            if(add.equals("Y") || add.equals("YES")){

                appendWarehouse(warehouseId,warehouseTel,warehouseEmail,warehouseLocation);// add records
            }
        }





    }
    public void updateWarehouseDetails() throws IOException {
        ArrayList<Warehouse> warehouses = readWarehouse();

        String sure;

        System.out.printf("%-20s %-20s %-20s\n", "====================", "Modify warehouse details", "====================");
        while(true) {
            boolean found = false;
            System.out.printf("%-60s : ", "Please enter warehouse Id to modify (XXX to exit)");
            String id = wh.nextLine().toUpperCase();

            if(id.equals("XXX")){
                break; // exit loop while enter XXX
            }


            for (Warehouse warehouse : warehouses) {
                if (warehouse.warehouseId.equals(id)) {
                    found = true;
                    //show warehouse info before edit
                    System.out.println("===============================================================");
                    System.out.printf("|%-30s|%-30s|\n", "Warehouse Id", warehouse.getWarehouseId());
                    System.out.printf("|%-30s|%-30s|\n", "Warehouse Phone number", warehouse.getWarehouseTel());
                    System.out.printf("|%-30s|%-30s|\n", "Warehouse Email", warehouse.getWarehouseEmail());
                    System.out.printf("|%-30s|%-30s|\n", "Warehouse Location", warehouse.getWarehouseLocation());
                    System.out.println("===============================================================\n");

                    System.out.printf("%-60s : ", "Enter new warehouse phone number (e.g 012-3456789)");
                    String warehouseTel = wh.nextLine();
                    //validation
                    while(!isValidPhoneNumber(warehouseTel)){
                        System.out.printf("%-60s : ", "!!Invalid phone number!! Please enter again (e.g 012-3456789)");
                        warehouseTel = wh.nextLine();
                    }

                    System.out.printf("%-60s : ", "Enter new warehouse Email (e.g. example@gmail.com)");
                    String warehouseEmail = wh.nextLine();
                    //validation
                    while (!isValidEmail(warehouseEmail)) {
                        System.out.printf("%-60s : " ,"!! Invalid Email !! Please Enter again (e.g. abc@gmail.com)");
                        warehouseEmail = wh.nextLine();
                    }

                    System.out.printf("%-60s : ", "Enter new warehouse location");
                    String warehouseLocation = wh.nextLine();

                    System.out.printf("%-60s : ", "Sure to modify? (Y = yes)");
                    sure = wh.nextLine().toUpperCase();

                    if (sure.equals("Y") || sure.equals("YES")) {
                        //assign temporary variable to array list
                        warehouse.setWarehouseTel(warehouseTel);
                        warehouse.setWarehouseEmail(warehouseEmail);
                        warehouse.setWarehouseLocation(warehouseLocation);

                    }
                    else{
                        System.out.println("Modification cancelled.");
                    }
                    break;
                }
            }
            if (!found) {
                System.out.println("Warehouse not found!");
            }

        }


        writeWarehouse(warehouses);
    }
    public void viewWarehouseDetails() throws IOException {
        ArrayList<Warehouse> warehouses = readWarehouse();
        System.out.printf("%-40s %-20s %-40s\n","========================================","View Warehouse Details","========================================");
        System.out.printf("%-25s | %-25s | %-25s | %-25s\n","Warehouse Id","Warehouse phone number", "Warehouse Email","Warehouse Location");
        System.out.printf("%-25s   %-25s   %-25s   %-25s\n","-------------------------","-------------------------","-------------------------","-------------------------");
        for(Warehouse warehouse:warehouses){
            System.out.printf("%-25s | %-25s | %-25s | %-25s\n",warehouse.getWarehouseId(),warehouse.getWarehouseTel(), warehouse.getWarehouseEmail(),warehouse.getWarehouseLocation());

        }
        for(int i = 0; i < 109; i++){
            System.out.print("=");
        }
        System.out.println("\n");


    }
    public void deleteWarehouseDetails() throws IOException {
        ArrayList<Warehouse> warehouses = readWarehouse();
        String delete;

        System.out.printf("%-20s %-20s %-20s\n", "====================", "Delete Warehouse records", "====================");
        while(true) {
            boolean found = false;
            System.out.printf("%-60s : ", "Enter Warehouse Id to delete (XXX to exit)");
            String id = wh.nextLine().toUpperCase();
            if(id.equals("XXX")){
                break;
            }
            // use iterator to safely remove elements while iterating
            Iterator<Warehouse> iterator = warehouses.iterator();
            while(iterator.hasNext()) {
                Warehouse warehouse = iterator.next();


                    if (warehouse.getWarehouseId().equals(id)) {
                        found = true;
                        System.out.println("===============================================================");
                        System.out.printf("|%-30s|%-30s|\n", "Warehouse Id", warehouse.getWarehouseId());
                        System.out.printf("|%-30s|%-30s|\n", "Warehouse Phone number", warehouse.getWarehouseTel());
                        System.out.printf("|%-30s|%-30s|\n", "Warehouse Email", warehouse.getWarehouseEmail());
                        System.out.printf("|%-30s|%-30s|\n", "Warehouse Location", warehouse.getWarehouseLocation());
                        System.out.println("===============================================================\n");

                        System.out.printf("%-60s : ", "Do you want to delete it? (Y = yes)");
                        delete = wh.nextLine().toUpperCase();
                        if (delete.equals("Y") || delete.equals("YES")) {
                            iterator.remove(); // remove records
                            System.out.println("Warehouse record deleted successfully.");
                        }
                        else{
                            System.out.println("Deletion cancelled.");
                        }
                        break;
                    }

            }
            if(!found){
                System.out.println("Warehouse not found!");
            }

        }
        //write the updated list back to the file
        writeWarehouse(warehouses);
    }
    // text files
    public void writeWarehouse(ArrayList<Warehouse> warehouses) throws IOException {
        try (BufferedWriter warehouseWriter = new BufferedWriter(new FileWriter("warehouse.txt"))){

            for(Warehouse warehouse:warehouses){
                warehouseWriter.write(warehouse.getWarehouseId() + "|" +
                        warehouse.getWarehouseTel() + "|" +
                        warehouse.getWarehouseEmail() + "|" +
                        warehouse.getWarehouseLocation() + "\n");
            }

            warehouseWriter.close();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void appendWarehouse(String warehouseId, String warehouseTel, String warehouseEmail, String warehouseLocation)throws IOException{
        try{
            BufferedWriter warehouseWriter = new BufferedWriter(new FileWriter("warehouse.txt",true));
            warehouseWriter.append(warehouseId + "|" + warehouseTel + "|" + warehouseEmail + "|" + warehouseLocation + "\n");


            warehouseWriter.close();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public ArrayList<Warehouse> readWarehouse()throws IOException{
        ArrayList <Warehouse> warehouses = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader("warehouse.txt"))){
            String line;
            while((line = reader.readLine())!=null){
                String[] parts = line.split("\\|");
                if(parts.length == 4){
                    String id = parts[0];
                    String tel = parts[1];
                    String email = parts[2];
                    String location = parts[3];

                    Warehouse warehouse = new Warehouse(id,tel,email,location);
                    warehouses.add(warehouse);

                }
            }
            reader.close();
        }
        catch (IOException e){
            e.printStackTrace();
        }


        return warehouses;
    }

    //validation
    public boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }
    public boolean isValidPhoneNumber(String phoneNumber) {
        String phoneRegex = "[0-9]{3}-[0-9]{7}";
        return phoneNumber.matches(phoneRegex);
    }
    public boolean isValidWarehouseId(String id) throws IOException {
        if(id.charAt(0) != 'W'){
            System.out.printf("%-60s : ","!Invalid input! the first character must be W, please enter again");
            return false;
        }

        ArrayList<Warehouse> warehouses = readWarehouse();


        for(Warehouse warehouse: warehouses){

            if(warehouse.getWarehouseId().equals(id)){
                System.out.printf("%-60s : ","!Invalid input! warehouse Id cannot repeat, please enter again");
                return false;
            }
        }
        return true;

    }
    
     public void displayWarehouseDetails(Warehouse warehouse){
        System.out.printf("%-60s: %-20s\n", "Warehouse ID", warehouse.getWarehouseId());
        System.out.printf("%-60s: %-20s\n", "Warehouse Tel", warehouse.getWarehouseTel());
        System.out.printf("%-60s: %-20s\n", "Warehouse Email", warehouse.getWarehouseEmail());
        System.out.printf("%-60s: %-20s\n\n", "Warehouse Location", warehouse.getWarehouseLocation());
    }



}
