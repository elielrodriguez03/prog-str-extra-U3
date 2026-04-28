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

    // Aquí se guarda el nombre original del registro encontrado o seleccionado.
    private String nombreOriginal;

    @FXML
    public void initialize() {
        cargarEstados();
        actualizarLista();

        // También se puede cargar un registro seleccionándolo en el ListView.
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
        String nombreSolicitante = txtNombreSolicitante.getText();
        String cantidadKits = txtCantidadKits.getText();
        String estadoPrestamo = cbEstadoPrestamo.getValue();

        String resultadoOperacion = service.agregar(nombreSolicitante, cantidadKits, estadoPrestamo);

        if (resultadoOperacion != null) {
            mostrarMensaje("Error", resultadoOperacion, Alert.AlertType.WARNING);
        } else {
            actualizarLista();
            limpiar();
            mostrarMensaje("Exito", "Registro guardado", Alert.AlertType.INFORMATION);
        }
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

        // Guardamos el nombre original para usarlo después en actualizar.
        nombreOriginal = registro.getNombreSolicitante();
    }

    @FXML
    public void actualizar() {
        if (nombreOriginal == null) {
            mostrarMensaje("Aviso", "Seleccione un registro", Alert.AlertType.WARNING);
            return;
        }

        String nombreNuevo = txtNombreSolicitante.getText();
        String cantidadKits = txtCantidadKits.getText();
        String estadoPrestamo = cbEstadoPrestamo.getValue();

        String resultadoActualizacion = service.actualizar(nombreOriginal, nombreNuevo, cantidadKits, estadoPrestamo);

        if (resultadoActualizacion != null) {
            mostrarMensaje("Error", resultadoActualizacion, Alert.AlertType.WARNING);
        } else {
            actualizarLista();
            limpiar();
            mostrarMensaje("Exito", "Registro actualizado", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    public void eliminar() {
        String nom = txtNombreSolicitante.getText();
        String res = service.eliminar(nom);
        if (res != null) {
            mostrarMensaje("Error", res, Alert.AlertType.WARNING);
        } else {
            actualizarLista();
            limpiar();
            mostrarMensaje("Exito", "Registro eliminado", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    public void limpiar() {
        txtNombreSolicitante.clear();
        txtCantidadKits.clear();
        cbEstadoPrestamo.setValue(null);
        lvRegistros.getSelectionModel().clearSelection();
        nombreOriginal = null;
    }

    // Método de ejemplo ya resuelto: refresca el ListView con el contenido de la lista.
    private void actualizarLista() {
        lvRegistros.getItems().clear();
        List<PrestamoKitLimpieza> registros = service.obtenerTodos();
        for (int i = 0; i < registros.size(); i++) {
            lvRegistros.getItems().add(registros.get(i).toString());
        }
    }

    // Método de ejemplo ya resuelto: permite cargar datos desde el ListView.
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
