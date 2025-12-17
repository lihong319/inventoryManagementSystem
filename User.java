package login;

public class User {
    protected String userId;
    protected String password;
    protected String role;
    protected String fullName;
    protected String phone;
    protected String email;
    protected String salary;

    public User(String userId, String password, String role, String fullName, String phone, String email, String salary) {
        this.userId = userId;
        this.password = password;
        this.role = role;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.salary = salary;
    }

    public String getRole() {
        return role;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getSalary() {
        return salary;
    }

    public String getId() {
        return userId;
    }

    public String getUserId() {
        return userId;
    }

    public String getPassword() {
        return password;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }
    
    
    

    public void viewProfile() {
        System.out.println("\n--- User Profile ---");
        System.out.println("Full Name: " + fullName);
        System.out.println("User ID: " + userId);
        System.out.println("Role: " + role);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Salary: " + salary);
    }

    public void editProfile() {
        
 System.out.println("Editing profile for user.");

    }
    }

