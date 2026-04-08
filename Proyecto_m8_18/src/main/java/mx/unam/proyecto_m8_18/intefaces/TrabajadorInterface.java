package mx.unam.proyecto_m8_18.intefaces;

import mx.unam.proyecto_m8_18.entidades.Trabajador;

import java.util.List;

public interface TrabajadorInterface {
    List<Trabajador> obtenerTodos(); //GET
    Trabajador obtenerTrabajadorPorId(Long id); // GET

    Trabajador guardar(Trabajador trabajador); //POST

    Trabajador actualizarCompleto(Long id,Trabajador trabajador); // PUT
    Trabajador actualizarParcial(Long id,Trabajador trabajador); // PATCH

    Trabajador eliminar(Long id);


}
