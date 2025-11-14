package service;

import model.Incidencia;
import model.IncidenciaDAO;

import java.util.List;

public class IncidenciaService {
    private final IncidenciaDAO dao = new IncidenciaDAO();

    public List<Incidencia> listar() {
        return dao.listar();
    }

    public boolean agregar(Incidencia i) {
        return dao.agregar(i);
    }

    public boolean actualizar(Incidencia i) {
        return dao.actualizar(i);
    }

    public boolean eliminar(int id) {
        return dao.eliminar(id);
    }

    public Incidencia findById(int id) {
        return dao.findById(id);
    }

    public List<Incidencia> listarPendientes() {
        return dao.listarPendientes();
    }

    public List<Incidencia> listarPorAula(String aula) {
        return dao.listarPorAula(aula);
    }

}
