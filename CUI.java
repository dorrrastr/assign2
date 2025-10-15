/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.Scanner;

//console user interface with the main loop for playing 
public class CUI {
    private SokobanModel model;
    private Scanner scanner = new Scanner(System.in);
    private Path levelPath;// store current level
    
    //include level path   
    public CUI (SokobanModel model, Path levelPath){
        this.model = model;
        this.levelPath = levelPath;
}
    public void run(){
        System.out.println("Sokoban game. Use WASD to move. Q to quit.");
        
        while(true){
            //shows the board after each move
            printBoard();
            System.out.println("Move WASD or Q to quit");
            System.out.println("Moves remaining: " + model.getMovesRemaining());
            if (model.OutOfMoves()) {
                System.out.println("No moves left. Game over.");
                return;
            }
            String input = scanner.nextLine().trim().toUpperCase();
            //not crashing if no input 
            if (input.isEmpty()) continue;
            if(input.equals("Q")){
                System.out.println("Quitting the game");
                return;
            }
            //if not WASD -> error but not crash
            char inp = input.charAt(0);
            if(inp != 'W' && inp != 'A' && inp != 'S' && inp != 'D'){
                System.out.println("incorrect move, use WASD");
                continue;
            }
            
            //checking if we can make a move, if yes -> checking whether its a win condition
            boolean success = model.attemptMove(inp);
            if(!success){
                if(model.OutOfMoves()){
                    System.out.println("No moves left. Game over.");
                    return;
                }
                System.out.println("move is blocked");
            }else if(model.Win()){
                printBoard();
                System.out.println("You win. congrats");
                
                //this for the highest score.
                FileManager fm = new FileManager();

                //seperate high score file per level creating
                Path scoreFile = Paths.get("levels", "level" + levelPath + "_highscore.txt");
                
                //the move remainng is the highest score.
                int currentScore = model.getMovesRemaining();
                int bestScore = fm.loadHighScore(scoreFile);

                try{
                    if(currentScore > bestScore){
                        fm.saveHighScore(scoreFile, currentScore);
                        System.out.println("Your Highest Score for this level is: " + currentScore);
                    }else{
                        System.out.println("Best score for this level is: " + bestScore);
                    }
                }catch(IOException e){
                    System.out.println("Error saving Highest Score: " + e.getMessage());
                }
                return;       
            }         
        }            
    }
    
//helper which using stringbuilder creates a printable string with all tiles and entities    
    private void printBoard(){
        int h = model.getHeight();
        int w = model.getWidth();
        for(int r = 0; r < model.getHeight(); r++){
            StringBuilder line = new StringBuilder();
            for(int c = 0; c < model.getWidth(); c++){
                Position p = new Position(r,c);
                if(p.equals(model.getPlayerPos())){
                    line.append("P");
                }else{
                    Entity e = model.getEntityAt(p);
                    if(e != null){
                        line.append(e.getType());
                    }else{
                        line.append(model.getTileAt(r,c).getType());
                    }
                }
            }
            System.out.println(line);
        }
    }
}
