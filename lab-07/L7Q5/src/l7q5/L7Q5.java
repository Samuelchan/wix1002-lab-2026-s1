/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q5;

import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.IOException;



/**
 *
 * @author samue
 */
public class L7Q5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try{
             ObjectInputStream inputStream=new ObjectInputStream(
        new FileInputStream("person.dat")
        );
             
             int total=inputStream.readInt();
             
             String[] names=new String[total];
             int[] ages=new int[total];
             char[] genders=new char[total];
             
             for(int i=0;i<total;i++){
                 String name=inputStream.readUTF();
                 names[i]=name;
                 
                 int age=inputStream.readInt();
                 ages[i]=age;
                
                 char gender=inputStream.readChar();
                 genders[i]=gender;
             }
             
       
             
             for(int i=0;i<total-1;i++){
                 
                 for(int j=0;j<total-1-i;j++){
                     if(names[j].compareToIgnoreCase(names[j+1])>0){
                     String tempName=names[j];
                     names[j]=names[j+1];
                     names[j+1]=tempName;
                     
                     int tempAge=ages[j];
                     ages[j]=ages[j+1];
                     ages[j+1]=tempAge;
                     
                     char tempGender=genders[j];
                     genders[j]=genders[j+1];
                     genders[j+1]=tempGender;
                 }
                 
                 
                 }
                 
                 
             }
             
              for(int i=0;i<total;i++){
                 System.out.println("Name: "+names[i]);
                 System.out.println("Age: "+ages[i]);
                 System.out.println("Gender: "+genders[i]);
             }
             
             inputStream.close();
        }
       
        catch(IOException e){
            System.out.println("Something wrong with the file!");
        }
        
        
        
        
        
        
        
    }
    
}
