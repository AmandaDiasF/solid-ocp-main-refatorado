package view;

import model.Shape;
import model.Rectangle;
import model.Circle;
import model.Square;
import model.Triangle;
import model.AreaCalculator;
public class Main {

	public static void main(String[] args) {
		//primeiro os construtores
		Shape rect =  new Rectangle(5,3);
		Shape circ = new Circle(4);
		Shape square= new Square(2);
		Shape triangle= new Triangle(6,2);
		
		
		//criar o calculador da nossa area
		AreaCalculator calc = new AreaCalculator();
		
			System.out.println("Área do Retângulo: " + calc.calculateArea(rect));
	        System.out.println("Área do Círculo: " + calc.calculateArea(circ));
	        System.out.println("Área do Quadrado: " + calc.calculateArea(square));
	        System.out.println("Área do Triângulo: " + calc.calculateArea(triangle));
	        
	        System.out.println("\nHistórico de cálculos:");
	        for (String registro : calc.getAreas()) {
	            System.out.println(registro);
		
	        	}

	}
}