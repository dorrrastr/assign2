/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

//our goal  tiles, unfilled by default, sign O if filled - X otherwise
//methods to fill and unfill for the future implementation
public class Goal extends Tile{    
    private boolean filled = false;
    
    public void fill(){
        this.filled = true;
    }
    public void unfill(){
        this.filled = false;
    }
    public boolean isFilled(){
        return filled;
    }
    @Override
    public String getType(){
        if(filled){
            return "O";
        }
        return "X";
    };
}
