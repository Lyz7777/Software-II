package co.unicauca.figures;

import co.unicauca.figures.domain.Circle;
import co.unicauca.figures.domain.Square;
import co.unicauca.figures.domain.Triangle;
import co.unicauca.figures.domain.Figure;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author brada
 */
public class Main {

    public static void main(String[] args) {
        Figure fig1 = new Circle(1);
        Figure fig2 = new Circle(2.3);
        Figure fig3 = new Square(5);
        Figure fig4 = new Square(8);
        Figure fig5 = new Triangle(10,10,5, 8);
        Figure fig6 = new Triangle(5,4,8, 4);
        
        //Arreglo polimorfico
        List<Figure> figures = new ArrayList<>() ;
        figures.add(fig1);
        figures.add(fig2);
        figures.add(fig3);
        figures.add(fig4);
        figures.add(fig5);
        figures.add(fig6);
        
        int circleCount = 1;
        int squareCount = 1;
        int triangleCount = 1;
        
        //Recorremos el arreglo y ejecutamos los metodos polimorficos
        for(Figure fig: figures){
            String name = fig.getClass().getSimpleName();
              if (fig instanceof Circle) {
                System.out.println("Área del Círculo " + circleCount + ": " + fig.calculateArea());
                System.out.println("Perímetro del Círculo " + circleCount + ": " + fig.calculatePerimeter());
                circleCount++;
            } else if (fig instanceof Square) {
                System.out.println("Área del Cuadrado " + squareCount + ": " + fig.calculateArea());
                System.out.println("Perímetro del Cuadrado " + squareCount + ": " + fig.calculatePerimeter());
                squareCount++;
            } else if (fig instanceof Triangle) {
                System.out.println("Área del Triángulo " + triangleCount + ": " + fig.calculateArea());
                System.out.println("Perímetro del Triángulo " + triangleCount + ": " + fig.calculatePerimeter());
                triangleCount++;
            }
        }
    }
}
