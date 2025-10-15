/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

//loader for the levels which fills out grid with class objects we created before 
public class Loader {
    public static SokobanModel load(List<String> lines){
        //in level file the first line is just a number with amount of moves remaining
        //therefore we are trying to get this number
        int moves;
        String header = lines.get(0).trim();
        try{
            moves = Integer.parseInt(header);
        }catch(NumberFormatException e){
            throw new IllegalArgumentException("Cant read moves");        
        }
        
        //all other lines are containing the grid -> getting the grid
        List<String> gridContainer = lines.subList(1, lines.size());
        int row = gridContainer.size();
        int col = 0;
        
        //s.length() > cols to store the longest line from gridContainer in case of uneven grid
        for(String s : gridContainer){
            if(s.length() > col){
                col = s.length();
            }
        }
        //creating the grid and mapping the entities(including the player)
        Tile[][] grid = new Tile[row][col];
        Map<Position, Entity> entities = new HashMap<>();
        Player player = new Player(moves);
        Position playerPos = null;
        
        for(int r = 0; r < row; r++){
            String line = gridContainer.get(r);
            for(int c = 0; c < col; c++){
                char ch;
                //just get the sign of each position on the board
                if(c < line.length()){
                    ch = line.charAt(c);
                }else{
                    ch = ' ';
                }
                //creating instances 
                switch(ch){
                    case 'W':
                        grid[r][c] = new Wall();
                        break;
                        
                    case 'X':
                        grid[r][c] = new Goal();
                        break;
                    
                    //if goal is filled - there is a box above it
                    case 'O':
                        Goal g = new Goal();
                        g.fill();
                        grid[r][c] = g;
                        entities.put(new Position(r,c), new Box());
                        break;
                    
                    case 'B':
                        grid[r][c] = new Floor();
                        entities.put(new Position(r,c), new Box());
                        break;
                    
                    case 'P':
                        grid[r][c] = new Floor();
                        playerPos = new Position(r,c);
                        break;
                        
                    default:
                        grid[r][c] = new Floor();
                        break;
                }
                    
                }
            }
        
            return new SokobanModel(grid, entities, player, playerPos);
        }
    }

