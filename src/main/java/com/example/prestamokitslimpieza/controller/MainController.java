package com.example.prestamokitslimpieza.controller;

import com.example.prestamokitslimpieza.model.PrestamoKitLimpieza;
import com.example.prestamokitslimpieza.service.PrestamoKitLimpiezaService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;
import java.util.Locale;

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
        // TODO:
        // 1. Leer los datos de los controles.
        // 2. Mandarlos al service.
        // 3. Si el service regresa mensaje de error, mostrarlo.
        // 4. Si todo salió bien, llamar actualizarLista(), limpiar() y mostrar éxito.
        try {
            String nombreSolicitante = txtNombreSolicitante.getText().trim();
            String cantidadKits = txtCantidadKits.getText().trim();
            String estadoPrestamo = cbEstadoPrestamo.getValue();
            String confirmacion = service.agregar(nombreSolicitante, cantidadKits, estadoPrestamo);
            if (confirmacion != null) {
                mostrarMensaje("ERROR", "verifique sus datos e intentelo de nuevo", Alert.AlertType.WARNING);
            }
            actualizarLista();
            limpiar();
            mostrarMensaje("Registro:", "Registro agregado con exito!", Alert.AlertType.INFORMATION);
        }catch (Exception e){
            mostrarMensaje("ERROR", "verifique sus datos e intentelo de nuevo", Alert.AlertType.WARNING);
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
        // TODO:
        // 1. Recordar que NO se agrega un registro nuevo.
        // 2. Deben usar nombreOriginal para localizar el registro original.
        // 3. Leer lo que el usuario modificó en los mismos controles.
        // 4. Mandar esos datos al service.
        // 5. Si salió bien, refrescar lista y limpiar.
        try {
            String nombreNuevo = txtNombreSolicitante.getText().trim();
            String cantidadkits = txtCantidadKits.getText().trim();
            String estadoPrestamo = cbEstadoPrestamo.getValue();
            String confirmacion = service.actualizar(nombreOriginal, nombreNuevo, cantidadkits, estadoPrestamo);
            if (confirmacion != null) {
                mostrarMensaje("ERROR", "Verifique los datos a actualizar e intentelo de nuevo", Alert.AlertType.WARNING);
            }
            actualizarLista();
            limpiar();
            mostrarMensaje("Registro", "Registro actualizado con exito!", Alert.AlertType.INFORMATION);
        }catch (Exception e){
            mostrarMensaje("ERROR", "Verifique los datos a actualizar e intentelo de nuevo", Alert.AlertType.WARNING);
        }
    }

    @FXML
    public void eliminar() {
        // TODO:
        // 1. Tomar el nombre escrito en txtNombreSolicitante.
        // 2. Mandarlo al service para eliminar.
        // 3. Si sí se elimina, actualizar la lista y limpiar los controles.
        try {
            String nombreSolicitante = txtNombreSolicitante.getText().trim();
            String confirmacion = service.eliminar(nombreSolicitante);
            if (confirmacion != null) {
                mostrarMensaje("ERROR", "Verifique los datos seleccionados e intentelo de nuevo", Alert.AlertType.WARNING);
                limpiar();
                actualizarLista();
                lvRegistros.refresh();
                mostrarMensaje("Eliminar:", "Registro eliminado con exito", Alert.AlertType.INFORMATION);
            }
        } catch (Exception e) {
            mostrarMensaje("ERROR", "Verifique los datos seleccionados e intentelo de nuevo", Alert.AlertType.WARNING);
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
