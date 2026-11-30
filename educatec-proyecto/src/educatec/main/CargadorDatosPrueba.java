package educatec.main;

import educatec.modelo.entidad.Usuario;
import educatec.modelo.enums.Rol;
import educatec.modelo.enums.TipoServicio;
import educatec.negocio.excepcion.NegocioException;
import educatec.negocio.servicio.ServicioMatricula;
import java.util.List;

public final class CargadorDatosPrueba {
    private CargadorDatosPrueba() {
    }

    public static List<Usuario> usuarios() {
        return List.of(
                new Usuario(1, "admin", "admin123", "Administrador del Sistema", Rol.ADMINISTRADOR),
                new Usuario(2, "docente", "docente123", "Docente Coordinador", Rol.DOCENTE));
    }

  
    public static void cargarMatriculaDemo(ServicioMatricula servicioMatricula) {
        try {
            var resultado = servicioMatricula.matricular(1, List.of(1, 2, 5), List.of(TipoServicio.DEPORTE));
            servicioMatricula.pagar(resultado.idMatricula(), "19400123456789");
        } catch (NegocioException ex) {
            System.err.println("No se pudo cargar la matrícula de demostración: " + ex.getMessage());
        }
    }
}
