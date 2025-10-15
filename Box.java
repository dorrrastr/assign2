/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;
//B for sign on the board

class Box extends Entity {
    @Override
    public String getType() {
        return "B";
    }
    @Override
    public boolean isMovable(){
        return true;
    }
}
