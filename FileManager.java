/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

import java.util.*;
import java.nio.file.*;
import java.io.IOException;

//file manager is responsible for the input and outpot operations in this game
// This Sokoban Game file manager deals with Reading Level Files.
// Saving and Loading Game Progress
// and Handling High Scores.

public class FileManager {
    //this reads the level file line by line and returns the map data as list of Strings.
    public List<String> readLevel(Path path) throws IOException{
        return Files.readAllLines(path);
    }
    // Find all level files in the project
    // only files ending with ".lvl" are considered.     
    public List<Path> readDir(Path dir) throws IOException{
        try(var paths = Files.list(dir)){
            return paths.filter(p -> p.toString().endsWith(".lvl")).toList();
        }
    }
 
    //save the current game state in our file.
    public void saveGame(Path path, String saveState) throws IOException{
        Files.writeString(path, saveState, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
 
    //this one Loads the saved game stater from the file.
 
    public String loadGame(Path path) throws IOException{
        return Files.readString(path);
    }
 
    //write the best move count achieved to a high score in game
 
    public void saveHighScore(Path path, int score) throws IOException{
        //this one creates directories if it doesnt exist.
        if(path.getParent() != null && !Files.exists(path.getParent())){
            Files.createDirectories(path.getParent());
        }
        if (!Files.exists(path)){
            Files.createFile(path);
        }
        Files.writeString(path, String.valueOf(score),
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
 
    // Reads the best score for each level
    // if the file doe not exist then it will return minimum value as the start

    public int loadHighScore(Path path){
        try{
            if(!Files.exists(path)){
                return Integer.MIN_VALUE;
            }
            String content = Files.readString(path).trim();
            if(content.isEmpty()){
                return Integer.MIN_VALUE;
            }
            return Integer.parseInt(content);
        }catch(IOException | NumberFormatException e){
            return Integer.MIN_VALUE;
        }
    }
}