/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q4;
import java.util.Scanner;

/**
 *
 * @author samue
 */
public class L8Q4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        
        Fraction fraction=new Fraction();
        
        fraction.input(sc);
        
        fraction.displayReducedFraction();
        
        
        
        
        sc.close();
    }
    
}

class Fraction{
    
    private int numerator;
    private int denominator;
    
    public void setNumerator(int numerator){
        this.numerator=numerator;
    }
    
    public void setDenominator(int denominator){
        this.denominator=denominator;
    }
    
    public int getNumerator(){
        return numerator;
    }
    
    public int getDenominator(){
        return denominator;
    }
    
    public void input(Scanner sc){
        
        System.out.println("Enter the numerator: ");
        setNumerator(sc.nextInt());
        
        System.out.println("Enter the denominator: ");
        setDenominator(sc.nextInt());
        
        
        
        
    }
    
    public int findGCD(){
        int gcd=1;
        
        int smaller=Math.min(getNumerator(),getDenominator());
        
        for(int i=1;i<=smaller;i++){
            
            if(numerator%i==0&&denominator%i==0){
                gcd=i;
            }
            
        }
        
        return gcd;
    }
    
    
    public void displayReducedFraction(){
        
        int gcd=findGCD();
        
        int reducedNumerator=numerator/gcd;
        int reducedDenominator=denominator/gcd;
        
        System.out.println("Reduced fraction: "+reducedNumerator+"/"+reducedDenominator);
        
        
    }
    
    
}
