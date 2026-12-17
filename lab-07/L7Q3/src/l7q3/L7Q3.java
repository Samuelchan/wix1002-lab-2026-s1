/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q3;

import java.util.Scanner;
import java.io.FileInputStream;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.IOException;


/**
 *
 * @author samue
 */
public class L7Q3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        try{
            
            Scanner inputStream=new Scanner(
            new FileInputStream("input.txt")
            );
            
            PrintWriter outputStream=new PrintWriter(
            new FileOutputStream("reverse.txt")
            );
            
            while(inputStream.hasNextLine()){
                String line=inputStream.nextLine();
                StringBuilder sb=new StringBuilder(line);
                sb.reverse();
                String reversedWord=sb.toString();
                outputStream.println(reversedWord);
            }
            
            
            inputStream.close();
            outputStream.close();
        }
        
        catch(IOException e){
            System.out.println("Something wrong with the file!");
        }

        
    }
    
}
