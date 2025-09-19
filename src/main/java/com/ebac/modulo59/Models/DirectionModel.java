package com.ebac.modulo59.Models;

import com.ebac.modulo59.Direction.Direction;
import com.ebac.modulo59.interfaces.interfaceCRUD;
import java.util.List;
import java.util.ArrayList;


import java.awt.*;
import java.sql.*;


public class DirectionModel implements interfaceCRUD<Direction> {
    private final Connection connection;

    public DirectionModel(Connection connection) {
        this.connection = connection;
    }
    @Override
    public Direction save(Direction direction) {
        String sql = "insert into direcciones(idUsuario, calle, numero, estado) values(?, ?, ?, ?)";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, direction.getIdUsuario());
            preparedStatement.setString(2, direction.getCalle());
            preparedStatement.setInt(3, direction.getNumero());
            preparedStatement.setString(4, direction.getEstado());
            int result = preparedStatement.executeUpdate();
            if (result==1){
                return direction;
            }
        } catch (Exception e) {
            System.out.println("Error al guardar la direccion");
        }
        return null;

    }

    @Override
    public Direction update(Direction direction) {
        String sql = "update direcciones set idUsuario = ?, calle = ?, numero = ?, estado = ? where idDireccion = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, direction.getIdUsuario());
            preparedStatement.setString(2, direction.getCalle());
            preparedStatement.setInt(3, direction.getNumero());
            preparedStatement.setString(4, direction.getEstado());
            preparedStatement.setInt(5, direction.getIdDireccion());
            int result = preparedStatement.executeUpdate();
            if (result==1){
                return direction;
            }
        } catch (Exception e) {
            System.out.println("Error al actualizar la direccion");
        }
        return null;
    }

    @Override
    public int deleteById(int id) {
        String sql = "delete from direcciones where idDireccion = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            return preparedStatement.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error al eliminar la direccion");
        }
        return -1;
    }

    @Override
    public Direction findById(int id) {
        String sql = "select * from direcciones where idDireccion = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            Direction direction = new Direction();
            while (resultSet.next()) {
                direction.setIdDireccion(resultSet.getInt("idDireccion"));
                direction.setIdUsuario(resultSet.getInt("idUsuario"));
                direction.setCalle(resultSet.getString("calle"));
                direction.setNumero(resultSet.getInt("numero"));
                direction.setEstado(resultSet.getString("estado"));
            }

        } catch (Exception e) {
            System.out.println("Error al buscar la direccion");
        }
        return null;
    }

    @Override
    public List<Direction> findAll() {
        String sql = "select * from direcciones";
        List<Direction> directionList = new ArrayList<>();
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                Direction direction = new Direction();
                direction.setIdDireccion(resultSet.getInt("idDireccion"));
                direction.setIdUsuario(resultSet.getInt("idUsuario"));
                direction.setCalle(resultSet.getString("calle"));
                direction.setNumero(resultSet.getInt("numero"));
                direction.setEstado(resultSet.getString("estado"));
                directionList.add(direction);
            }
            return directionList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
