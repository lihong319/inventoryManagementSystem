/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ng Kai Jet
 */
package login;

public class Admin extends User {

    public Admin(String userId, String password, String role, String fullName, String phone, String email, String salary) {
        super(userId, password, role, fullName, phone, email, salary);
    }

    @Override
    public void viewProfile() {
        System.out.println("\n--- Admin Profile ---");
        super.viewProfile();
    }


   
}

