/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
public class CheckingAccount extends Account{

    public CheckingAccount() {
    
    }
 
    public CheckingAccount(int accountNo, double amount, Date openAccountDate) {
       super(accountNo, amount, openAccountDate);
    } 

    @Override
    public String toString() {
        return "Checking Account: " + super.toString();
    }  
}
