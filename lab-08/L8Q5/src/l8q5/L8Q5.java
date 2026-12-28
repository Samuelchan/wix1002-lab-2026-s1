/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q5;

import java.util.Random;

/**
 *
 * @author samue
 */
public class L8Q5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Random rd=new Random();
        
        Game player1=new Game("Player 1");
        Game player2=new Game("Player 2");
        
        int score1=0;
        int score2=0;
        
        while(score1<100&&score2<100){
            
            int num1=player1.move(rd);
            score1+=num1;
            System.out.println("Dice result for player 1: "+num1);
            System.out.println("Player 1 score: "+score1);
            
            if(score1<100){
                int num2=player2.move(rd);
            score2+=num2;
            System.out.println("Dice result for player 2: "+num2);
            System.out.println("Player 2 score: "+score2);
            }
              
            
        }
        
        if(score1>=100){
            System.out.println("Player 1 wins!!!");
            System.out.println("Winner: "+player1.playerName);
        }
        
        else{
            System.out.println("Player 2 wins!!!");
            System.out.println("Winner: "+player2.playerName);
        }
        
        
        
        
    }
    
}

class Game{
    
    String playerName;
    
    Game(String playerName){
        this.playerName=playerName;
    }
    
    public int move(Random rd){
        
        int randNum=rd.nextInt(6-1+1)+1;
        return randNum;
        
    }
    
}
