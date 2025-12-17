package login;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class menuFunction {
    private final User loggedInUser;
    Validation validation = new Validation();
    Scanner scanner = new Scanner(System.in);

    public menuFunction(User loggedInUser) {
        this.loggedInUser = loggedInUser;
    }

    public void viewProfile() {
        loggedInUser.viewProfile();
    }

    public void editProfile() {
        if (loggedInUser != null) {
            boolean edit = true;

            while (edit) {
                System.out.println("\n--- Edit Profile ---");
                System.out.println("1. Edit Phone Number");
                System.out.println("2. Edit Email");
                System.out.println("3. Edit Salary");
                System.out.println("4. Cancel");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // Clear buffer

                switch (choice) {
                    case 1 -> {
                        String newPhone;
                        do {
                            System.out.print("Enter new phone number (9 or 10 digits) or enter '01' to cancel: ");
                            newPhone = scanner.nextLine();
                            if (newPhone.equals("01")) {
                                System.out.println("Edit cancelled.");
                                return;
                            }
                            if (!validation.isValidPhone(newPhone)) {
                                System.out.println("Invalid phone number. Please enter a 9 or 10 digit number.");
                            }
                        } while (!validation.isValidPhone(newPhone));
                        loggedInUser.setPhone(newPhone);  // Update phone
                        System.out.println("Phone number updated.");
                    }
                    case 2 -> {
                        String newEmail;
                        do {
                            System.out.print("Enter new email or enter '01' to cancel: ");
                            newEmail = scanner.nextLine();
                            if (newEmail.equals("01")) {
                                System.out.println("Edit cancelled.");
                                return;
                            }
                            if (!validation.isValidEmail(newEmail)) {
                                System.out.println("Invalid email format. Please enter a valid email address.");
                            }
                        } while (!validation.isValidEmail(newEmail));
                        loggedInUser.setEmail(newEmail);  // Update email
                        System.out.println("Email updated.");
                    }
                    case 3 -> {
                        String newSalary;
                        do {
                            System.out.print("Enter new salary or enter '01' to cancel: ");
                            newSalary = scanner.nextLine();
                            if (newSalary.equals("01")) {
                                System.out.println("Edit cancelled.");
                                return;
                            }
                            if (!validation.isValidSalary(newSalary)) {
                                System.out.println("Invalid salary. Please enter a valid number.");
                            }
                        } while (!validation.isValidSalary(newSalary));
                        loggedInUser.setSalary(newSalary);  // Update salary
                        System.out.println("Salary updated.");
                    }
                    case 4 -> {
                        System.out.println("Edit cancelled.");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }

                // Update user info in the file after editing
                updateUserFile(loggedInUser);

                System.out.print("Do you want to change anything else? (yes/no): ");
                String response = scanner.nextLine();
                if (!response.equalsIgnoreCase("yes")) {
                    edit = false;
                }
            }

            System.out.println("\nPress Enter to return to the menu...");
            scanner.nextLine();
        } else {
            System.out.println("No user is currently logged in.");
        }
    }
    

    // Add new user (Manager specific)
    public void addUser() {
        System.out.println("\n--- Add New User ---");

        String username;
        do {
            System.out.print("Enter username (no spaces allowed): ");
            username = scanner.nextLine();
        } while (username.contains(" ") || validation.usernameExists(username));

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String role;
        do {
            System.out.print("Enter role (M for manager / A for admin): ");
            role = scanner.nextLine().toUpperCase();
        } while (!role.equals("M") && !role.equals("A"));

        role = role.equals("M") ? "manager" : "admin";

        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();

        String phone;
        do {
            System.out.print("Enter phone number (9 or 10 digits): ");
            phone = scanner.nextLine();
        } while (!validation.isValidPhone(phone) || validation.phoneExists(phone));

        String email;
        do {
            System.out.print("Enter email: ");
            email = scanner.nextLine();
        } while (!validation.isValidEmail(email) || validation.emailExists(email));

        String salary;
        do {
            System.out.print("Enter salary: ");
            salary = scanner.nextLine();
        } while (!validation.isValidSalary(salary));

        String userID = validation.generateUserID(role);
        try (FileWriter writer = new FileWriter("user.txt", true)) {
            writer.write(username + "|" + password + "|" + role + "|" + userID + "|" + fullName + "|" + phone + "|" + email + "|" + salary + "\n");
            System.out.println("New user added successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while adding the user: " + e.getMessage());
        }
    }

    // Update user
    public void updateUser() {
        System.out.println("\n--- Update User ---");
        System.out.print("Enter the User ID of the user you want to update: ");
        String userID = scanner.nextLine().trim();

        User userInfo = validation.getUserInfoByID(userID);
        if (userInfo == null) {
            System.out.println("User not found. Returning to the menu.");
            return;
        }

        System.out.println("User found: " + userInfo.getFullName());
        System.out.println("What would you like to update?");
        System.out.println("1. Phone");
        System.out.println("2. Email");
        System.out.println("3. Salary");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        switch (choice) {
            case 1 -> {
                String newPhone;
                do {
                    System.out.print("Enter new phone (9-10 digits): ");
                    newPhone = scanner.nextLine();
                } while (!validation.isValidPhone(newPhone));
                userInfo.setPhone(newPhone);  // Update phone
                System.out.println("Phone number updated.");
            }
            case 2 -> {
                String newEmail;
                do {
                    System.out.print("Enter new email: ");
                    newEmail = scanner.nextLine();
                } while (!validation.isValidEmail(newEmail));
                userInfo.setEmail(newEmail);  // Update email
                System.out.println("Email updated.");
            }
            case 3 -> {
                String newSalary;
                do {
                    System.out.print("Enter new salary: ");
                    newSalary = scanner.nextLine();
                } while (!validation.isValidSalary(newSalary));
                userInfo.setSalary(newSalary);  // Update salary
                System.out.println("Salary updated.");
            }
            default -> System.out.println("Invalid choice.");
        }

        updateUserFile(userInfo);
    }

    // Delete user
    public void deleteUser() {
        System.out.println("\n--- Delete User ---");
        System.out.print("Enter the User ID of the user you want to delete: ");
        String userID = scanner.nextLine().trim();

        if (!validation.userIDExists(userID)) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Are you sure you want to delete this user? (yes/no): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("yes")) {
            deleteUserFile(userID);
            System.out.println("User with User ID " + userID + " has been deleted.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    // Update user info in the file
    private void updateUserFile(User updatedUser) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            StringBuilder fileContent = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                String[] userInfo = line.split("\\|");

                if (userInfo[3].equals(updatedUser.getId())) { // Matching by User ID
                    String updatedLine = String.join("|",
                            updatedUser.getId(),
                            updatedUser.getPassword(),
                            updatedUser.getRole(),
                            updatedUser.getId(),
                            updatedUser.getFullName(),
                            updatedUser.getPhone(),
                            updatedUser.getEmail(),
                            updatedUser.getSalary());
                    fileContent.append(updatedLine).append("\n");
                } else {
                    fileContent.append(line).append("\n");
                }
            }

            try (FileWriter writer = new FileWriter("user.txt", false)) {
                writer.write(fileContent.toString());
            }

        } catch (IOException e) {
            System.out.println("An error occurred while updating the user: " + e.getMessage());
        }
    }

    
    private void deleteUserFile(String userID) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            StringBuilder fileContent = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                String[] userInfo = line.split("\\|");

                if (!userInfo[3].equalsIgnoreCase(userID)) { // Do not append the line if the userID matches
                    fileContent.append(line).append("\n");
                }
            }

            try (FileWriter writer = new FileWriter("user.txt", false)) {
                writer.write(fileContent.toString());
            }

        } catch (IOException e) {
            System.out.println("An error occurred while deleting the user: " + e.getMessage());
        }
    }
    
    public void editAdminProfile() {
         if (loggedInUser instanceof Admin) {
            editProfile();
        } else {
            System.out.println("Only Admins can edit this profile.");
        }
    }
    
    public void viewUser() {
    System.out.println("\n--- View Users ---");
    try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
        String line;
        boolean userFound = false;
        while ((line = reader.readLine()) != null) {
            String[] userInfo = line.split("\\|");
            if (userInfo.length >= 8) {
                userFound = true;
                System.out.println("\n--- User Information ---");
                System.out.println("Username: " + userInfo[0]);
                System.out.println("Role: " + userInfo[2]);
                System.out.println("User ID: " + userInfo[3]);
                System.out.println("Full Name: " + userInfo[4]);
                System.out.println("Phone: " + userInfo[5]);
                System.out.println("Email: " + userInfo[6]);
                System.out.println("Salary: " + userInfo[7]);
                System.out.println("------------------------");
            }
        }
        if (!userFound) {
            System.out.println("No users found.");
        }
    } catch (IOException e) {
        System.out.println("Error while retrieving users: " + e.getMessage());
    }
}
    
    public void searchUser() {
    System.out.println("\n--- Search User by User ID ---");
    System.out.print("Enter User ID to search: ");
    String userID = scanner.nextLine().trim();

    User userInfo = validation.getUserInfoByID(userID);
    if (userInfo != null) {
        displayUserInfo(userInfo);
    } else {
        System.out.println("User not found.");
    }
}

// Helper method to display user info
private void displayUserInfo(User userInfo) {
    System.out.println("\n--- User Information ---");
    System.out.println("Username: " + userInfo.getId());
    System.out.println("Full Name: " + userInfo.getFullName());
    System.out.println("Role: " + userInfo.getRole());
    System.out.println("Phone: " + userInfo.getPhone());
    System.out.println("Email: " + userInfo.getEmail());
    System.out.println("Salary: " + userInfo.getSalary());
}


    
    
}
    
   

  

