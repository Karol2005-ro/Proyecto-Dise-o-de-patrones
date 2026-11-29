package educatec.datos.SQLite;

import java.util.List;
import java.util.Optional;

import educatec.datos.dao.IPagoDAO;
import educatec.modelo.entidad.Pago;

public class PagoDAOSQLite implements IPagoDAO{

    @Override
    public Optional<Pago> buscarPorId(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorId'");
    }

    @Override
    public List<Pago> listarTodos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarTodos'");
    }

    @Override
    public Pago registrar(Pago pago) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'registrar'");
    }

    @Override
    public List<Pago> listarPorMatricula(int idMatricula) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarPorMatricula'");
    }
    
}
