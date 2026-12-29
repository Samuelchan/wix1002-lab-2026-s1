/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q7;

/**
 *
 * @author samue
 */
public class L8Q7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Money money1=new Money(100.50);
        money1.displayNotesAndCoins();
        
        Money money2=new Money(50.25);
        money2.displayNotesAndCoins();
        
        System.out.println("Added amount: RM"+(money1.add(money2)).amount);
        System.out.println("Subtracted amount: RM"+(money1.subtract(money2)).amount);
        
    }
    
}

class Money{
    
    double amount;  // better not to change your instance variable anytime
    
    Money(double amount){
        this.amount=amount;
    }
    
    public double roundAmount(){
        
        double cents=amount*100;
        int remainder=(int)cents%5;
        
        if(remainder==1||remainder==2){
            cents-=remainder;
        }
        
        else if(remainder==3||remainder==4){
        cents+=(5-remainder);
    }
        
        return cents/100;
        
        
        
        
    }
    
    public void displayNotesAndCoins(){
        
        int cents=(int)Math.round(roundAmount()*100);
        
        int notes100=cents/10000;
        cents%=10000;
        
        int notes50=cents/5000;
        cents%=5000;
        
        int notes10=cents/1000;
        cents%=1000;
        
        int notes5=cents/500;
        cents%=500;
        
        int notes1=cents/100;
        cents%=100;
        
        int coins50=cents/50;
        cents%=50;
        
        int coins20=cents/20;
        cents%=20;
        
        int coins10=cents/10;
        cents%=10;
        
        int coins5=cents/5;
        cents%=5;
        
        System.out.println("Remaining cents :"+cents+" cents");
        
        System.out.printf("Original amount: RM%.2f%n",amount);
        System.out.printf("Rounded amount: RM%.2f%n",roundAmount());
        
        System.out.println("RM100 notes: "+notes100);
        System.out.println("RM50 notes: "+notes50);
        System.out.println("RM10 notes: "+notes10);
        System.out.println("RM5 notes: "+notes5);
        System.out.println("RM1 notes: "+notes1);
        
        System.out.println("50 cents coins: "+coins50);
        System.out.println("20 cents coins: "+coins20);
        System.out.println("10 cents coins: "+coins10);
        System.out.println("5 cents coins: "+coins5);
        
    }
    
    public Money add(Money m){
        
        double sum=amount;
        
        sum+=m.amount;
        
        Money addedAmount=new Money(sum);
        
        return addedAmount;
    }
    
    public Money subtract(Money m){
        
        double sum=amount;
        
        sum-=m.amount;
        
        Money subtractedAmount=new Money(sum);
        
        return subtractedAmount;
    }
    
    
}
