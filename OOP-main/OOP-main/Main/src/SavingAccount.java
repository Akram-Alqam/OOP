 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class SavingAccount extends Account{
    private int periodinMonths;

    public SavingAccount() {
    
    }

    public SavingAccount(int periodinMonths, int accountNo, double amount, Date openAccountDate) {
        super(accountNo, amount, openAccountDate);
        this.periodinMonths = periodinMonths;
    }
    
    
    public int getPeriodinMonths(){
        return periodinMonths;
    }
    
    public void setPeriodinMonths(int periodinMonths){
        this.periodinMonths = periodinMonths > 0 ? periodinMonths : 1;
    }

    @Override
    public String toString() {
        return "Saving Account: " +  super.toString();
    }
}
