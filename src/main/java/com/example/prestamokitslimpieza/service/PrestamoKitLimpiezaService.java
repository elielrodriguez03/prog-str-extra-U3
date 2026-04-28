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
        // TODO:
        // 1. Validar que nombreSolicitante no esté vacío.
        // 2. Validar que cantidadKits no esté vacía.
        // 3. Validar que cantidadKits sea un número entero mayor que 0 y menor o igual a 4.
        // 4. Validar que estadoPrestamo no sea null.
        // 5. Validar que no exista otro registro con el mismo nombreSolicitante.
        // 6. Si todo está bien, crear un objeto PrestamoKitLimpieza y guardarlo en repository.
        // 7. Regresar null cuando el registro se guarde correctamente.
        try {
            int kitInt = Integer.parseInt(cantidadKits);
            if (nombreSolicitante.isEmpty()) {
                return "error";
            }
            if (cantidadKits.isEmpty()) {
                return "Error";
            }
            if (kitInt < 0) {
                return "error";
            }
            if (kitInt > 4) {
                return "error";
            }
            if (estadoPrestamo == null) {
                return "error";
            }
            PrestamoKitLimpieza resultado = buscarPorNombreSolicitante(nombreSolicitante);
            if (resultado != null){
                return "error";
            }
            PrestamoKitLimpieza p = new PrestamoKitLimpieza(nombreSolicitante, estadoPrestamo, cantidadKits);
            repository.guardar(p);
        }catch (NumberFormatException e) {
            return "Error";
        }
        return null;
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String cantidadKits, String estadoPrestamo) {
        // TODO:
        // 1. Validar que nombreOriginal no sea null ni vacío.
        // 2. Validar que nombreNuevo no esté vacío.
        // 3. Validar que cantidadKits no esté vacía.
        // 4. Validar que cantidadKits sea un número entero mayor que 0 y menor o igual a 4.
        // 5. Validar que estadoPrestamo no sea null.
        // 6. Buscar el registro original usando nombreOriginal.
        // 7. Si no existe, regresar mensaje de error.
        // 8. Si el nombre cambió, validar que el nuevo nombre no esté repetido.
        // 9. Si todo está bien, actualizar los atributos del objeto encontrado.
        // 10. Regresar null si todo salió bien.
        try{
            int kitInt = Integer.parseInt(cantidadKits);
            if (nombreOriginal == null || nombreOriginal.isEmpty()){
                return "error";
            }
            if (nombreNuevo.isEmpty()){
                return "error";
            }
            if (cantidadKits.isEmpty()){
                return "error";
            }
            if (kitInt <  0 ){
                return "error";
            }
            if (kitInt > 4){
                return "Error";
            }
            if (estadoPrestamo == null) {
                return "error";
            }
            PrestamoKitLimpieza resultado = repository.buscarPorNombreSolicitante(nombreNuevo);
            if (resultado == null){
                return "error";
            }else {
                if (nombreNuevo.equalsIgnoreCase(nombreOriginal)) {
                    return "error";
                }
                actualizar(nombreNuevo, nombreOriginal, cantidadKits, estadoPrestamo);
            }

        }catch (NumberFormatException e){
            return "error";
        }
        return null;
    }


    public String eliminar(String nombreSolicitante) {
        // TODO:
        // 1. Validar que nombreSolicitante no esté vacío.
        // 2. Buscar si existe el registro.
        // 3. Si no existe, regresar mensaje de error.
        // 4. Si existe, eliminarlo desde repository.
        // 5. Regresar null si se eliminó correctamente.
        try {
            if (nombreSolicitante.isEmpty()) {
                return "error";
            }
            PrestamoKitLimpieza resultado = repository.buscarPorNombreSolicitante(nombreSolicitante);
            if (resultado == null) {
                return "error";
            }
            repository.eliminarPorNombreSolicitante(nombreSolicitante);
        } catch (NumberFormatException e){
            return "Error";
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
