/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q2;

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.io.InputStream;


/**
 *
 * @author samue
 */
public class L7Q2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
       
        
        try{
            
             URL u = new URL("http://www.fsktm.um.edu.my");
URLConnection cnn = u.openConnection();
InputStream stream = cnn.getInputStream();
Scanner in = new Scanner(stream);
            
           PrintWriter outputStream=new PrintWriter(
        new FileOutputStream("index.htm")
        ); 
           
           while(in.hasNextLine()){
               String line=in.nextLine();
               outputStream.println(line);
           }
           
           
            in.close();
           outputStream.close();
          
        }
        
        catch(IOException e){
            System.out.println("There is something wrong with the file!");
        }
        
        
    }
    
}
