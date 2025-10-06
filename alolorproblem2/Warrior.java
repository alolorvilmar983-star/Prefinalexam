/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alolorproblem2;

/**
 *
 * @author User
 */
public class Warrior extends Character{
    private int armor_strength;

    public Warrior(String name, int level, int health, Weapon weapon) {
        super(name, level, health, weapon); 
        this.armor_strength = armor_strength;
         
    }

    public int getArmor_strength() {
        return armor_strength;
    }

    public void setArmor_strength(int armor_strength) {
        this.armor_strength = armor_strength;
    }
    
   
    @Override
    public void attack() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void defend() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
