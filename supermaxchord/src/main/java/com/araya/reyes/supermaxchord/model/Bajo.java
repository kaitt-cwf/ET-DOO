package com.araya.reyes.supermaxchord.model;

import java.util.List;

public class Bajo extends Instrumento {
    private boolean esActivo;
    private String tipoBajo;

    public static final List<String> OPCIONES_TIPO = List.of("Fretless", "Tradicional", "UBass");

    public Bajo(Long id, boolean usado, String descripcion, int anioFabricacion, double precio,
                boolean esActivo, String tipoBajo) {
        super(id, usado, descripcion, anioFabricacion, precio);
        setEsActivo(esActivo);
        setTipoBajo(tipoBajo);
    }

    public boolean isEsActivo() {
        return esActivo;
    }

    public void setEsActivo(boolean esActivo) {
        this.esActivo = esActivo;
    }

    public String getTipoBajo() {
        return tipoBajo;
    }

    public void setTipoBajo(String tipoBajo) {
        if (tipoBajo == null || !OPCIONES_TIPO.contains(tipoBajo)) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de bajo válido: " + OPCIONES_TIPO);
        }
        this.tipoBajo = tipoBajo;
    }

    @Override
    public String toString() {
        return "Bajo{" +
                "esActivo=" + esActivo +
                ", tipoBajo='" + tipoBajo + '\'' +
                "} " + super.toString();
    }
}