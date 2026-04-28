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
            return "El nombre del solicitante no puede estar vacio";
        }

        if (cantidadKits == null || cantidadKits.trim().isEmpty()) {
            return "La cantidad de kits no puede estar vacio";
        }

        if (estadoPrestamo == null || estadoPrestamo.trim().isEmpty()) {
            return "El estado del prestamo no puede ser nulo";
        }

        if (!esCantidadValida(cantidadKits)) {
            return "La cantidad de kits debe ser un numero entre 1 y 4";
        }

        PrestamoKitLimpieza buscarNombre =
                repository.buscarPorNombreSolicitante(nombreSolicitante.trim());

        if (buscarNombre != null) {
            return "El nombre ya existe";
        }

        PrestamoKitLimpieza agregarPersona =
                new PrestamoKitLimpieza(nombreSolicitante.trim(), cantidadKits.trim(), estadoPrestamo.trim());

        repository.guardar(agregarPersona);

        return null;
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String cantidadKits, String estadoPrestamo) {

        if (nombreOriginal == null || nombreOriginal.trim().isEmpty()) {
            return "El nombre original no puede estar vacio";
        }

        if (nombreNuevo == null || nombreNuevo.trim().isEmpty()) {
            return "El nombre nuevo no puede estar vacio";
        }

        if (cantidadKits == null || cantidadKits.trim().isEmpty()) {
            return "La cantidad de kits no puede estar vacio";
        }

        if (estadoPrestamo == null || estadoPrestamo.trim().isEmpty()) {
            return "El estado del prestamo no puede ser nulo";
        }

        if (!esCantidadValida(cantidadKits)) {
            return "La cantidad de kits debe ser un numero entre 1 y 4";
        }

        PrestamoKitLimpieza actualizarPersona =
                repository.buscarPorNombreSolicitante(nombreOriginal.trim());

        if (actualizarPersona == null) {
            return "La persona no existe";
        }

        if (!nombreOriginal.trim().equalsIgnoreCase(nombreNuevo.trim())) {

            PrestamoKitLimpieza buscarNombreNuevo =
                    repository.buscarPorNombreSolicitante(nombreNuevo.trim());

            if (buscarNombreNuevo != null) {
                return "El nombre ya existe";
            }
        }

        actualizarPersona.setNombreSolicitante(nombreNuevo.trim());
        actualizarPersona.setCantidadKits(cantidadKits.trim());
        actualizarPersona.setEstadoPrestamo(estadoPrestamo.trim());

        return null;
    }

    public String eliminar(String nombreSolicitante) {

        if (nombreSolicitante == null || nombreSolicitante.trim().isEmpty()) {
            return "El nombre no puede estar vacio";
        }

        PrestamoKitLimpieza buscarPorNombre =
                repository.buscarPorNombreSolicitante(nombreSolicitante.trim());

        if (buscarPorNombre == null) {
            return "La persona no existe";
        }

        boolean eliminado =
                repository.eliminarPorNombreSolicitante(nombreSolicitante.trim());

        if (!eliminado) {
            return "No se pudo eliminar";
        }

        return null;
    }

    // Método de ejemplo: les puede servir como apoyo para la validación numérica y de rango.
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

   
