/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

//enumeration class to keep WASD movements and their changes to the current position
public enum Direction {
    UP(-1,0),
    DOWN(1,0),
    LEFT(0,-1),
    RIGHT(0,1);
    
    private int row;
    private int col; 
    
    Direction(int row, int col){
        this.row = row;
        this.col = col;
    }
    
    public int getRow(){
        return row;
    }
    public int getCol(){
        return col;
    }
    //gets the input, converts to capital and then coverts to enum value
    public static Direction dir(char c){
        switch(Character.toUpperCase(c)){
            case 'W':
                return UP;
            case 'S':
                return DOWN;
            case 'A':
                return LEFT;
            case 'D':
                return RIGHT;
            default:
                return null;
        }
    }
    
    
}
