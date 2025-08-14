/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.unicauca.figures.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author Lyz
 */
public class testSquare {
    
    public testSquare(){
    }
    
    @Test
    public void testPerimeter(){
        System.out.println("Calcalate Perimeter1");
        Square square = new Square(5);
        double expResult = 20.0;
        double result = square.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testArea(){
        System.out.println("calculate Area1");
        Square square = new Square(5);
        double expResult = 25.0;
        double result = square.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
     @Test
    public void testPerimeter2(){
        System.out.println("Calcalate Perimeter2");
        Square square = new Square(8);
        double expResult = 32.0;
        double result = square.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testArea2(){
        System.out.println("calculate Area2");
        Square square = new Square(8);
        double expResult = 64.0;
        double result = square.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
}
