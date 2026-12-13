package cl.duoc.thelegendofdiscounts.controller;

import cl.duoc.thelegendofdiscounts.model.Individual;
import cl.duoc.thelegendofdiscounts.model.Videojuego;
import cl.duoc.thelegendofdiscounts.repository.VideojuegoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Optional;

public class VideojuegoController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<Videojuego> tablaVideojuegos;
    @FXML private TableColumn<Videojuego, String> colCodigo;
    @FXML private TableColumn<Videojuego, String> colTitulo;
    @FXML private TableColumn<Videojuego, String> colTipo;
    @FXML private TableColumn<Videojuego, String> colClasificacion;
    @FXML private TableColumn<Videojuego, String> colProveedor;
    @FXML private TableColumn<Videojuego, String> colEstado;
    @FXML private TableColumn<Videojuego, String> colPrecioFinal;

    private final VideojuegoRepository repository = new VideojuegoRepository();
    private final ObservableList<Videojuego> listaMaestra = FXCollections.observableArrayList();
    private FilteredList<Videojuego> listaFiltrada;

    @FXML
    public void initialize() {
        configurarColumnas();
        configurarFiltroTiempoReal();
        cargarDatos();
    }

    private void configurarColumnas() {
        colCodigo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCodigo()));
        colTitulo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNombre()));
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(
                cell.getValue() instanceof Individual ? "Individual" : "Multijugador"
        ));
        colClasificacion.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getClasificacion()));
        colProveedor.setCellValueFactory(cell -> new SimpleStringProperty(
                cell.getValue().getProveedor() != null ? cell.getValue().getProveedor().getNombre() : "Sin proveedor"
        ));
        colEstado.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEstado()));
        colPrecioFinal.setCellValueFactory(cell -> new SimpleStringProperty(
                String.format("$%,.0f", cell.getValue().calcularPrecio())
        ));
    }

    private void configurarFiltroTiempoReal() {
        listaFiltrada = new FilteredList<>(listaMaestra, p -> true);
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> {
            String filtro = (newVal == null) ? "" : newVal.trim().toLowerCase();
            listaFiltrada.setPredicate(v -> {
                if (filtro.isEmpty()) return true;
                boolean coincideCodigo = v.getCodigo().toLowerCase().contains(filtro);
                boolean coincideProveedor = v.getProveedor() != null &&
                        v.getProveedor().getNombre().toLowerCase().contains(filtro);
                boolean coincideTitulo = v.getNombre().toLowerCase().contains(filtro);
                return coincideCodigo || coincideProveedor || coincideTitulo;
            });
        });
        tablaVideojuegos.setItems(listaFiltrada);
    }

    public void cargarDatos() {
        try {
            listaMaestra.setAll(repository.obtenerVideojuegos());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Carga",
                    "No se pudieron cargar los videojuegos desde la base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void handleAbrirRegistrar() {
        abrirFormulario(null);
    }

    @FXML
    private void handleAbrirEditar() {
        Videojuego seleccionado = tablaVideojuegos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección Requerida",
                    "Debes seleccionar un videojuego de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    private void abrirFormulario(Videojuego videojuegoAEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/cl/duoc/thelegendofdiscounts/formulario-videojuego.fxml")
            );
            Parent root = loader.load();

            FormularioVideojuegoController formController = loader.getController();
            formController.inicializarDatos(repository, videojuegoAEditar, this::cargarDatos);

            Stage stage = new Stage();
            stage.setTitle(videojuegoAEditar == null ? "Registrar Videojuego" : "Editar Videojuego");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.setScene(new Scene(root));
            stage.showAndWait();

        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Vista",
                    "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    @FXML
    private void handleEliminar() {
        Videojuego seleccionado = tablaVideojuegos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección Requerida",
                    "Selecciona el videojuego que deseas eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Eliminación");
        confirmacion.setHeaderText("¿Eliminar videojuego " + seleccionado.getCodigo() + "?");
        confirmacion.setContentText("Se eliminará \"" + seleccionado.getNombre() + "\" de forma permanente.");

        Optional<ButtonType> resultado = confirmacion.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                if (repository.eliminarVideojuego(seleccionado.getCodigo())) {
                    cargarDatos();
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminado",
                            "Videojuego eliminado correctamente.");
                } else {
                    mostrarAlerta(Alert.AlertType.ERROR, "Error",
                            "No se pudo eliminar el videojuego.");
                }
            } catch (Exception e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al Eliminar", e.getMessage());
            }
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

