package com.araya.reyes.supermaxchord.repository;

import com.araya.reyes.supermaxchord.dao.InstrumentosDaoException;
import com.araya.reyes.supermaxchord.model.Instrumento;

import java.util.List;
import java.util.Optional;

public interface InstrumentosRepository {
    void guardar(Instrumento instrumento) throws InstrumentosDaoException;
    void actualizar(Long id,Instrumento instrumento) throws InstrumentosDaoException;
    void eliminar(Long id) throws InstrumentosDaoException;
    List<Instrumento> obtenerTodos() throws InstrumentosDaoException;
    Optional<Instrumento> obtenerPorId(Long id) throws InstrumentosDaoException;
}