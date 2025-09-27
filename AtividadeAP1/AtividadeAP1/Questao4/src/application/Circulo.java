package application;

public class Circulo {
    private double raio;

    public double calculaAreaCircuferencia() {
        return Math.PI * raio * raio;
    }
    public double getRaio () {
        return raio;
    }
    public void setRaio(double raio) {
        this.raio = raio;
    }
}
