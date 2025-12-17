package login;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Pattern;

public class Validation {

    // Check if the username exists in the user.txt file
    public boolean usernameExists(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userInfo = line.split("\\|");
                if (userInfo.length >= 1 && userInfo[0].equals(username)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error while checking username: " + e.getMessage());
        }
        return false;
    }

    // Check if the phone number exists in the user.txt file
    public boolean phoneExists(String phone) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userInfo = line.split("\\|");
                if (userInfo.length >= 6 && userInfo[5].equals(phone)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error while checking phone number: " + e.getMessage());
        }
        return false;
    }

    // Check if the email exists in the user.txt file
    public boolean emailExists(String email) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userInfo = line.split("\\|");
                if (userInfo.length >= 7 && userInfo[6].equals(email)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error while checking email: " + e.getMessage());
        }
        return false;
    }

    // Check if the user ID exists in the user.txt file
    public boolean userIDExists(String userID) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userInfo = line.split("\\|");
                if (userInfo.length >= 4 && userInfo[3].equals(userID)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error while checking user ID: " + e.getMessage());
        }
        return false;
    }

    // Retrieve user information as a User object based on user ID
   public User getUserInfoByID(String userID) {
    try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] userInfo = line.split("\\|");
            if (userInfo.length >= 8 && userInfo[3].equalsIgnoreCase(userID)) {
              
                return new User(userInfo[0], userInfo[1], userInfo[2], userInfo[4], userInfo[5], userInfo[6], userInfo[7]);
            }
        }
    } catch (IOException e) {
        System.out.println("Error while retrieving user info: " + e.getMessage());
    }
    return null;
}

    // Generate a unique user ID based on the role (manager or admin)
    public String generateUserID(String role) {
        int counter = 1;
        String prefix = role.equalsIgnoreCase("manager") ? "M" : "A";
        String userID;

        do {
            userID = prefix + String.format("%03d", counter++);
        } while (userIDExists(userID));

        return userID;
    }

    // Validate phone number (should be 9 or 10 digits)
    public boolean isValidPhone(String phone) {
        return phone.matches("\\d{9,10}");
    }

    // Validate email format using a regex pattern
    public boolean isValidEmail(String email) {
        String emailRegex = "^[\\w-\\.]+@[\\w-]+\\.[a-z]{2,3}$";
        return email.matches(emailRegex);
    }

    // Validate salary (must be numeric)
    public boolean isValidSalary(String salary) {
        return salary.matches("\\d+");
    }



    
    public boolean validateSupplierID(String str_id) {
    if (str_id.isEmpty()) {
        System.out.println("Empty Input. Please enter again!!!");
        return true;
    }

    // Check the length of the ID
    if (str_id.length() != 4) {
        System.out.println("The length of Supplier ID must be 4.");
        return true;
    }

    // Ensure the first character is 'S' or 's'
    if (str_id.charAt(0) != 'S' && str_id.charAt(0) != 's') {
        System.out.println("The first character of the Supplier ID must be (S/s). Please enter again!!!");
        return true;
    }

    // Ensure the next three characters are digits
    for (int i = 1; i < 4; i++) {
        if (!Character.isDigit(str_id.charAt(i))) {
            System.out.println("The Supplier ID must have digits after the first letter.");
            return true;
        }
    }

    return false; 
}



    public boolean validateEmail(String str_email) {
        String regex = "^[\\w.+\\-]+@gmail\\.com$";
        Pattern pattern = Pattern.compile(regex);

        if (str_email == null || str_email.isEmpty()) {
            System.out.println("Email cannot be empty.Please enter again!!!");
            return true;
        }
        if (!pattern.matcher(str_email).matches()) {
            System.out.println("Invalid email.Please enter again!!!");
            return true;
        } else {
            System.out.println("Your email is valid.");
            return false;
        }

    }

    public boolean validatePostalcode(String postalcode) {
        String postcode_regex = "\\d{5}";
        Pattern pattern = Pattern.compile(postcode_regex);

        for (char c : postalcode.toCharArray()) {
            if (Character.isAlphabetic(c)) {
                return true;
            }
            if (!Character.isDigit(c) && !Character.isAlphabetic(c) && !Character.isWhitespace(c)) {
                return true;
            }
        }

        if (postalcode.isEmpty()) {
            System.out.println("Postal Code cannot be empty.Please enter again!!!");
            return true;
        }

        if (pattern.matcher(postalcode).matches()) {
            System.out.println("Valid Postal Code.");
            return false;
        } else {
            System.out.println("Invalid Postal Code.Please enter again!!!");
            return true;
        }

    }

    public boolean validateCity(String strCity) {
        String city_regex = "^[a-zA-Z]+(?:[\\s-][a-zA-Z]+)*$";
        Pattern pattern = Pattern.compile(city_regex);

        if (strCity == null || strCity.isEmpty()) {
            System.out.println("City cannot be empty.Please enter again!!!");
            return true;
        }
        if (pattern.matcher(strCity).matches()) {
            System.out.println("Valid city.");
            return false;
        } else {
            System.out.println("Invalid city.Please enter again!!!");
            return true;
        }

    }

    public boolean validateTel(String phone_number) {
        boolean isAlphabet = false;
        boolean isSymbol = false,isWhitespace=false;

        if (phone_number.isEmpty()) {
            System.out.println("Empty Input.Please enter again!!!");
            return true;
        } else {
            if (phone_number.charAt(0) != '1') {
                System.out.println("First must start with 1.Please enter again!!!");
                return true;
            } else if (phone_number.charAt(1)  == '1') {
                if (phone_number.toCharArray().length != 9) {
                    System.out.println("The length of Phone Number must at 9.Please enter again!!!");
                    return true;
                }
            } else if (phone_number.charAt(1) == '5') {
                if (phone_number.toCharArray().length != 10) {
                    System.out.println("The length of Phone Number must at 10.Please enter again!!!");
                    return true;
                }
            } else {
                if (phone_number.toCharArray().length != 9) {
                    System.out.println("The length of Phone Number must at 9.Please enter again!!!");
                    return true;
                }
            }
        }

        for (char c : phone_number.toCharArray()) {
            if (Character.isAlphabetic(c)) {
                isAlphabet = true;
            }
            if(Character.isWhitespace(c)){
                isWhitespace=true;
            }
            if (!Character.isAlphabetic(c) && !Character.isDigit(c)&&!Character.isWhitespace(c)) {
                isSymbol = true;
            }
        }

        if (isAlphabet) {
            System.out.println("The Phone Number cannot consist of Alphabet.Please enter again!!!");
        }
        if (isSymbol) {
            System.out.println("The Phone Number cannot consist of Symbol.Please enter again!!!");
        }
        if(isWhitespace){
            System.out.println("The Phone Number cannot consist of Whitespace.Please enter again!!!");
        }

        return isAlphabet || isSymbol||isWhitespace;
    }

    public boolean validateName(String str_name) {
    if (str_name.isEmpty()) {
        System.out.println("Supplier Name cannot be empty. Please enter again!!!");
        return true; 
    }

    if (str_name.length() < 3) {
        System.out.println("The name must have at least 3 characters. Please enter again!!!");
        return true; 
    }

    for (char c : str_name.toCharArray()) {
        if (Character.isDigit(c)) {
            System.out.println("The name cannot contain digits. Please enter again!!!");
            return true; 
        }
        if (!Character.isAlphabetic(c) && !Character.isWhitespace(c)) {
            System.out.println("The name cannot contain symbols. Please enter again!!!");
            return true; 
        }
    }

    return false; 
}


public boolean validateStreetaddress(String str_address) {
    if (str_address.isEmpty()) {
        System.out.println("Empty Input. Please enter again!!!");
        return true;
    }

    for (char c : str_address.toCharArray()) {
        if (!Character.isAlphabetic(c) && !Character.isDigit(c) && !Character.isWhitespace(c)) {
            System.out.println("The Street Address cannot consist of symbols. Please enter again!!!");
            return true; 
        }
    }

    return false; 
}


public static boolean validateConfirmation(String str) {
    if (str.isEmpty()) {
        System.out.println("The input cannot be empty. Please enter again!!!");
        return true;
    }
    if (str.length() != 1 || (str.charAt(0) != 'Y' && str.charAt(0) != 'N')) {
        System.out.println("Invalid input. Please enter 'Y' or 'N'.");
        return true;
    }
    return false; 
}



    public boolean validateQty(String str_Qty) {
    if (str_Qty.isEmpty()) {
        System.out.println("Empty Input!!!");
        return true; 
    }

    try {
        int input = Integer.parseInt(str_Qty);
        // Validate that the quantity is between 1 and 1000
        if (input < 1 || input > 1000) {
            System.out.println("Your quantity must be between 1 and 1000.");
            return true;
        }
    } catch (NumberFormatException e) {
        // If the input is not a valid integer, print an error message
        System.out.println("Invalid input! Please enter a numeric value.");
        return true; 
    }

    System.out.println("Valid input."); 
    return false; 
}


   public boolean validatePurchasedOrderID(String str_id) {
    if (str_id.isEmpty()) {
        System.out.println("Empty Input!!!");
        return true; 
    }
    
    if (str_id.length() != 5) {
        System.out.println("The length of Purchased Order ID must be 5.");
        return true; 
    }

    char firstChar = str_id.charAt(0);
    if (firstChar != 'P' && firstChar != 'p') {
        System.out.println("First letter must be (P/p)!!!");
        return true; 
    }

    char secondChar = str_id.charAt(1);
    if (secondChar != 'O' && secondChar != 'o') {
        System.out.println("Second letter must be (O/o)!!!");
        return true; 
    }

    for (int i = 2; i < 5; i++) {
        if (!Character.isDigit(str_id.charAt(i))) {
            System.out.println("The last three characters must be digits!!!");
            return true; 
        }
    }

    return false; 
}


}
