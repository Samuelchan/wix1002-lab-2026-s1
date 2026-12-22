/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q1;

import java.util.Random;

/**
 *
 * @author samue
 */
public class L8Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Number a= new Number();
        Number b= new Number(5);
        Number c= new Number(4,50);
        
        System.out.println("First number array:");
        a.displayAll();
        a.displayEven();
        a.displayPrime();
        a.displayMax();
        a.displayMin();
        a.displayAverage();
        a.displaySquare();
        
        System.out.println();
        System.out.println("Second number array:");
        b.displayAll();
        
        System.out.println();
        System.out.println("Third number array:");
        c.displayAll();
        
        
        
        
    }
    
}

class Number{
    
    Random rd=new Random();
    
    private int[] numbers;
    
    public Number(){
        this(10,100);
    }
    public Number(int size){
        this(size,100);
    }
    public Number(int size,int max){
        numbers=new int[size];
        
        for(int i=0;i<size;i++){
            numbers[i]=rd.nextInt(max+1);
        }
       
    }
    
    public void displayAll(){
        
        System.out.println("-----All numbers-----");
        
        for(int i=0;i<numbers.length;i++){
            System.out.println(numbers[i]);
        }
        
    }
    
    public void displayEven(){
        
        System.out.println("-----Even numbers-----");
        
        for(int i=0;i<numbers.length;i++){
            
            if(numbers[i]%2==0){
                System.out.println(numbers[i]);
            }
            
        }
    }
    
    public void displayPrime(){
        
        int counter=0;
        
        System.out.println("-----Prime numbers-----");
        
        for(int i=0;i<numbers.length;i++){
            
            if(numbers[i]>=2){
                
                for(int j=1;j<=numbers[i];j++){
                    
                    if(numbers[i]%j==0){
                        counter++;
                    }
         
                    
                }
                
                if(counter==2){
                        System.out.println(numbers[i]);
                    }
                
                counter=0;
                
            }
            
        }
        
    }
    
    public void displayMax(){
        
        System.out.println("-----Maximum number-----");
        
       int max=numbers[0];
       
       for(int i=1;i<numbers.length;i++){
           
           if(numbers[i]>max){
               max=numbers[i];
           }
           
       }
       
        System.out.println("Maximum number: "+max);
        
    }
    
    public void displayMin(){
        
        System.out.println("-----Minimum number-----");
        
       int min=numbers[0];
       
       for(int i=1;i<numbers.length;i++){
           
           if(numbers[i]<min){
               min=numbers[i];
           }
           
       }
       
        System.out.println("Minimum number: "+min);
        
    }
    
    public void displayAverage(){
        
        System.out.println("-----Average number-----");
        
        int sum=0;
        
        for(int i=0;i<numbers.length;i++){
            
            sum+=numbers[i];
            
        }
        
        double average=(double)sum/numbers.length;
        System.out.println("Average number: "+average);
        
        
    }
    
    public void displaySquare(){
        
        System.out.println("-----Square numbers-----");
        
        for(int i=0;i<numbers.length;i++){
            
            double squareroot=Math.sqrt(numbers[i]);
            int intsqrt=(int)squareroot;
            
            if((intsqrt*intsqrt)==numbers[i]){
                System.out.println(numbers[i]);
            }
            
            
            
        }
        
    }
    
}


