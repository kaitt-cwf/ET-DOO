package com.araya.reyes.supermaxchord.model;
import java.util.List;

public class Guitarra extends Instrumento {
    private boolean cuerdasDobles;
    private String tipoGuitarra;

    public static final List<String> OPCIONES_TIPO = List.of("Eléctrica", "Acústica", "Electro Acústica");

    public Guitarra(Long id, boolean usado, String descripcion, int anioFabricacion, double precio,
                    boolean cuerdasDobles, String tipoGuitarra) {
        super(id, usado, descripcion, anioFabricacion, precio);
        setCuerdasDobles(cuerdasDobles);
        setTipoGuitarra(tipoGuitarra);
    }

    public boolean isCuerdasDobles() {
        return cuerdasDobles;
    }

    public void setCuerdasDobles(boolean cuerdasDobles) {
        this.cuerdasDobles = cuerdasDobles;
    }

    public String getTipoGuitarra() {
        return tipoGuitarra;
    }

    public void setTipoGuitarra(String tipoGuitarra) {
        if (tipoGuitarra == null || !OPCIONES_TIPO.contains(tipoGuitarra)) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de guitarra válido: " + OPCIONES_TIPO);
        }
        this.tipoGuitarra = tipoGuitarra;
    }

    @Override
    public String toString() {
        return "Guitarra{" +
                "cuerdasDobles=" + cuerdasDobles +
                ", tipoGuitarra='" + tipoGuitarra + '\'' +
                "} " + super.toString();
    }
}