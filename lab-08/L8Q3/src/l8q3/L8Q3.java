/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q3;
import java.util.Scanner;

/**
 *
 * @author samue
 */
public class L8Q3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
    Scanner sc=new Scanner(System.in);
    
    WeightCalculator wc=new WeightCalculator();
    wc.input(sc);
    wc.display();
    
    
    sc.close();
        
    }
    
}

class WeightCalculator{
    
    int age;
    double height;
    
    
    public void input(Scanner sc){
        System.out.println("Enter your age: ");
        age=sc.nextInt();
        
        System.out.println("Enter your height: ");
        height=sc.nextDouble();
    }
    
    public double calculateWeight(){
        double weight=(height-100+((double)age/10))*0.9;
        
        return weight;
        
        
    }
    
    public void display(){
        
        System.out.println("User's age: "+age+" years old");
        System.out.printf("User's height: %.2fcm%n",height);
        System.out.printf("Recommended weight %.2fkg%n",calculateWeight());
        
    }
    
}
