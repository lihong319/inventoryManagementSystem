package login;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Login {
    private User loggedInUser;
    Scanner scanner = new Scanner(System.in);
     Warehouse warehouse = new Warehouse();
    StockTransfer stock = new StockTransfer();
    PurchaseOrder order = new PurchaseOrder();
    Supplier sup = new Supplier();
  

    public static void main(String[] args) throws IOException {
        Login loginApp = new Login();
        loginApp.menu();
    }

    public void menu() throws IOException {
        while (true) {
            System.out.println("\nLogin Page");
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            String inputMenu = scanner.nextLine();
    
try {
     int choice = Integer.parseInt(inputMenu);
            switch (choice) {
                case 1 -> login();
                case 2 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice.");
            }
        }catch (NumberFormatException e) {
                // If the input is not a valid integer, print an error message
                System.out.println("Invalid input! Please enter a numeric value.");
            }
        } 
    }

    public void login() throws IOException {
        System.out.print("Enter username: ");
        String userName = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        loggedInUser = validateLogin("user.txt", userName, password);
        if (loggedInUser != null) {
            System.out.println("Welcome, " + loggedInUser.getFullName());
            menuFunction menu = new menuFunction(loggedInUser);

            if (loggedInUser instanceof Admin) {
                adminMenu(menu);
            } else if (loggedInUser instanceof Manager) {
                managerMenu(menu);
            }
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    private static User validateLogin(String filePath, String userName, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userInfo = line.split("\\|");
                if (userInfo[0].equals(userName) && userInfo[1].equals(password)) {
                    if (userInfo[2].equalsIgnoreCase("admin")) {
                        User adminLogin = new Admin(userInfo[0], userInfo[1], userInfo[2], userInfo[4], userInfo[5], userInfo[6], userInfo[7]);
                        return adminLogin;
                    } else if (userInfo[2].equalsIgnoreCase("manager")) {
                        User managerLogin = new Manager(userInfo[0], userInfo[1], userInfo[2], userInfo[4], userInfo[5], userInfo[6], userInfo[7]);
                        return managerLogin;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
        return null;
    }

    public void adminMenu(menuFunction menu) throws IOException {
        boolean exit = false;
        while (!exit) {
            System.out.println("\nAdmin Menu");
            System.out.println("1. View Profile");
            System.out.println("2. Edit Profile");
            System.out.println("3. Manage Product");
            System.out.println("4. Manage Warehouse");
            System.out.println("5. Manage Stock Transfer");
            System.out.println("6. Manage Supplier");
            System.out.println("7. Manage Purchase Order");
            System.out.println("8. Logout");
            System.out.print("Enter your choice: ");
            String inputMenu = scanner.nextLine();
    
try {
     int choice = Integer.parseInt(inputMenu);
            switch (choice) {
                case 1 -> menu.viewProfile();
                case 2 -> menu.editAdminProfile();  
                case 3 -> manageProduct();
                case 4 -> manageWarehouse();
                case 5 -> manageStockTransfer();
                case 6 -> manageSupplier();
                case 7 -> managePurchaseOrder();
                case 8 -> {
                    System.out.println("Logging out...");
                    exit = true;
                }
                default -> System.out.println("Invalid choice.");
            }
        }catch (NumberFormatException e) {
                // If the input is not a valid integer, print an error message
                System.out.println("Invalid input! Please enter a numeric value.");
            }
        } 
    }

    public void managerMenu(menuFunction menu) throws IOException {
        boolean exit = false;
        while (!exit) {
            System.out.println("\nManager Menu");
            System.out.println("1. Manage User");
            System.out.println("2. Manage Product");
            System.out.println("3. Manage Warehouse");
            System.out.println("4. Manage Stock Transfer");
            System.out.println("5. Manage Supplier");
            System.out.println("6. Manage Purchase Order");
            System.out.println("7. Logout");
            System.out.print("Enter your choice: ");
             String inputMenu = scanner.nextLine();
    
try {
     int choice = Integer.parseInt(inputMenu);
     switch (choice) {
                case 1 -> manageUser(menu);  
                case 2 -> manageProduct();
                case 3 -> manageWarehouse();
                case 4 -> manageStockTransfer();
                case 5 -> manageSupplier();
                case 6 -> managePurchaseOrder();
                case 7 -> {
                    System.out.println("Logging out...");
                    exit = true;
                }
                default -> System.out.println("Invalid choice.");
            }
        }catch (NumberFormatException e) {
                // If the input is not a valid integer, print an error message
                System.out.println("Invalid input! Please enter a numeric value.");
            }
    }
    }
    
    public void manageUser(menuFunction menu) {
       if (loggedInUser instanceof Manager) {
            System.out.println("\n--- Manage User Menu ---");
             System.out.println("1. View Profile");
            System.out.println("2. Edit Profile");
            System.out.println("3. Add User");
            System.out.println("4. Update User Info");
            System.out.println("5. Delete User");
            System.out.println("6. View User Info");
            System.out.println("7. Search User");
            System.out.println("8. Return to Manager Menu");
            System.out.print("Enter your choice: ");
            
              String inputMenu = scanner.nextLine();
    
try {
     int choice = Integer.parseInt(inputMenu);
    switch (choice) {
               case 1 -> menu.viewProfile();
                case 2 -> menu.editProfile();
                case 3 -> menu.addUser();
                case 4 -> menu.updateUser();
                case 5 -> menu.deleteUser();
                case 6 -> menu.viewUser();
                case 7 -> menu.searchUser();
                case 8 -> {
                    System.out.println("Returning to Manager Menu...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }catch (NumberFormatException e) {
                // If the input is not a valid integer, print an error message
                System.out.println("Invalid input! Please enter a numeric value.");
            }
        }
    }
    public void manageProduct() {
        ProductDriverProgram.productDriverMenu();
    }

    public void manageWarehouse() throws IOException {
        warehouse.warehouseMenu();
    }

    public void manageStockTransfer() throws IOException {
        stock.stockTransferMenu();
    }

    public void manageSupplier() {
        sup.menuSupplier();
    }

    public void managePurchaseOrder() {
        order.menuPurchaseOrder();
    }
}
