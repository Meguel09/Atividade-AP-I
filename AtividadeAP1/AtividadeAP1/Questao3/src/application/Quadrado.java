package application;

public class Quadrado {
    private double lado;

    public void setLado(double lado) { 
        if (lado < 0)
            throw new RuntimeException("Lado invalido");
            this.lado = lado;
    }

    public double area() {
        return lado * lado;
    }
}
