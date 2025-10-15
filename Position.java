/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

public class Position {
    private int row;
    private int col;
    
    public Position(int row, int col){
        this.row = row;
        this.col = col;
    }
    
    public int getRow(){
        return row;
    }
    public int getCol(){
        return col;
    }
    
    //new position with given direction
    public Position change(Direction dir){
        return new Position(row + dir.getRow(), col + dir.getCol());
    }
    
    
    
    //in basic logic 2 different object will have there memory space compared, so now we are comparing objects
    @Override public boolean equals(Object o) {
        if (this == o){
            return true;
        }
        if (!(o instanceof Position)){
            return false;
        }
        Position p = (Position) o;
        return row == p.row && col == p.col;
    }
    //uses Positions as key in our hashmap creating a hashcode with a prime number 
    @Override public int hashCode(){
        return 31 * row + col;
    }
}
