package cl.duoc.thelegendofdiscounts.controller;

import cl.duoc.thelegendofdiscounts.model.Individual;
import cl.duoc.thelegendofdiscounts.model.Multijugador;
import cl.duoc.thelegendofdiscounts.model.Proveedor;
import cl.duoc.thelegendofdiscounts.model.Videojuego;
import cl.duoc.thelegendofdiscounts.repository.VideojuegoRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

public class FormularioVideojuegoController {

    @FXML private Label lblTituloFormulario;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtPrecioBase;
    @FXML private ComboBox<String> cmbClasificacion;
    @FXML private TextField txtGenero;
    @FXML private TextField txtPlataforma;
    @FXML private DatePicker dpFechaLanzamiento;
    @FXML private CheckBox chkTieneDLC;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<Proveedor> cmbProveedor;

    @FXML private VBox paneIndividual;
    @FXML private TextField txtDuracionHoras;
    @FXML private ComboBox<String> cmbTipoCampana;

    @FXML private VBox paneMultijugador;
    @FXML private TextField txtMaxJugadores;
    @FXML private ComboBox<String> cmbModoOnline;

    private VideojuegoRepository repository;
    private Videojuego videojuegoEdicion;
    private Runnable onGuardadoExitoso;

    @FXML
    public void initialize() {

        cmbClasificacion.setItems(
                FXCollections.observableArrayList(
                        "E", "E10+", "T", "M", "AO"
                )
        );
        cmbClasificacion.getSelectionModel().selectFirst();

        cmbEstado.setItems(
                FXCollections.observableArrayList(
                        "Pendiente", "Disponible",
                        "No disponible", "Reservado", "Vendido"
                )
        );
        cmbEstado.setValue("Pendiente");
        cmbEstado.setDisable(true);

        cmbTipo.setItems(
                FXCollections.observableArrayList(
                        "Individual", "Multijugador"
                )
        );

        cmbTipoCampana.setItems(
                FXCollections.observableArrayList(
                        "Lineal", "No Lineal"
                )
        );
        cmbTipoCampana.getSelectionModel().selectFirst();

        cmbModoOnline.setItems(
                FXCollections.observableArrayList(
                        "Online", "Presencial"
                )
        );
        cmbModoOnline.getSelectionModel().selectFirst();

        cmbTipo.getSelectionModel().selectFirst();

        actualizarEstadoCamposPorTipo();
    }

    public void inicializarDatos(
            VideojuegoRepository repository,
            Videojuego videojuego,
            Runnable callback) {

        this.repository = repository;
        this.videojuegoEdicion = videojuego;
        this.onGuardadoExitoso = callback;

        cargarProveedores();

        if (videojuego != null) {

            lblTituloFormulario.setText("Editar Videojuego");

            txtCodigo.setText(videojuego.getCodigo());
            txtCodigo.setEditable(false);
            txtCodigo.setDisable(true);

            txtTitulo.setText(videojuego.getNombre());
            if (videojuego.getPrecio() % 1 == 0) {
                txtPrecioBase.setText(
                        String.valueOf((long) videojuego.getPrecio())
                );
            } else {
                txtPrecioBase.setText(
                        String.valueOf(videojuego.getPrecio())
                );
            }

            cmbClasificacion.setValue(
                    videojuego.getClasificacion()
            );

            txtGenero.setText(videojuego.getGenero());
            txtPlataforma.setText(videojuego.getPlataforma());

            dpFechaLanzamiento.setValue(
                    videojuego.getFechaLanzamiento()
            );

            chkTieneDLC.setSelected(videojuego.isTieneDLC());

            cmbEstado.setDisable(false);
            cmbEstado.setValue(videojuego.getEstado());

            for (Proveedor p : cmbProveedor.getItems()) {
                if (p.getIdProveedor() ==
                        videojuego.getProveedor().getIdProveedor()) {
                    cmbProveedor.setValue(p);
                    break;
                }
            }

            if (videojuego instanceof Individual ind) {

                cmbTipo.setValue("Individual");

                txtDuracionHoras.setText(
                        String.valueOf(ind.getHorasJuego())
                );

                cmbTipoCampana.setValue(ind.getTipoCampana());

            } else if (videojuego instanceof Multijugador multi) {

                cmbTipo.setValue("Multijugador");

                txtMaxJugadores.setText(
                        String.valueOf(multi.getCantidadJugadores())
                );

                cmbModoOnline.setValue(multi.getModalidad());
            }

            actualizarEstadoCamposPorTipo();
        }
    }

    private void cargarProveedores() {
        try {
            cmbProveedor.setItems(
                    FXCollections.observableArrayList(
                            repository.obtenerProveedores()
                    )
            );

            if (!cmbProveedor.getItems().isEmpty()) {
                cmbProveedor.getSelectionModel().selectFirst();
            }

        } catch (Exception e) {
            mostrarError(
                    "Error al cargar proveedores: " + e.getMessage()
            );
        }
    }

    @FXML
    private void handleCambioTipo() {
        actualizarEstadoCamposPorTipo();
    }

    private void actualizarEstadoCamposPorTipo() {

        boolean esIndividual =
                "Individual".equals(cmbTipo.getValue());

        paneIndividual.setDisable(!esIndividual);
        paneMultijugador.setDisable(esIndividual);
    }

    @FXML
    private void handleGuardar() {

        try {

            String codigo = txtCodigo.getText().trim().toUpperCase();
            String nombre = txtTitulo.getText().trim();
            String precioStr = txtPrecioBase.getText().trim();
            String clasificacion = cmbClasificacion.getValue();
            String genero = txtGenero.getText().trim();
            String plataforma = txtPlataforma.getText().trim();
            LocalDate fechaLanzamiento = dpFechaLanzamiento.getValue();
            boolean tieneDLC = chkTieneDLC.isSelected();
            String estado = cmbEstado.getValue();
            String tipo = cmbTipo.getValue();
            Proveedor proveedor = cmbProveedor.getValue();

            if (codigo.isEmpty() || nombre.isEmpty()
                    || precioStr.isEmpty() || genero.isEmpty()
                    || plataforma.isEmpty() || clasificacion == null
                    || fechaLanzamiento == null || estado == null
                    || tipo == null || proveedor == null) {

                throw new IllegalArgumentException(
                        "Todos los campos generales son obligatorios."
                );
            }

            double precio = Double.parseDouble(precioStr);

            if (!Double.isFinite(precio) || precio <= 0) {
                throw new IllegalArgumentException(
                        "El precio debe ser mayor a cero."
                );
            }

            if (videojuegoEdicion == null) {

                estado = "Pendiente";

                if (repository.obtenerVideojuego(codigo) != null) {
                    throw new IllegalArgumentException(
                            "El código del videojuego ya existe."
                    );
                }
            }

            Videojuego videojuego;

            if (tipo.equals("Individual")) {

                int horasJuego = Integer.parseInt(
                        txtDuracionHoras.getText().trim()
                );

                String tipoCampana = cmbTipoCampana.getValue();

                videojuego = new Individual(
                        codigo,
                        nombre,
                        precio,
                        clasificacion,
                        genero,
                        plataforma,
                        estado,
                        fechaLanzamiento,
                        tieneDLC,
                        proveedor,
                        horasJuego,
                        tipoCampana
                );

            } else {

                int cantidadJugadores = Integer.parseInt(
                        txtMaxJugadores.getText().trim()
                );

                String modalidad = cmbModoOnline.getValue();

                videojuego = new Multijugador(
                        codigo,
                        nombre,
                        precio,
                        clasificacion,
                        genero,
                        plataforma,
                        estado,
                        fechaLanzamiento,
                        tieneDLC,
                        proveedor,
                        modalidad,
                        cantidadJugadores
                );
            }

            boolean resultado;

            if (videojuegoEdicion == null) {
                resultado = repository.agregarVideojuego(videojuego);
            } else {
                resultado = repository.modificarVideojuego(videojuego);
            }

            if (resultado) {

                if (onGuardadoExitoso != null) {
                    onGuardadoExitoso.run();
                }

                cerrarVentana();

            } else {
                mostrarError("No se pudo guardar el videojuego.");
            }

        } catch (NumberFormatException e) {
            mostrarError("Ingresa valores numéricos válidos.");

        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());

        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void handleCancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }

    private void mostrarError(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Validación / Regla de Negocio");
        alert.setHeaderText("No se pudo completar la operación");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}