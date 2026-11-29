package educatec.datos.SQLite;

import java.util.List;
import java.util.Optional;

import educatec.datos.dao.IMatriculaDAO;
import educatec.modelo.entidad.Matricula;

public class MatriculaDAOSQLite implements IMatriculaDAO{

    @Override
    public Optional<Matricula> buscarPorId(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorId'");
    }

    @Override
    public List<Matricula> listarTodos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarTodos'");
    }

    @Override
    public Matricula insertar(Matricula entidad) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'insertar'");
    }

    @Override
    public void actualizar(Matricula entidad) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public void eliminar(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminar'");
    }

    @Override
    public List<Matricula> listarPorAlumno(int idAlumno) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarPorAlumno'");
    }

    @Override
    public int contarPorCurso(int idCurso, String periodoAcademico) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'contarPorCurso'");
    }

    @Override
    public boolean existeDetalleDeCurso(int idCurso) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'existeDetalleDeCurso'");
    }
    
}
