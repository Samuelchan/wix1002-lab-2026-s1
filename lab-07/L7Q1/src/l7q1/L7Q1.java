/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q1;

import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.EOFException;

/**
 *
 * @author samue
 */
public class L7Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
       
        try{
           
            ObjectOutputStream outputStream=new ObjectOutputStream(
            new FileOutputStream("coursename.dat")
            );
            
            outputStream.writeUTF("WXES1116");
            outputStream.writeUTF("Programming I");
            
            outputStream.writeUTF("WXES1115");
            outputStream.writeUTF("Data Structure");
            
            outputStream.writeUTF("WXES1110");
            outputStream.writeUTF("Operating System");
            
            outputStream.writeUTF("WXES1112");
            outputStream.writeUTF("Computing Mathematics I");
            
            
            outputStream.close();
        }
        catch(IOException e){
            System.out.println("There is something wrong with the file!");
        }
        
        System.out.println("Enter a course code:");
        String courseCode=sc.nextLine();
        String foundCourse;
        
        
         try{
             ObjectInputStream inputStream=new ObjectInputStream(
        new FileInputStream("coursename.dat")
        );
             
       
         try{
           while(true){
           String course=inputStream.readUTF();
           
           if(courseCode.equalsIgnoreCase(course)){
               foundCourse=inputStream.readUTF();
               System.out.println("Course: "+foundCourse);
               break;
           }
       }  
         }    
       
       catch(EOFException e){
               System.out.println("Course code not found.");
               }
           
             
             
            
             
             
             inputStream.close();
         }
         
         catch(FileNotFoundException e){
             System.out.println("File cannot be found!");
         }
         catch(IOException e){
             System.out.println("There is something wrong with the file!");
         }
        
        sc.close();
        
    }
    
}
