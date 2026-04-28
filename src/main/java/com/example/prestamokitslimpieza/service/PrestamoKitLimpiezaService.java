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
        if(nombreSolicitante == null || nombreSolicitante.isBlank()){
            return "El nombre no puede estar vacio";
        }

        if(cantidadKits == null || cantidadKits.isBlank()){
            return "La cantidad no puede estar vacia";
        }

        int cantidad = Integer.parseInt(cantidadKits);
        if(cantidad < 0 && cantidad > 4){
            return "El numero debe ser entre 0 y 4";
        }

        if(estadoPrestamo == null){
            return "Debes escoger estado";
        }

        if(repository.buscarPorNombreSolicitante(nombreSolicitante) != null){
            return "Este nombre ya existe";
        }



        // 1. Validar que nombreSolicitante no esté vacío.
        // 2. Validar que cantidadKits no esté vacía.
        // 3. Validar que cantidadKits sea un número entero mayor que 0 y menor o igual a 4.
        // 4. Validar que estadoPrestamo no sea null.
        // 5. Validar que no exista otro registro con el mismo nombreSolicitante.
        // 6. Si todo está bien, crear un objeto PrestamoKitLimpieza y guardarlo en repository.
        // 7. Regresar null cuando el registro se guarde correctamente.
        return null;
    }

    public String actualizar(String nombreOriginal, String nombreNuevo, String cantidadKits, String estadoPrestamo) {
        // TODO:
        if(nombreOriginal == null || nombreOriginal.isBlank()){
            return "No puede estar vacio";
        }

        if(nombreNuevo == null || nombreNuevo.isBlank()){
            return "No puede estar vacio";
        }


        if(cantidadKits == null || cantidadKits.isBlank()){
            return "No puede estar vacio";
        }

        int cantidad = Integer.parseInt(cantidadKits);
        if (cantidad < 0 || cantidad > 4) {
            return "El numero debe ser entre 0 y 4";
        }

        if(estadoPrestamo == null){
            return "Debes escoger estado";
        }

        if(repository.buscarPorNombreSolicitante(nombreOriginal) != null){
            return "Este nombre ya existe";
        }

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
        return "Completa la lógica de actualizar en el service";
    }

    public String eliminar(String nombreSolicitante) {
        // TODO:
        if(nombreSolicitante == null || nombreSolicitante.isBlank()){
            return "No puede estar vacio";
        }



        // 1. Validar que nombreSolicitante no esté vacío.
        // 2. Buscar si existe el registro.
        // 3. Si no existe, regresar mensaje de error.
        // 4. Si existe, eliminarlo desde repository.
        // 5. Regresar null si se eliminó correctamente.
        return "Completa la lógica de eliminar en el service";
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
