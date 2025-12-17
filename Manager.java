/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */package login;

/**
 *
 * @author Ng Kai Jet
 */
public class Manager extends User {

    public Manager(String userId, String password, String role, String fullName, String phone, String email, String salary) {
        super(userId, password, role, fullName, phone, email, salary);
    }

    @Override
    public void viewProfile() {
        System.out.println("\n--- Manager Profile ---");
        super.viewProfile();
    }

  
}
