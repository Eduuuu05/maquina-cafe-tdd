package com.tdd.cafe;

public class MaquinaDeCafe {

    // Visibilidad de paquete para permitir acceso directo desde los tests,
    // tal como se ve en el diagrama de clases original.
    Cafetera cafetera;
    Vaso vasosPequeno;
    Vaso vasosMediano;
    Vaso vasosGrande;
    Azucarero azucarero;

    public MaquinaDeCafe() {
        this.cafetera = new Cafetera(50);
        this.vasosPequeno = new Vaso(10, 3);
        this.vasosMediano = new Vaso(10, 5);
        this.vasosGrande = new Vaso(10, 7);
        this.azucarero = new Azucarero(50);
    }

    public void setCafetera(Cafetera cafetera) {
        this.cafetera = cafetera;
    }

    public Cafetera getCafetera() {
        return cafetera;
    }

    public void setVasosPequeno(Vaso vasosPequeno) {
        this.vasosPequeno = vasosPequeno;
    }

    public Vaso getVasosPequeno() {
        return vasosPequeno;
    }

    public void setVasosMediano(Vaso vasosMediano) {
        this.vasosMediano = vasosMediano;
    }

    public Vaso getVasosMediano() {
        return vasosMediano;
    }

    public void setVasosGrande(Vaso vasosGrande) {
        this.vasosGrande = vasosGrande;
    }

    public Vaso getVasosGrande() {
        return vasosGrande;
    }

    public void setAzucarero(Azucarero azucarero) {
        this.azucarero = azucarero;
    }

    public Azucarero getAzucarero() {
        return azucarero;
    }

    public Vaso getTipoDeVaso(String tipoDeVaso) {
        switch (tipoDeVaso) {
            case "pequeno":
                return vasosPequeno;
            case "mediano":
                return vasosMediano;
            case "grande":
                return vasosGrande;
            default:
                return null;
        }
    }

    public String getVasoDeCafe(Vaso vaso, int cantidadVasos, int cantidadDeAzucar) {
        if (!vaso.hasVasos(cantidadVasos)) {
            return "No hay Vasos";
        }
        if (!cafetera.hasCafe(vaso.getContenido())) {
            return "No hay Cafe";
        }
        if (!azucarero.hasAzucar(cantidadDeAzucar)) {
            return "No hay Azucar";
        }

        vaso.giveVasos(cantidadVasos);
        cafetera.giveCafe(vaso.getContenido());
        azucarero.giveAzucar(cantidadDeAzucar);

        return "Felicitaciones";
    }
}
