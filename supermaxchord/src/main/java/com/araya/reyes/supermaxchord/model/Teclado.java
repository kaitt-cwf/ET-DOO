package com.araya.reyes.supermaxchord.model;

import java.util.List;

public class Teclado extends Instrumento {
    private String tipoTeclado;
    private boolean tieneSensibilidad;
    private int cantidadTeclas;
    private double pesoKg;

    public static final List<String> OPCIONES_TIPO = List.of("Piano Digital", "Sintetizador", "Controlador MIDI", "Arranger");

    public Teclado(Long id, boolean usado, String descripcion, int anioFabricacion, double precio,
                   String tipoTeclado, boolean tieneSensibilidad, int cantidadTeclas, double pesoKg) {
        super(id, usado, descripcion, anioFabricacion, precio);
        setTipoTeclado(tipoTeclado);
        setTieneSensibilidad(tieneSensibilidad);
        setCantidadTeclas(cantidadTeclas);
        setPesoKg(pesoKg);
    }

    public String getTipoTeclado() {
        return tipoTeclado;
    }

    public void setTipoTeclado(String tipoTeclado) {
        if (tipoTeclado == null || !OPCIONES_TIPO.contains(tipoTeclado)) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de teclado válido: " + OPCIONES_TIPO);
        }
        this.tipoTeclado = tipoTeclado;
    }

    public boolean isTieneSensibilidad() {
        return tieneSensibilidad;
    }

    public void setTieneSensibilidad(boolean tieneSensibilidad) {
        this.tieneSensibilidad = tieneSensibilidad;
    }

    public int getCantidadTeclas() {
        return cantidadTeclas;
    }

    public void setCantidadTeclas(int cantidadTeclas) {
        if (cantidadTeclas < 25 || cantidadTeclas > 88) {
            throw new IllegalArgumentException("La cantidad de teclas debe estar entre 25 y 88.");
        }
        this.cantidadTeclas = cantidadTeclas;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg <= 0 || pesoKg > 150) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0 y menor o igual a 150 kg.");
        }
        this.pesoKg = pesoKg;
    }

    @Override
    public String toString() {
        return "Teclado{" +
                "tipoTeclado='" + tipoTeclado + '\'' +
                ", tieneSensibilidad=" + tieneSensibilidad +
                ", cantidadTeclas=" + cantidadTeclas +
                ", pesoKg=" + pesoKg +
                "} " + super.toString();
    }
}