package com.araya.reyes.supermaxchord.repository;

import com.araya.reyes.supermaxchord.dao.InstrumentosDao;
import com.araya.reyes.supermaxchord.dao.InstrumentosDaoException;
import com.araya.reyes.supermaxchord.dao.InstrumentosDaoImpl;
import com.araya.reyes.supermaxchord.model.Instrumento;

import java.util.List;
import java.util.Optional;

public class InstrumentosRepositoryImpl implements InstrumentosRepository {
    private final InstrumentosDao dao;

    public InstrumentosRepositoryImpl() { this.dao = new InstrumentosDaoImpl(); }

    @Override
    public void guardar(Instrumento instrumento) throws InstrumentosDaoException { dao.crear(instrumento); }

    @Override
    public void actualizar(Long id, Instrumento instrumento) throws InstrumentosDaoException {
        dao.actualizar(id, instrumento);
    }

    @Override
    public void eliminar(Long id) throws InstrumentosDaoException { dao.eliminar(id); }

    @Override
    public List<Instrumento> obtenerTodos() throws InstrumentosDaoException { return dao.obtenerTodos(); }

    @Override
    public Optional<Instrumento> obtenerPorId(Long id) throws InstrumentosDaoException { return dao.buscarPorId(id); }
}