/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q2;
import java.util.Scanner;


/**
 *
 * @author samue
 */
public class L8Q2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter your name: ");
        String name=sc.nextLine();
        
        System.out.println("Enter your IC / passport number: ");
        String id=sc.nextLine();
        
        System.out.println("Enter your initial deposit amount: ");
        double amount=sc.nextDouble();
        
        BankAccount acc1=new BankAccount(name,id,amount);
        System.out.printf("Initial balance: RM%.2f%n",acc1.balance);
        
        System.out.println("Enter amount of money you want to deposit: ");
        double depositAmount=sc.nextDouble();
        acc1.deposit(depositAmount);
        acc1.displayBalance();
        
        System.out.println("Enter amount of money you want to withdraw: ");
        double withdrawAmount=sc.nextDouble();
        acc1.withdraw(withdrawAmount);
        acc1.displayBalance();
        
        
        
        
        
        
        
        sc.close();
    }
    
}

class BankAccount{
    
    String name;
    String id;
    double balance;
    
    public BankAccount(String name,String id,double balance){
        this.name=name;
        this.id=id;
        this.balance=balance;
    }
    
    public void deposit(double amount){
        
        balance+=amount;
    }
    
    public void withdraw(double amount){
        
        if(amount<=balance){
            balance-=amount;
            System.out.println("Withdrawal successfully!");
        }
        
        else{
            System.out.println("You don't have sufficient balance to withdraw this amount of money!");
        }
        
    }
    
    public void displayBalance(){
        System.out.printf("Current balance: RM%.2f%n",balance);
    }
    
    
    
}
