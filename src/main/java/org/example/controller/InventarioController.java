package org.example.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.modelo.*;
import org.example.servicio.InventarioService;

public class InventarioController {

    private final InventarioService service = new InventarioService();
    private final ObservableList<Publicacion> listaPublicaciones = FXCollections.observableArrayList();
    private Publicacion publicacionSeleccionada = null;

    @FXML private TextField txtTitulo;
    @FXML private ComboBox<Editorial> cmbEditorial;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private Label lblDetalleExtra;
    @FXML private TextField txtDetalleExtra;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;

    @FXML private TableView<Publicacion> tablaPublicaciones;
    @FXML private TableColumn<Publicacion, Integer> colId;
    @FXML private TableColumn<Publicacion, String> colTitulo;
    @FXML private TableColumn<Publicacion, String> colEditorial;
    @FXML private TableColumn<Publicacion, String> colTipo;
    @FXML private TableColumn<Publicacion, String> colDetalle;
    @FXML private TableColumn<Publicacion, Double> colPrecio;
    @FXML private TableColumn<Publicacion, Integer> colStock;

    @FXML
    public void initialize() {
        configurarColumnas();
        configurarComboTipo();
        cargarDatosDesdeBD();


        tablaPublicaciones.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                cargarEnFormulario(newSel);
            }
        });
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idPublicacion"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colEditorial.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getEditorial().getNombre()));
        colTipo.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getTipoPublicacion()));
        colDetalle.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getDetalleEspecifico()));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        tablaPublicaciones.setItems(listaPublicaciones);
    }

    private void configurarComboTipo() {
        cmbTipo.getItems().addAll("GRAPA", "NOVELA_GRAFICA");
        cmbTipo.setValue("GRAPA");

        cmbTipo.setOnAction(e -> {
            if ("GRAPA".equals(cmbTipo.getValue())) {
                if (lblDetalleExtra != null) lblDetalleExtra.setText("N° Edición:");
                txtDetalleExtra.setPromptText("Ej: 1");
            } else {
                if (lblDetalleExtra != null) lblDetalleExtra.setText("Tipo de Tapa:");
                txtDetalleExtra.setPromptText("Ej: Tapa Dura");
            }
        });
    }

    private void cargarDatosDesdeBD() {
        try {
            cmbEditorial.setItems(FXCollections.observableArrayList(service.obtenerEditoriales()));
            listaPublicaciones.setAll(service.obtenerPublicaciones());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Conexión",
                    "No se pudo conectar con MySQL (XAMPP):\n" + e.getMessage());
        }
    }

    private Publicacion construirObjetoDesdeFormulario(int id) {
        String titulo = txtTitulo.getText();
        Editorial editorial = cmbEditorial.getValue();
        double precio = Double.parseDouble(txtPrecio.getText());
        int stock = Integer.parseInt(txtStock.getText());

        if ("GRAPA".equals(cmbTipo.getValue())) {
            int numEdicion = Integer.parseInt(txtDetalleExtra.getText());
            return new ComicGrapa(id, titulo, precio, stock, editorial, numEdicion);
        } else {
            String tipoTapa = txtDetalleExtra.getText();
            return new NovelaGrafica(id, titulo, precio, stock, editorial, tipoTapa);
        }
    }

    @FXML
    public void onGuardar() {
        try {
            Publicacion nueva = construirObjetoDesdeFormulario(0);
            service.guardarPublicacion(nueva);
            onLimpiar();
            cargarDatosDesdeBD();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Publicación agregada correctamente.");
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato inválido", "Precio, Stock y N° Edición deben ser números.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", ex.getMessage());
        }
    }

    @FXML
    public void onActualizar() {
        if (publicacionSeleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Selecciona un cómic de la tabla primero.");
            return;
        }
        try {
            Publicacion editada = construirObjetoDesdeFormulario(publicacionSeleccionada.getIdPublicacion());
            service.actualizarPublicacion(editada);
            onLimpiar();
            cargarDatosDesdeBD();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Publicación actualizada.");
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato inválido", "Precio, Stock y N° Edición deben ser números.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", ex.getMessage());
        }
    }

    @FXML
    public void onEliminar() {
        if (publicacionSeleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Selecciona un cómic de la tabla primero.");
            return;
        }
        try {
            service.eliminarPublicacion(publicacionSeleccionada.getIdPublicacion());
            onLimpiar();
            cargarDatosDesdeBD();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Publicación eliminada.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", ex.getMessage());
        }
    }

    @FXML
    public void onLimpiar() {
        publicacionSeleccionada = null;
        txtTitulo.clear();
        txtPrecio.clear();
        txtStock.clear();
        txtDetalleExtra.clear();
        cmbEditorial.setValue(null);
        tablaPublicaciones.getSelectionModel().clearSelection();
    }

    private void cargarEnFormulario(Publicacion pub) {
        publicacionSeleccionada = pub;
        txtTitulo.setText(pub.getTitulo());
        txtPrecio.setText(String.valueOf(pub.getPrecio()));
        txtStock.setText(String.valueOf(pub.getStock()));

        for (Editorial ed : cmbEditorial.getItems()) {
            if (ed.getIdEditorial() == pub.getEditorial().getIdEditorial()) {
                cmbEditorial.setValue(ed);
                break;
            }
        }

        if (pub instanceof ComicGrapa grapa) {
            cmbTipo.setValue("GRAPA");
            if (lblDetalleExtra != null) lblDetalleExtra.setText("N° Edición:");
            txtDetalleExtra.setText(String.valueOf(grapa.getNumeroEdicion()));
        } else if (pub instanceof NovelaGrafica novela) {
            cmbTipo.setValue("NOVELA_GRAFICA");
            if (lblDetalleExtra != null) lblDetalleExtra.setText("Tipo de Tapa:");
            txtDetalleExtra.setText(novela.getTipoTapa());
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
