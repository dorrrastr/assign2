/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

//abstract class for floor tiles(we are placing entities on them)
public abstract class Tile {
    public String getType(){
        return "Abstract Tile";
    };
    public boolean isBlocking(){
        return false;
    } 
}
