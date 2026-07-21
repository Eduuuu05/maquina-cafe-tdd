package com.tdd.cafe;

public class Cafetera {

    private int cantidadCafe;

    public Cafetera(int cantidadCafe) {
        this.cantidadCafe = cantidadCafe;
    }

    public void setCantidadDeCafe(int cantidadCafe) {
        this.cantidadCafe = cantidadCafe;
    }

    public int getCantidadDeCafe() {
        return cantidadCafe;
    }

    // Alias usado por MaquinaDeCafe para mantener consistencia con getCantidadCafe()
    public int getCantidadCafe() {
        return cantidadCafe;
    }

    public boolean hasCafe(int cantidadCafe) {
        return this.cantidadCafe >= cantidadCafe;
    }

    public void giveCafe(int cantidadCafe) {
        this.cantidadCafe -= cantidadCafe;
    }
}
