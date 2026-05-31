package dao;

import conexion.ConexionBD;
import modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ClienteDAO {

    public void insertarCliente(Cliente cliente) {

        String sql = "INSERT INTO clientes(nombre, cedula, correo, telefono, direccion) VALUES (?, ?, ?, ?, ?)";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getCedula());
            ps.setString(3, cliente.getCorreo());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getDireccion());

            ps.executeUpdate();

            System.out.println("Cliente insertado correctamente.");

        } catch (SQLException e) {

            System.out.println("Error al insertar: " + e.getMessage());

        }
    
}
public void consultarClientes() { 

    String sql = "SELECT * FROM clientes";

    try {
        Connection conexion = ConexionBD.conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);
        java.sql.ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id_cliente"));
            System.out.println("Nombre: " + rs.getString("nombre"));
            System.out.println("Cedula: " + rs.getString("cedula"));
            System.out.println("Correo: " + rs.getString("correo"));
            System.out.println("Telefono: " + rs.getString("telefono"));
            System.out.println("Direccion: " + rs.getString("direccion"));
            System.out.println("--------------------------");
        }

    } catch (SQLException e) {
        System.out.println("Error al consultar: " + e.getMessage());
    }
}

public void actualizarCliente(Cliente cliente) {

    String sql = "UPDATE clientes SET nombre=?, cedula=?, correo=?, telefono=?, direccion=? WHERE id_cliente=?";

    try {
        Connection conexion = ConexionBD.conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setString(1, cliente.getNombre());
        ps.setString(2, cliente.getCedula());
        ps.setString(3, cliente.getCorreo());
        ps.setString(4, cliente.getTelefono());
        ps.setString(5, cliente.getDireccion());
        ps.setInt(6, cliente.getIdCliente());

        ps.executeUpdate();

        System.out.println("Cliente actualizado correctamente.");

    } catch (SQLException e) {
        System.out.println("Error al actualizar: " + e.getMessage());
    }
}

public void eliminarCliente(int idCliente) {

    String sql = "DELETE FROM clientes WHERE id_cliente=?";

    try {
        Connection conexion = ConexionBD.conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setInt(1, idCliente);
        ps.executeUpdate();

        System.out.println("Cliente eliminado correctamente.");

    } catch (SQLException e) {
        System.out.println("Error al eliminar: " + e.getMessage());
    }
}
}
