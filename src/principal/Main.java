package principal;

import dao.ClienteDAO;
import modelo.Cliente;

public class Main {

    public static void main(String[] args) {

        ClienteDAO clienteDAO = new ClienteDAO();

        Cliente nuevoCliente = new Cliente(
                0,
                "Carlos Ramirez",
                "100200300",
                "carlos@email.com",
                "3204567890",
                "Kennedy"
        );

        clienteDAO.insertarCliente(nuevoCliente);

        System.out.println("LISTA DE CLIENTES:");
        clienteDAO.consultarClientes();

        Cliente clienteActualizado = new Cliente(
                1,
                "Sergio David Murillo Actualizado",
                "1019061227",
                "sdmurillod@gmail.com",
                "3009998888",
                "Bogota Actualizada"
        );

        clienteDAO.actualizarCliente(clienteActualizado);

        System.out.println("LISTA DESPUES DE ACTUALIZAR:");
        clienteDAO.consultarClientes();

        clienteDAO.eliminarCliente(2);

        System.out.println("LISTA DESPUES DE ELIMINAR:");
        clienteDAO.consultarClientes();
    }
}