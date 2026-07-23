package org.kennethpalencia.model;

public class Triangulo extends Superficie {

    private double base;
    private double altura;

    public Triangulo(String id, String nombre, double base, double altura) {
        super(id, nombre);
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (this.base * this.altura) / 2;
    }
}