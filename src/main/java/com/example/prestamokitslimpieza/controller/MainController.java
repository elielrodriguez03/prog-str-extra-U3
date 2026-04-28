package com.example.prestamokitslimpieza.controller;

import com.example.prestamokitslimpieza.model.PrestamoKitLimpieza;
import com.example.prestamokitslimpieza.service.PrestamoKitLimpiezaService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;

public class MainController {

    @FXML
    private TextField txtNombreSolicitante;

    @FXML
    private TextField txtCantidadKits;

    @FXML
    private ComboBox<String> cbEstadoPrestamo;

    @FXML
    private ListView<String> lvRegistros;

    private final PrestamoKitLimpiezaService service = new PrestamoKitLimpiezaService();

    private String nombreOriginal;

    @FXML
    public void initialize() {
        cargarEstados();
        actualizarLista();

        lvRegistros.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                cargarSeleccionado(newValue);
            }
        });
    }

    private void cargarEstados() {
        String[] estados = service.obtenerEstados();
        for (int i = 0; i < estados.length; i++) {
            cbEstadoPrestamo.getItems().add(estados[i]);
        }
    }

    @FXML
    public void agregar() {

        String nombre = txtNombreSolicitante.getText();
        String cantidad = txtCantidadKits.getText();
        String estado = cbEstadoPrestamo.getValue();

        String resultado = service.agregar(nombre, cantidad, estado);

        if (resultado != null) {
            mostrarMensaje("Error", resultado, Alert.AlertType.ERROR);
            return;
        }

        actualizarLista();
        limpiar();
        mostrarMensaje("Éxito", "Registro agregado correctamente", Alert.AlertType.INFORMATION);
    }

    @FXML
    public void buscar() {
        PrestamoKitLimpieza registro = service.buscarPorNombreSolicitante(txtNombreSolicitante.getText());

        if (registro == null) {
            mostrarMensaje("Aviso", "Registro no encontrado", Alert.AlertType.WARNING);
            return;
        }

        txtNombreSolicitante.setText(registro.getNombreSolicitante());
        txtCantidadKits.setText(registro.getCantidadKits());
        cbEstadoPrestamo.setValue(registro.getEstadoPrestamo());

        nombreOriginal = registro.getNombreSolicitante();
    }

    @FXML
    public void actualizar() {

        String nombreNuevo = txtNombreSolicitante.getText();
        String cantidad = txtCantidadKits.getText();
        String estado = cbEstadoPrestamo.getValue();

        String resultado = service.actualizar(nombreOriginal, nombreNuevo, cantidad, estado);

        if (resultado != null) {
            mostrarMensaje("Error", resultado, Alert.AlertType.ERROR);
            return;
        }

        actualizarLista();
        limpiar();
        mostrarMensaje("Éxito", "Registro actualizado correctamente", Alert.AlertType.INFORMATION);
    }

    @FXML
    public void eliminar() {

        String nombre = txtNombreSolicitante.getText();

        String resultado = service.eliminar(nombre);

        if (resultado != null) {
            mostrarMensaje("Error", resultado, Alert.AlertType.ERROR);
            return;
        }

        actualizarLista();
        limpiar();
        mostrarMensaje("Éxito", "Registro eliminado correctamente", Alert.AlertType.INFORMATION);
    }

    @FXML
    public void limpiar() {
        txtNombreSolicitante.clear();
        txtCantidadKits.clear();
        cbEstadoPrestamo.setValue(null);
        lvRegistros.getSelectionModel().clearSelection();
        nombreOriginal = null;
    }

    private void actualizarLista() {
        lvRegistros.getItems().clear();
        List<PrestamoKitLimpieza> registros = service.obtenerTodos();
        for (int i = 0; i < registros.size(); i++) {
            lvRegistros.getItems().add(registros.get(i).toString());
        }
    }

    private void cargarSeleccionado(String textoSeleccionado) {
        List<PrestamoKitLimpieza> registros = service.obtenerTodos();
        for (int i = 0; i < registros.size(); i++) {
            PrestamoKitLimpieza actual = registros.get(i);
            if (actual.toString().equals(textoSeleccionado)) {
                txtNombreSolicitante.setText(actual.getNombreSolicitante());
                txtCantidadKits.setText(actual.getCantidadKits());
                cbEstadoPrestamo.setValue(actual.getEstadoPrestamo());
                nombreOriginal = actual.getNombreSolicitante();
                break;
            }
        }
    }

    private void mostrarMensaje(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}