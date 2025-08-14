package co.unicauca.figures.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author brada
 */
public class testCircle {
    
    public testCircle() {
    }
    
    @Test
    public void testPerimeter(){
        System.out.println("calculate Perimeter1");
        Circle circle = new Circle(1);
        double expResult = Math.PI*2;
        double result = circle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testArea(){
        System.out.println("calculate Area1");
        Circle circle = new Circle(1);
        double expResult = 3.1415;
        double result = circle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
        @Test
    public void testPerimeter2(){
        System.out.println("calculate Perimeter2");
        Circle circle = new Circle(2.3);
        double expResult = 14.45;
        double result = circle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testArea2(){
        System.out.println("calculate Area1");
        Circle circle = new Circle(2.3);
        double expResult = 16.61;
        double result = circle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
}
