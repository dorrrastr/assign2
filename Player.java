/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;


class Player extends Entity {
    private int movesRemaining;
    
    public Player(int movesRemaining) {
        this.movesRemaining = movesRemaining;
    }
    //P for sign on the board
    @Override
    public String getType() {
        return "P";
    }
    //is movable only if there are moves left
    @Override
    public boolean isMovable(){ 
        return movesRemaining > 0;
    }
    
    int getMovesRemaining(){
        return movesRemaining;
    }
    void substractMovesRemaining(int amount){
        movesRemaining -= amount;
    }
}
