package com.ebac.modulo59.Operations;

import com.ebac.modulo59.Direction.Direction;
import com.ebac.modulo59.Models.DirectionModel;

import java.sql.Connection;
import java.util.List;

public class DirectionOperation {
    public static void directionOperation(Connection connection){
        System.out.println("------- Operaciones de direcciones-------");
        Direction directionCalle1 = crearDireccion(1, "Calle 1", 1, "Estado 1");
        Direction directionCalle2 = crearDireccion(2, "Calle 2", 2, "Estado 2");
        DirectionModel directionModel = new DirectionModel(connection);
        Direction Calle1 = directionModel.save(directionCalle1);
        Direction Calle2 = directionModel.save(directionCalle2);
        System.out.println("Calle 1: " + Calle1);
        System.out.println("Calle 2: " + Calle2);
        System.out.println("------------------");
        Direction direction1=directionModel.findById(4);
        Direction direction2=directionModel.findById(6);
        System.out.println("Direction 1: " + direction1);
        System.out.println("Direction 2: " + direction2);
        System.out.println("------------------");
        Direction directionToUpdate = crearDireccion(5, "Calle 62", 66, "Estado Mexico");
        directionToUpdate.setIdDireccion(2);
        Direction updateDirection = directionModel.update(directionToUpdate);
        System.out.println("Direction updated: " + updateDirection);
        System.out.println("------------------");
        directionModel.deleteById(5);
        System.out.println("Direction deleted");
        System.out.println("------------------");
        List<Direction> findAll = directionModel.findAll();
        for (Direction direction : findAll) {
            System.out.println(direction.toString());
        }

    }
    public static Direction crearDireccion(int idUsuario, String calle, int numero, String estado){
        Direction direction = new Direction();
        direction.setIdUsuario(idUsuario);
        direction.setCalle(calle);
        direction.setNumero(numero);
        direction.setEstado(estado);
        return direction;
    }
}
