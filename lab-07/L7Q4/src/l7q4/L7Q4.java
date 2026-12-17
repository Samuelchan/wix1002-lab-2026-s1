/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q4;

import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 *
 * @author samue
 */
public class L7Q4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int characters=0;
        int words=0;
        int lines=0;
        
        try{
            
            Scanner inputStream=new Scanner(
            new FileInputStream("input.txt")
            );
            
            while(inputStream.hasNextLine()){
                String line=inputStream.nextLine();
                
                characters+=line.length();
                lines++;
                
                String[] wordsArray=line.split(" ");  // split words when meet empty space
                words+=wordsArray.length;
                
                
            }
            
            System.out.println("Characters: "+characters);
            System.out.println("Words: "+words);
            System.out.println("Lines: "+lines);
            
            inputStream.close();
        }
        
        catch(FileNotFoundException e){
            System.out.println("File cannot be found!");
        }
        
        
        
        
    }
    
}
