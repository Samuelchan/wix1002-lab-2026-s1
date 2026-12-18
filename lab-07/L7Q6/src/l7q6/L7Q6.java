/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q6;

import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;




/**
 *
 * @author samue
 */
public class L7Q6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String[] productIDs=new String[7];
        String[] productNames=new String[7];
        double[] productPrices=new double[7];
        
        String[] orderIDs=new String[5];
        String[] orderProductIDs=new String[5];
        int[] orderQuantities=new int[5];
        
        try{
            Scanner inputStream=new Scanner(
        new FileInputStream("product.txt")
        );
            
            Scanner orderInput=new Scanner(
            new FileInputStream("order.txt")
            );
            
            int i=0;
            
            while(inputStream.hasNextLine()){
                String line=inputStream.nextLine();
                String[] lineSplit=line.split(",");
                
               
                   productIDs[i]=lineSplit[0];
                   productNames[i]=lineSplit[1];
                   productPrices[i]=Double.parseDouble(lineSplit[2]);
                
                
                i++;
            }
            i=0;
            while(orderInput.hasNextLine()){
                String line=orderInput.nextLine();
                String[] lineSplit=line.split(",");
                
               
                   orderIDs[i]=lineSplit[0];
                   orderProductIDs[i]=lineSplit[1];
                   orderQuantities[i]=Integer.parseInt(lineSplit[2]);
                
                
                i++;
            }
            
            System.out.println("-----Product Information-----");
            
            for(int j=0;j<productIDs.length;j++){
                System.out.println("Product ID: "+productIDs[j]);
                System.out.println("Product Name: "+productNames[j]);
                System.out.println("Product Price: "+productPrices[j]);
                System.out.println();
        }
            
            System.out.println("-----Order Information-----");
            
            for(int k=0;k<orderIDs.length;k++){
                System.out.println("Order ID: "+orderIDs[k]);
                System.out.println("Product ID: "+orderProductIDs[k]);
                System.out.println("Order Quantity: "+orderQuantities[k]);
                System.out.println();
            }
            
            System.out.println("-----Merged Order Information-----");
            for(int a=0;a<orderProductIDs.length;a++){
                
                for(int b=0;b<productIDs.length;b++){
                    
                    if(orderProductIDs[a].equals(productIDs[b])){
                        
                        double totalPrice=orderQuantities[a]*productPrices[b];
                        
                        System.out.println("Order ID: "+orderIDs[a]);
                        System.out.println("Product ID: "+productIDs[b]);
                        System.out.println("Product Name: "+productNames[b]);
                        System.out.println("Order Quantity: "+orderQuantities[a]);
                        System.out.printf("Price per unit: RM%.2f%n",productPrices[b]);
                         System.out.printf("Total Price: RM%.2f%n",totalPrice);
                        
                        
                        System.out.println();
                    }
                    
                }
            }
            
            
            
            
            inputStream.close();
            orderInput.close();
        }
        
       
        catch(FileNotFoundException e){
            System.out.println("File cannot be found!");
        }
        
        
        
        
        
        
        
        
    }
    
}
