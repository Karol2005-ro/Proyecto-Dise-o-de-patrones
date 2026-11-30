package educatec.main;

import educatec.modelo.entidad.Usuario;
import educatec.modelo.enums.Rol;
import java.util.List;

public final class CargadorDatosPrueba {
    private CargadorDatosPrueba() {
    }

    public static List<Usuario> usuarios() {
        return List.of(
                new Usuario(1, "admin", "admin123", "Administrador del Sistema", Rol.ADMINISTRADOR),
                new Usuario(2, "docente", "docente123", "Docente Coordinador", Rol.DOCENTE));
    }
}