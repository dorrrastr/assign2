/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

//blocking tile with sign W on the board
public class Wall extends Tile{
    @Override
    public String getType(){
        return "W";
    };
    @Override
    public boolean isBlocking(){
        return true;
    }
}
