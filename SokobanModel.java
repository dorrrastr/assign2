/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package assignment1;
import java.util.Map;

public class SokobanModel {
    private Tile[][] grid; //empty background
    private Map<Position, Entity> entities; //all entities mapped 
    
    private Player p;
    private Position playerPos; //current position
    
    public SokobanModel(Tile[][] grid, Map<Position, Entity> entities, Player p, Position playerPos){
        this.grid = grid;
        this.entities = entities;
        this.p = p;
        this.playerPos = playerPos;
        
    }
    public Position getPlayerPos(){
        return playerPos;
    }
    
    public int getWidth(){
        return grid[0].length; //2d array, we can take any row length, for eg the first one
    }
    public int getHeight(){
        return grid.length; //2d array length(amount of rows)
    }
    //getters for tiles and entities on the position specified
    public Tile getTileAt(int r, int c){
        return grid[r][c];
    }
    public Entity getEntityAt(Position p){
        return entities.get(p);
    }
    
    public int getMovesRemaining() {
        return p.getMovesRemaining();
    }
    //checking if player has moves left
    public boolean OutOfMoves() {
        return !p.isMovable();
    }
    
    public boolean attemptMove(char dir){        
        Direction direction = Direction.dir(dir); //user input
        //either input is null or player doesnt have moves -> we cannot move 
        if(direction == null){
            return false;
        }
        if(!p.isMovable()){
            return false;
        }
        //position we want our player to be on
        Position test = playerPos.change(direction);
       
        //checking if its out of bounds of the grid  
        if(test.getRow() < 0 || test.getRow() >= this.getHeight() || test.getCol() < 0 || test.getCol() >= this.getWidth()){
            return false;
        }
        //checking if its a wall(or any other blocking tile, but we dont have them in current game)
        if(grid[test.getRow()][test.getCol()].isBlocking()){
            return false;
        }
        //taking the entity from the "wanted" previously position
        Entity testEntity = entities.get(test);
        
        //if its a box -> check if the box can move the same direction as the player
        if(testEntity instanceof Box){
            Position testBox = test.change(direction);
            //out of bounds 
            if(testBox.getRow() < 0 || testBox.getRow() >= this.getHeight() || testBox.getCol() < 0 || testBox.getCol() >= this.getWidth()){
                return false;
            }
            //if there is a wall
            if(grid[testBox.getRow()][testBox.getCol()].isBlocking()){
                return false;
            }
            //if there is another entity then we cannot move
            if(entities.containsKey(testBox)){
                return false;
            }
            //removing the entity from the current position and adding it to the new one
            entities.remove(test);
            entities.put(testBox, testEntity);
            
            //boxt left the goal tile cuz of moving
            if(grid[test.getRow()][test.getCol()] instanceof Goal g1){
                g1.unfill();
            }
            //box is on the goal tile
            if(grid[testBox.getRow()][testBox.getCol()] instanceof Goal g2){
                g2.fill();
            }
            //changing player position and stats 
            playerPos = test;
            p.substractMovesRemaining(1);
            
            return true;
            
        }
        //if there was no entity -> player can move
        if(testEntity == null){
            playerPos = test;
            p.substractMovesRemaining(1);
            return true;
        }
        
        return false;

    }
    //winning condition is all goals are filled, therefore checking if tile is a goal whether it is filled 
    public boolean Win(){
        for(int row = 0; row < grid.length; row++){
            for(int col = 0; col < grid[0].length; col++){
                if(grid[row][col] instanceof Goal g){
                    if(!g.isFilled()){
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
}