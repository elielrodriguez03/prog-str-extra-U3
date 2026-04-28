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

        if (nombreSolicitante == null || nombreSolicitante.trim().isEmpty()) {
            return "El nombre es obligatorio";
        }

        if (cantidadKits == null || cantidadKits.trim().isEmpty()) {
            return "La cantidad es obligatoria";
        }

        if (!esCantidadValida(cantidadKits)) {
            return "La cantidad debe ser un número entre 1 y 4";
        }

        if (estadoPrestamo == null) {
            return "Selecciona un estado";
        }

        PrestamoKitLimpieza existente = repository.buscarPorNombreSolicitante(nombreSolicitante.trim());
        if (existente != null) {
            return "Ya existe un registro con ese nombre";
        }

        PrestamoKitLimpieza nuevo = new PrestamoKitLimpieza(
                nombreSolicitante.trim(),
                cantidadKits.trim(),
                estadoPrestamo
        );

        repository.guardar(nuevo);

        return null;
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String cantidadKits, String estadoPrestamo) {

        if (nombreOriginal == null || nombreOriginal.trim().isEmpty()) {
            return "Primero busca un registro";
        }

        if (nombreNuevo == null || nombreNuevo.trim().isEmpty()) {
            return "El nombre es obligatorio";
        }

        if (cantidadKits == null || cantidadKits.trim().isEmpty()) {
            return "La cantidad es obligatoria";
        }

        if (!esCantidadValida(cantidadKits)) {
            return "La cantidad debe ser un número entre 1 y 4";
        }

        if (estadoPrestamo == null) {
            return "Selecciona un estado";
        }

        PrestamoKitLimpieza registro = repository.buscarPorNombreSolicitante(nombreOriginal.trim());

        if (registro == null) {
            return "Registro no encontrado";
        }

        if (!nombreOriginal.equalsIgnoreCase(nombreNuevo.trim())) {
            PrestamoKitLimpieza existente = repository.buscarPorNombreSolicitante(nombreNuevo.trim());
            if (existente != null) {
                return "Ya existe un registro con ese nombre";
            }
        }

        registro.setNombreSolicitante(nombreNuevo.trim());
        registro.setCantidadKits(cantidadKits.trim());
        registro.setEstadoPrestamo(estadoPrestamo);

        return null;
    }

    public String eliminar(String nombreSolicitante) {

        if (nombreSolicitante == null || nombreSolicitante.trim().isEmpty()) {
            return "El nombre es obligatorio";
        }

        PrestamoKitLimpieza existente = repository.buscarPorNombreSolicitante(nombreSolicitante.trim());

        if (existente == null) {
            return "Registro no encontrado";
        }

        repository.eliminarPorNombreSolicitante(nombreSolicitante.trim());

        return null;
    }

    public boolean esCantidadValida(String cantidadKits) {
        if (cantidadKits == null || cantidadKits.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < cantidadKits.length(); i++) {
            if (!Character.isDigit(cantidadKits.charAt(i))) {
                return false;
            }
        }

        int cantidad = Integer.parseInt(cantidadKits);
        return cantidad > 0 && cantidad <= 4;
    }
}