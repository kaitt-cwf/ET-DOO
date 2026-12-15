package com.araya.reyes.supermaxchord.dao;

import com.araya.reyes.supermaxchord.model.Instrumento;

import java.util.List;
import java.util.Optional;

public interface InstrumentosDao {
    List<Instrumento> obtenerTodos() throws InstrumentosDaoException;
    Optional<Instrumento> buscarPorId(Long id) throws InstrumentosDaoException;

    void crear(Instrumento instrumento) throws InstrumentosDaoException;
    void actualizar(Long id, Instrumento instrumento) throws InstrumentosDaoException;
    void eliminar(Long id) throws InstrumentosDaoException;
}