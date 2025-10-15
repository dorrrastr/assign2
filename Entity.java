/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

//abstract class for box and player(use for the future to create another entity like Monster or else)
public abstract class Entity{         
    public String getType(){
        return "Abstract Entity";
    };
    public boolean isMovable(){
        return false;
    }
}
