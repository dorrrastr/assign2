/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

import java.util.Scanner;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.IOException;

public class Controller {
    private SokobanModel model;
    private Path lvlPath;
    private Scanner scanner = new Scanner(System.in);
    
    public void run(){
        System.out.println("Please press enter to start");
        
        //pathes for 3 levels 
        Path[] choices = new Path[] {
            Paths.get("levels", "level1.lvl"),
            Paths.get("levels", "level2.lvl"),
            Paths.get("levels", "level3.lvl")
        };
        while(true){
            System.out.print("\n");
            
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Q")) {
                System.out.println("Quitting the game");
                return;
            }
            //index to choose the file, starts from 0
            int idx;
            if(input.equals("1")){
                idx = 0;
            }
            else if (input.equals("2")){
                idx = 1;
            }
            else if (input.equals("3")){
                idx = 2;
            }
            else {
                System.out.println("Please type 1, 2 or 3 to choose level(Q to quit).");
                continue;
            }
            //loads the level or throws and error if couldnt find the file
            Path selected = choices[idx];
            if (!Files.exists(selected)) {
                System.out.println("[ERROR] Level file not found: " + selected);
                continue;
            }
            if (loadLevel(selected.toString())){
                break;
            }
        }
        //creating CUI and running main game loop 
        CUI userInterface = new CUI(model, lvlPath);
        userInterface.run();
        
        System.out.println("Thanks for playing");
        
    }
    //uses loader to load the file having path to the level file, throws exception if couldnt read it or theres is not argument its need 
    private boolean loadLevel(String path){
        
        try{
            Path p = Paths.get(path);
            List<String> lines = Files.readAllLines(p);
            SokobanModel load = Loader.load(lines);
            this.model = load;
            this.lvlPath = p;
            return true;
        }catch(IOException io) {
            System.out.println("[ERROR] Could not read file: " + io.getMessage());
            return false;
        }catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
