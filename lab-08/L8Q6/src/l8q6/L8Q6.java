/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q6;

/**
 *
 * @author samue
 */
public class L8Q6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        BurgerStall stall1=new BurgerStall("A");
        BurgerStall stall2=new BurgerStall("B");
        BurgerStall stall3=new BurgerStall("C");
        
        stall1.sold(100);
        stall2.sold(150);
        stall3.sold(200);
        
        stall1.displayInfo();
        stall2.displayInfo();
        stall3.displayInfo();
        
        BurgerStall.displayTotal();
        
        
        
    }
    
}

class BurgerStall{
    
    String stallID;
    int burgerSold=0;
    static int totalBurgerSold=0;
    
    BurgerStall(String stallID){
        this.stallID=stallID;
        
    }
    
    public void sold(int amount){
        
        burgerSold+=amount;
        totalBurgerSold+=amount;
        
    }
    
    public static void displayTotal(){
        System.out.println("Total Burger Sold: "+totalBurgerSold);
    }
    
    public void displayInfo(){
        System.out.println("Stall ID: "+stallID);
        System.out.println("Number of burgers sold by that particular stall: "+burgerSold);
    }
    
}
