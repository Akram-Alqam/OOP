/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public abstract class Account {
    private int accountNo;
    private double amount;
     private Date openAccountDate;
     

    public Account() {
    
    }

    public Account(int accountNo, double amount, Date openAccountDate) {
        this.accountNo = accountNo;
        this.amount = amount;
        this.openAccountDate = openAccountDate;
    }
    
    public int getAccountNo(){
        return accountNo;
    }
    
    public void setAccountNo(int accountNo){
        this.accountNo = accountNo > 0 ? accountNo : 1;
    }
   
    public double getAmount(){
        return amount;
    }
    
    public void setAmount(double amount){
        this.amount = amount > 0 ? amount : 1;
    }
    
    
    public Date getopenAccountDate(){
        return openAccountDate;
    }
    
    public void setopenAccountDate(Date openAccountDate){
        this.openAccountDate = openAccountDate;
    }
    
    
    private double balance;
    public void deposit(double amount){
        if (amount > 0){
            balance += amount;
            System.out.println("Deposit Successful"  + balance);
        } else{
            System.out.println("Invalid amount!");
        }
    }
    
    public void withdraw(double amount){
        if (amount <= 0){
            System.out.println("Invalid amount!");
        } else if (amount > balance){
            System.out.println("Insufficient funds!" + balance);
        } else{
            balance -= amount;
            System.err.println("With Drawal successful!" + balance);
        }
    }
    
    public double getBalance(){
        return balance;
    }

    @Override
    public String toString() {
        return "Account: " + ", AccountNo" + " : " + accountNo + 
                  ", Amount" + " : " + amount + 
                 ", Open Account Date" + " : " + openAccountDate;
    }      
}
