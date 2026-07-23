package org.kennethpalencia.model;

public class Circulo extends Superficie {

    private double radio;

    public Circulo(String id, String nombre, double radio) {
        super(id, nombre);
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(this.radio, 2);
    }
}
