package com.example.prestamokitslimpieza.service;

import com.example.prestamokitslimpieza.model.PrestamoKitLimpieza;
import com.example.prestamokitslimpieza.repository.PrestamoKitLimpiezaRepository;

import java.util.List;

public class PrestamoKitLimpiezaService {

    private final PrestamoKitLimpiezaRepository repository = new PrestamoKitLimpiezaRepository();

    private final String[] estados = {"Pendiente", "Entregado", "Devuelto"};

    public String[] obtenerEstados() {
        return estados;
    }

    public List<PrestamoKitLimpieza> obtenerTodos() {
        return repository.obtenerTodos();
    }

    public PrestamoKitLimpieza buscarPorNombreSolicitante(String nombreSolicitante) {
        if (nombreSolicitante == null || nombreSolicitante.trim().isEmpty()) {
            return null;
        }
        return repository.buscarPorNombreSolicitante(nombreSolicitante.trim());
    }

    public String agregar(String nombreSolicitante, String cantidadKits, String estadoPrestamo) {
        if (nombreSolicitante == null || nombreSolicitante.isBlank()) return "Nombre vacio";
        if (cantidadKits == null || cantidadKits.isBlank()) return "Cantidad vacia";
        if (estadoPrestamo == null) return "Seleccione estado";

        try {
            int cantidadNumerica = Integer.parseInt(cantidadKits);
            if (cantidadNumerica < 1 || cantidadNumerica > 4) return "Cantidad fuera de rango (1-4)";
        } catch (NumberFormatException e) {
            return "Cantidad debe ser numero";
        }

        if (repository.buscarPorNombreSolicitante(nombreSolicitante) != null) return "Nombre ya existe";

        repository.guardar(new PrestamoKitLimpieza(nombreSolicitante, cantidadKits, estadoPrestamo));
        return null;
    }

    public String actualizar(String nomOriginal, String nomNuevo, String cantidad, String estado) {
        if (nomOriginal == null || nomNuevo == null || nomNuevo.isBlank()) return "Datos invalidos";

        try {
            int n = Integer.parseInt(cantidad);
            if (n < 1 || n > 4) return "Cantidad fuera de rango (1-4)";
        } catch (NumberFormatException e) {
            return "Cantidad debe ser numero";
        }

        PrestamoKitLimpieza p = repository.buscarPorNombreSolicitante(nomOriginal);
        if (p == null) return "No encontrado";

        if (!nomOriginal.equalsIgnoreCase(nomNuevo)) {
            if (repository.buscarPorNombreSolicitante(nomNuevo) != null) return "Nombre nuevo ya existe";
        }

        p.setNombreSolicitante(nomNuevo);
        p.setCantidadKits(cantidad);
        p.setEstadoPrestamo(estado);
        return null;
    }

    public String eliminar(String nombre) {
        if (nombre == null || nombre.isBlank()) return "Nombre invalido";
        PrestamoKitLimpieza p = repository.buscarPorNombreSolicitante(nombre);
        if (p == null) return "No encontrado";
        repository.eliminarPorNombreSolicitante(nombre);
        return null;
    }

}
