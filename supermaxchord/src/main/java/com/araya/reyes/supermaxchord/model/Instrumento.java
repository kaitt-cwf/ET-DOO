package com.araya.reyes.supermaxchord.model;

import java.time.Year;

public abstract class Instrumento {
    private Long id;
    private boolean usado;
    private String descripcion;
    private int anioFabricacion;
    private double precio;

    public Instrumento(Long id, boolean usado, String descripcion, int anioFabricacion, double precio) {
        setId(id);
        setUsado(usado);
        setDescripcion(descripcion);
        setAnioFabricacion(anioFabricacion);
        setPrecio(precio);
    }

    public String getTipoInstrumento() {
        if (this instanceof Guitarra) {
            return "GUITARRA";
        } else if (this instanceof Bajo) {
            return "BAJO";
        } else if (this instanceof Teclado) {
            return "TECLADO";
        }
        return "DESCONOCIDO";
    }

    public String getReliquia() {
        if (usado && anioFabricacion < 1950) {
            return "Es Reliquia";
        }
        return "No es reliquia";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isUsado() {
        return usado;
    }

    public void setUsado(boolean usado) {
        this.usado = usado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        this.descripcion = descripcion.trim();
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        int anioActual = Year.now().getValue();
        if (anioFabricacion < 1800 || anioFabricacion > anioActual) {
            throw new IllegalArgumentException("El año de fabricación debe estar entre 1800 y " + anioActual + ".");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Instrumento{" +
                "id=" + id +
                ", usado=" + usado +
                ", descripcion='" + descripcion + '\'' +
                ", anioFabricacion=" + anioFabricacion +
                ", precio=" + precio +
                '}';
    }
}