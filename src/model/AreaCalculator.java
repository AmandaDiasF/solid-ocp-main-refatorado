package model;

import java.util.ArrayList;
import java.util.List;

public class AreaCalculator {
    private List<String> areas = new ArrayList<String>();

    // Método para calcular a área usando polimorfismo e OCP
    public double calculateArea(Shape shape) {
        double area = shape.area();
        // Pega o nome da classe e registra a área
        String descricao = String.format("%s = %.2f", 
            shape.getClass().getSimpleName(), area);
        areas.add(descricao);
        return area;
    }

    // Retorna uma cópia das descrições das áreas calculadas
    public List<String> getAreas() {
        return new ArrayList<String>(areas);
    }
}
