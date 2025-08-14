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
public class testTriangle {
    
    public testTriangle(){
    }
    
    @Test
    public void testTriangle(){
        System.out.println("Calculate Perimeter1");
        Triangle triangle = new Triangle(10, 10,5,8);
        double expResult = 15.0;
        double result = triangle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testArea(){
        System.out.println("calculate Area1");
        Triangle triangle = new Triangle(10, 10, 5, 8);
        double expResult = 20.0;
        double result = triangle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    @Test
    public void testTriangle2(){
        System.out.println("Calculate Perimeter2");
        Triangle triangle = new Triangle(5, 4,8,4);
        double expResult = 12.0;
        double result = triangle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testArea2(){
        System.out.println("calculate Area2");
        Triangle triangle = new Triangle(5, 4, 8, 4);
        double expResult = 16.0;
        double result = triangle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
}
