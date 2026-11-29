package educatec.datos.SQLite;

import java.util.List;
import java.util.Optional;

import educatec.datos.dao.INotaDAO;
import educatec.modelo.entidad.Nota;

public class NotaDAOSQLite implements INotaDAO{

    @Override
    public Optional<Nota> buscarPorId(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorId'");
    }

    @Override
    public List<Nota> listarTodos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarTodos'");
    }

    @Override
    public Nota registrar(Nota nota) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'registrar'");
    }

    @Override
    public List<Nota> listarPorMatricula(int idMatricula) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarPorMatricula'");
    }
    
}
