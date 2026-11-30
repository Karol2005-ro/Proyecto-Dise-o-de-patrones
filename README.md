# Proyecto para curso: EDUCATEC

---

## Como ejecutar:

1. Descargar el proyecto.
2. Hacer doble click en **RUN.cmd**.

> Tambien se puede usar **educatec-proyecto.jar** con el comando `javaw -jar ./educatec-proyecto.jar`.  

---

## Distribucion del trabajo:

### 1. KAROLAY

- Revisión e integración del código Java que ya está desarrollado.
- Verificar el funcionamiento de los patrones implementados.
- Capítulo IV – 4.4: Asignación de responsabilidades GRASP:
  - Controller (Controlador).
  - Information Expert (Experto en Información).
  - Creator (Creador).
  - Bajo Acoplamiento y Alta Cohesión.
- Revisar que el código y el informe coincidan.

### 2. GABRIELA

- Capítulo IV – 4.1: Patrones Creacionales.
- 4.1.1 Singleton.
- 4.1.2 Abstract Factory.

Para cada patrón debe incluir:

- Problema de diseño identificado.
- Justificación de la solución.
- Diagrama de clases UML.
- Fragmentos del código Java implementado.

### 3. WILMAR

- Capítulo IV – 4.2: Patrones Estructurales.
- 4.2.1 Facade.
- 4.2.2 Adapter.
- También documentar Composite y Decorator como patrones estructurales adicionales.

Para cada patrón debe incluir:

- Problema de diseño identificado.
- Justificación de la solución.
- Diagrama UML.
- Código Java correspondiente.

### 4. DAVID

- Capítulo III – 3.3: Modelo de Datos y Persistencia.
- 3.3.1 Diagrama Entidad-Relación (DER).
- 3.3.2 Descripción de la estructura de tablas principales.

Además:

- Revisar las 7 tablas de la base de datos.
- Verificar las relaciones entre tablas (PK y FK).
- Comprobar la conexión con SQLite.
- Probar el registro, consulta, actualización y eliminación de datos.
- Verificar que los datos permanezcan guardados al cerrar el programa.

### 5. MARK

- Capítulo V – Interfaz Gráfica y Prototipo Funcional.
- 5.1 Capturas de pantalla del sistema Java Swing.
- 5.2 Evidencias de pruebas de funcionamiento.

Debe incluir:

- Capturas del Login y menú principal.
- Capturas de los formularios y módulos implementados.
- Breve descripción debajo de cada captura.
- Evidencias de botones, registros y operaciones funcionando.
- Una tabla de pruebas con resultado esperado y resultado obtenido.

---

## Directorios:

```powershell
D:.
├───.vscode
├───db-educatec
├───educatec-proyecto
│   └───src
│       └───educatec
│           ├───datos
│           │   ├───dao
│           │   └───SQLite
│           ├───main
│           ├───modelo
│           │   ├───dto
│           │   ├───entidad
│           │   └───enums
│           ├───negocio
│           │   ├───controlador
│           │   ├───excepcion
│           │   ├───patrones
│           │   │   ├───abstractfactory
│           │   │   ├───adapter
│           │   │   ├───composite
│           │   │   ├───decorator
│           │   │   ├───facade
│           │   │   ├───observer
│           │   │   ├───singleton
│           │   │   └───strategy
│           │   ├───servicio
│           │   │   └───impl
│           │   └───validacion
│           └───presentacion
│               ├───frame
│               ├───modelotabla
│               ├───panel
│               └───validacion
└───lib
```

---

## Ficheros del proyecto:
```powershell
D:.
│   educatec-proyecto.jar
│   README.md
│   RUN.cmd
│   
├───.vscode
│       settings.json
│       
├───db-educatec
│       db-sqlite-educatec.db
│       
├───educatec-proyecto
│   └───src
│       └───educatec
│           ├───datos
│           │   ├───dao
│           │   │       IAlumnoDAO.java
│           │   │       ICarreraDAO.java
│           │   │       IConsultaDAO.java
│           │   │       ICursoDAO.java
│           │   │       IEscrituraDAO.java
│           │   │       IMatriculaDAO.java
│           │   │       INotaDAO.java
│           │   │       IPagoDAO.java
│           │   │       
│           │   └───SQLite
│           │           AlumnoDAOSQLite.java
│           │           CarreraDAOSQLite.java
│           │           ConexionSQLite.java
│           │           CursoDAOSQLite.java
│           │           InicializadorSQLite.java
│           │           MatriculaDAOSQLite.java
│           │           NotaDAOSQLite.java
│           │           PagoDAOSQLite.java
│           │           PruebaSQLite.java
│           │           
│           ├───main
│           │       CargadorDatosPrueba.java
│           │       EducatecMain.java
│           │       
│           ├───modelo
│           │   ├───dto
│           │   │       MatriculaResumenDTO.java
│           │   │       NotaDetalleDTO.java
│           │   │       ReportePensionDTO.java
│           │   │       
│           │   ├───entidad
│           │   │       Alumno.java
│           │   │       Carrera.java
│           │   │       Curso.java
│           │   │       DetalleMatricula.java
│           │   │       Matricula.java
│           │   │       Nota.java
│           │   │       Pago.java
│           │   │       Usuario.java
│           │   │       
│           │   └───enums
│           │           Escala.java
│           │           EstadoMatricula.java
│           │           ModalidadAlumno.java
│           │           Rol.java
│           │           TipoDocumento.java
│           │           TipoEvaluacion.java
│           │           TipoServicio.java
│           │           
│           ├───negocio
│           │   ├───controlador
│           │   │       AlumnoController.java
│           │   │       Controladores.java
│           │   │       CursoController.java
│           │   │       DocumentosController.java
│           │   │       MallaController.java
│           │   │       MatriculaController.java
│           │   │       NotasController.java
│           │   │       PensionController.java
│           │   │       SesionController.java
│           │   │       
│           │   ├───excepcion
│           │   │       MatriculaException.java
│           │   │       NegocioException.java
│           │   │       PagoException.java
│           │   │       
│           │   ├───patrones
│           │   │   ├───abstractfactory
│           │   │   │       Carnet.java
│           │   │   │       Constancia.java
│           │   │   │       Documento.java
│           │   │   │       DocumentoBase.java
│           │   │   │       FabricaDistancia.java
│           │   │   │       FabricaDocumentos.java
│           │   │   │       FabricaPresencial.java
│           │   │   │       FichaMatricula.java
│           │   │   │       
│           │   │   ├───adapter
│           │   │   │       BancoExternoAPI.java
│           │   │   │       PagoBancoAdapter.java
│           │   │   │       ResultadoPago.java
│           │   │   │       ServicioPagoBanco.java
│           │   │   │       
│           │   │   ├───composite
│           │   │   │       Carrera.java
│           │   │   │       ComponenteAcademico.java
│           │   │   │       ComponenteCompuesto.java
│           │   │   │       Curso.java
│           │   │   │       Facultad.java
│           │   │   │       PlanEstudios.java
│           │   │   │       
│           │   │   ├───decorator
│           │   │   │       ComponenteMatricula.java
│           │   │   │       LaboratorioDecorator.java
│           │   │   │       MatriculaBase.java
│           │   │   │       MatriculaDecorator.java
│           │   │   │       TallerDeporteDecorator.java
│           │   │   │       TallerIdiomaDecorator.java
│           │   │   │       
│           │   │   ├───facade
│           │   │   │       MatriculaFacade.java
│           │   │   │       
│           │   │   ├───observer
│           │   │   │       BandejaNotificaciones.java
│           │   │   │       CanalNotificacion.java
│           │   │   │       EventoNota.java
│           │   │   │       ObservadorAlumno.java
│           │   │   │       ObservadorApoderado.java
│           │   │   │       ObservadorNota.java
│           │   │   │       SujetoRegistroNota.java
│           │   │   │       
│           │   │   ├───singleton
│           │   │   │       GestorCicloAcademico.java
│           │   │   │       GestorSesion.java
│           │   │   │       
│           │   │   └───strategy
│           │   │           ContextoPension.java
│           │   │           EstrategiaBecaExcelencia.java
│           │   │           EstrategiaDescuentoHermanos.java
│           │   │           EstrategiaEscalaSocioeconomica.java
│           │   │           EstrategiaPension.java
│           │   │           
│           │   ├───servicio
│           │   │   │   ServicioAlumno.java
│           │   │   │   ServicioAutenticacion.java
│           │   │   │   ServicioCarrera.java
│           │   │   │   ServicioCurso.java
│           │   │   │   ServicioDocumentos.java
│           │   │   │   ServicioMalla.java
│           │   │   │   ServicioMatricula.java
│           │   │   │   ServicioNotas.java
│           │   │   │   ServicioPension.java
│           │   │   │   
│           │   │   └───impl
│           │   │           ServicioAlumnoImpl.java
│           │   │           ServicioAutenticacionImpl.java
│           │   │           ServicioCarreraImpl.java
│           │   │           ServicioCursoImpl.java
│           │   │           ServicioDocumentosImpl.java
│           │   │           ServicioMallaImpl.java
│           │   │           ServicioMatriculaImpl.java
│           │   │           ServicioNotasImpl.java
│           │   │           ServicioPensionImpl.java
│           │   │           
│           │   └───validacion
│           │           ValidadorCupos.java
│           │           ValidadorDeudas.java
│           │           ValidadorMatricula.java
│           │           ValidadorPrerrequisitos.java
│           │           
│           └───presentacion
│               ├───frame
│               │       AlumnosInternalFrame.java
│               │       CursosInternalFrame.java
│               │       DocumentosInternalFrame.java
│               │       LoginFrame.java
│               │       MallaInternalFrame.java
│               │       MatriculaInternalFrame.java
│               │       NotasInternalFrame.java
│               │       PensionesInternalFrame.java
│               │       PrincipalFrame.java
│               │       ReportesInternalFrame.java
│               │       
│               ├───modelotabla
│               │       AlumnoTM.java
│               │       CursoTM.java
│               │       MatriculaTM.java
│               │       ModeloTablaGenerico.java
│               │       NotaTM.java
│               │       PensionTM.java
│               │       
│               ├───panel
│               │       Estilos.java
│               │       Mensajes.java
│               │       PanelComboCarreras.java
│               │       PanelTabla.java
│               │       
│               └───validacion
│                       FiltroEntradaDocumental.java
│                       ValidadorCamposSwing.java
│                       
└───lib
        sqlite-jdbc-3.54.1.0.jar
```
---

